package id.buaja.sainggik.feature.budget.main

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.budgets.LatestBudgetOverview
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.usecase.budgets.CopyBudgetsToCycleUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetLatestBudgetOverviewUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesUseCase
import id.buaja.sainggik.feature.budget.main.contract.BudgetIntent
import id.buaja.sainggik.feature.budget.main.contract.BudgetSideEffect
import id.buaja.sainggik.feature.budget.main.contract.BudgetState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BudgetViewModel(
    private val getLatestBudgetOverviewUseCase: GetLatestBudgetOverviewUseCase,
    private val copyBudgetsToCycleUseCase: CopyBudgetsToCycleUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
) : BaseViewModel<BudgetState, BudgetSideEffect>(
    initialState = BudgetState.Loading,
) {
    private var observeJob: Job? = null

    fun onIntent(intent: BudgetIntent) {
        when (intent) {
            BudgetIntent.Init -> {
                observeLatestBudget()
            }

            is BudgetIntent.OnFilterSelected -> {
                selectFilter(filter = intent.filter)
            }

            BudgetIntent.OnDismissWarningBanner -> {
                dismissWarningBanner()
            }

            BudgetIntent.OnAddBudgetClick -> {
                handleAddBudgetClick(
                    targetSideEffect = BudgetSideEffect.NavigateToAddBudget,
                )
            }

            BudgetIntent.OnBulkAddBudgetClick -> {
                handleAddBudgetClick(
                    targetSideEffect = BudgetSideEffect.NavigateToBulkAddBudget,
                )
            }

            is BudgetIntent.OnBudgetItemClick -> {
                sideEffect {
                    BudgetSideEffect.NavigateToEditBudget(budgetId = intent.budgetId)
                }
            }

            BudgetIntent.OnHistoryClick -> {
                sideEffect { BudgetSideEffect.NavigateToHistory }
            }

            BudgetIntent.OnCopyFromPreviousCycleClick -> {
                copyFromPreviousCycle()
            }

            BudgetIntent.OnRetryClick -> {
                observeLatestBudget()
            }
        }
    }

    private fun observeLatestBudget() {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            getLatestBudgetOverviewUseCase.invoke()
                .collectLatest { result ->
                    when (result) {
                        Result.Loading -> {
                            updateState {
                                if ((this is BudgetState.Loading) || (this is BudgetState.Error)) {
                                    BudgetState.Loading
                                } else {
                                    this
                                }
                            }
                        }

                        is Result.Success -> {
                            val overview = result.data
                            updateState {
                                mapOverviewToState(
                                    overview = overview,
                                    previousState = this,
                                )
                            }
                        }

                        is Result.Error -> {
                            updateState {
                                BudgetState.Error(
                                    message = result.exception.message ?: "",
                                )
                            }
                        }
                    }
                }
        }
    }

    private fun mapOverviewToState(
        overview: LatestBudgetOverview,
        previousState: BudgetState,
    ): BudgetState {
        return when (overview) {
            is LatestBudgetOverview.Empty -> BudgetState.Empty

            is LatestBudgetOverview.ExpiredCycle -> {
                BudgetState.ExpiredCycle(
                    periodLabel = overview.activeCycle.formatLabel(),
                    previousPeriodLabel = overview.previousPeriodLabel,
                    todayLabel = DateTimeHelper.formatDate(
                        date = overview.referenceDate,
                        outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                    ),
                    previousTotalSpent = overview.previousTotalSpent,
                    previousTotalRemaining = overview.previousTotalRemaining,
                )
            }

            is LatestBudgetOverview.Active -> {
                val previousActive = previousState as? BudgetState.Active
                BudgetState.Active(
                    periodLabel = overview.cyclePeriod.formatLabel(),
                    shortPeriodLabel = overview.cyclePeriod.formatLabel(
                        format = DateTimeHelper.Formats.DAY_MONT,
                    ),
                    nextResetDateLabel = DateTimeHelper.formatDate(
                        date = overview.nextResetDate,
                        outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                    ),
                    totalLimit = overview.totalLimit,
                    totalSpent = overview.totalSpent,
                    totalRemaining = overview.totalRemaining,
                    usedPercentage = overview.usedPercentage,
                    warningCategoryCount = overview.warningCategoryCount,
                    isWarningDismissed = overview.warningCategoryCount > 0 &&
                            (previousActive?.isWarningDismissed == true),
                    selectedFilter = previousActive?.selectedFilter ?: BudgetState.Active.Filter.ALL,
                    categories = overview.categories.map { category ->
                        category.toUiCategory()
                    },
                )
            }
        }
    }

    private fun BudgetSummaryCategory.toUiCategory(): BudgetState.Active.Category {
        val status = when {
            progress >= EXCEEDED_THRESHOLD_PERCENT -> BudgetState.Active.Category.Status.EXCEEDED
            progress >= warningThreshold -> BudgetState.Active.Category.Status.WARNING
            else -> BudgetState.Active.Category.Status.SAFE
        }

        return BudgetState.Active.Category(
            budgetId = budgetId,
            categoryId = categoryId,
            name = name,
            iconResourceName = iconResourceName,
            budgetAmount = budgetAmount,
            spentAmount = spentAmount,
            remainingAmount = remainingAmount,
            progress = progress,
            warningThreshold = warningThreshold,
            status = status,
        )
    }

    private fun selectFilter(filter: BudgetState.Active.Filter) {
        updateState {
            (this as? BudgetState.Active)?.copy(selectedFilter = filter) ?: this
        }
    }

    private fun dismissWarningBanner() {
        updateState {
            (this as? BudgetState.Active)?.copy(isWarningDismissed = true) ?: this
        }
    }

    private fun handleAddBudgetClick(
        targetSideEffect: BudgetSideEffect,
    ) = intent {
        val result = getCategoriesUseCase.invoke()
            .first { it !is Result.Loading }

        val hasExpenseCategories = when (result) {
            is Result.Success -> result.data.any { it.type == TypeCategory.EXPENSE }
            is Result.Error, Result.Loading -> true
        }

        if (hasExpenseCategories) {
            postSideEffect(targetSideEffect)
        } else {
            postSideEffect(BudgetSideEffect.ShowEmptyCategorySheet)
        }
    }

    private fun copyFromPreviousCycle() = intent {
        val expiredState = state as? BudgetState.ExpiredCycle ?: return@intent
        if (expiredState.isCopying) return@intent

        reduce {
            expiredState.copy(isCopying = true)
        }

        copyBudgetsToCycleUseCase.invoke()
            .onError { exception ->
                reduce {
                    BudgetState.Error(
                        message = exception.message ?: "",
                    )
                }
            }
    }

    private companion object {
        const val EXCEEDED_THRESHOLD_PERCENT = 100
    }
}
