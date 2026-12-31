package id.buaja.sainggik.feature.budget.bulk

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetCycleCapacityUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetedCategoryIdsByPeriodUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetDefaultBudgetCycleUseCase
import id.buaja.sainggik.domain.usecase.budgets.SetMultipleBudgetsUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesByTypeUseCase
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageIntent
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageSideEffect
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil
import kotlin.math.roundToLong

class BudgetBulkManageViewModel(
    private val getCategoriesByTypeUseCase: GetCategoriesByTypeUseCase,
    private val getDefaultBudgetCycleUseCase: GetDefaultBudgetCycleUseCase,
    private val getBudgetedCategoryIdsByPeriodUseCase: GetBudgetedCategoryIdsByPeriodUseCase,
    private val getBudgetCycleCapacityUseCase: GetBudgetCycleCapacityUseCase,
    private val setMultipleBudgetsUseCase: SetMultipleBudgetsUseCase,
) : BaseViewModel<BudgetBulkManageState, BudgetBulkManageSideEffect>(
    initialState = BudgetBulkManageState(),
) {
    private var observeCapacityJob: Job? = null
    private var isInitialized: Boolean = false

    fun onIntent(intent: BudgetBulkManageIntent) {
        when (intent) {
            BudgetBulkManageIntent.Init -> initialize()

            BudgetBulkManageIntent.OnBackClick -> {
                sideEffect { BudgetBulkManageSideEffect.NavigateBack }
            }

            BudgetBulkManageIntent.OnStartDateClick -> {
                sideEffect {
                    BudgetBulkManageSideEffect.ShowDateRangeBottomSheet(
                        initialField = DateRangeField.START,
                    )
                }
            }

            BudgetBulkManageIntent.OnEndDateClick -> {
                sideEffect {
                    BudgetBulkManageSideEffect.ShowDateRangeBottomSheet(
                        initialField = DateRangeField.END,
                    )
                }
            }

            is BudgetBulkManageIntent.OnDateRangeApplied -> {
                applyDateRange(
                    startDateRaw = intent.startDateRaw,
                    endDateRaw = intent.endDateRaw,
                )
            }

            is BudgetBulkManageIntent.OnToggleCategory -> {
                updateState {
                    copy(
                        items = items.map { item ->
                            if (item.categoryId == intent.categoryId && !item.isAlreadyBudgeted) {
                                item.copy(isSelected = !item.isSelected)
                            } else {
                                item
                            }
                        },
                    )
                }
            }

            BudgetBulkManageIntent.OnToggleSelectAll -> {
                updateState {
                    val targetSelected = !areAllSelectableSelected
                    copy(
                        items = items.map { item ->
                            if (item.isAlreadyBudgeted) {
                                item
                            } else {
                                item.copy(isSelected = targetSelected)
                            }
                        },
                    )
                }
            }

            is BudgetBulkManageIntent.OnAmountChanged -> {
                val sanitized = sanitizeAmountInput(raw = intent.value)
                updateState {
                    copy(
                        items = items.map { item ->
                            if (item.categoryId == intent.categoryId && !item.isAlreadyBudgeted) {
                                item.copy(
                                    amountInput = sanitized,
                                    isSelected = item.isSelected || sanitized.isNotEmpty(),
                                )
                            } else {
                                item
                            }
                        },
                    )
                }
            }

            is BudgetBulkManageIntent.OnWarningThresholdSelected -> {
                updateState {
                    copy(warningThreshold = intent.threshold)
                }
            }

            BudgetBulkManageIntent.OnRecordIncomeClick -> {
                intent {
                    val initialDateRaw = resolveIncomeDefaultDateRaw(
                        startDateRaw = state.startDateRaw,
                        endDateRaw = state.endDateRaw,
                    )
                    postSideEffect(
                        BudgetBulkManageSideEffect.NavigateToRecordIncome(
                            initialDateRaw = initialDateRaw,
                        ),
                    )
                }
            }

            BudgetBulkManageIntent.OnSubmitClick -> submitBudgets()

            BudgetBulkManageIntent.OnAddCategoryClick -> {
                sideEffect { BudgetBulkManageSideEffect.NavigateToAddCategory }
            }
        }
    }

    private fun initialize() {
        if (isInitialized) {
            loadExpenseCategories(showEmptySheet = false)
            return
        }
        isInitialized = true

        observeCapacityJob?.cancel()
        updateState {
            copy(
                budgetedCategoryIds = emptySet(),
                isIncomeCapacityLoaded = false,
                cycleIncome = 0L,
                existingAllocations = emptyList(),
            )
        }

        loadExpenseCategories(showEmptySheet = true)
        loadDefaultCycle()
    }

    private fun loadExpenseCategories(
        showEmptySheet: Boolean,
    ) = intent {
        getCategoriesByTypeUseCase.invoke(type = TypeCategory.EXPENSE)
            .onSuccess { categories ->
                reduce {
                    val existingById = state.items.associateBy { it.categoryId }
                    val mappedItems = categories.map { category ->
                        val previous = existingById[category.id]
                        val isAlreadyBudgeted = category.id in state.budgetedCategoryIds
                        BudgetBulkManageState.CategoryBudgetItem(
                            categoryId = category.id,
                            name = category.name,
                            iconResourceName = category.iconResourceName,
                            isAlreadyBudgeted = isAlreadyBudgeted,
                            isSelected = !isAlreadyBudgeted && previous?.isSelected ?: false,
                            amountInput = if (isAlreadyBudgeted) "" else previous?.amountInput.orEmpty(),
                        )
                    }
                    state.copy(items = mappedItems)
                }

                if (showEmptySheet && categories.isEmpty()) {
                    postSideEffect(BudgetBulkManageSideEffect.ShowEmptyCategoryBottomSheet)
                }
            }
            .onError {
                postSideEffect(
                    BudgetBulkManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.LOAD_CATEGORIES,
                    ),
                )
            }
    }

    private fun loadDefaultCycle() = intent {
        getDefaultBudgetCycleUseCase.invoke()
            .onSuccess { cycle ->
                val startRaw = DateTimeHelper.formatDate(
                    date = cycle.startDate,
                    outputFormat = DateTimeHelper.Formats.DATE,
                )
                val endRaw = DateTimeHelper.formatDate(
                    date = cycle.endDate,
                    outputFormat = DateTimeHelper.Formats.DATE,
                )

                reduce {
                    state.copy(
                        startDateRaw = startRaw,
                        startDateLabel = DateTimeHelper.formatDate(
                            date = cycle.startDate,
                            outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                        ),
                        endDateRaw = endRaw,
                        endDateLabel = DateTimeHelper.formatDate(
                            date = cycle.endDate,
                            outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                        ),
                        shortRangeLabel = formatShortRange(
                            startDateRaw = startRaw,
                            endDateRaw = endRaw,
                        ),
                        cycleDurationDays = calculateDurationDays(
                            startDateRaw = startRaw,
                            endDateRaw = endRaw,
                        ),
                    )
                }

                loadBudgetedCategoriesForPeriod(
                    startDateRaw = startRaw,
                    endDateRaw = endRaw,
                )
                observeIncomeCapacity(
                    startDateRaw = startRaw,
                    endDateRaw = endRaw,
                )
            }
            .onError {
                postSideEffect(
                    BudgetBulkManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.LOAD_BUDGET,
                    ),
                )
            }
    }

    private fun applyDateRange(
        startDateRaw: String,
        endDateRaw: String,
    ) = intent {
        reduce {
            state.copy(
                startDateRaw = startDateRaw,
                startDateLabel = formatDisplayDate(rawDate = startDateRaw),
                endDateRaw = endDateRaw,
                endDateLabel = formatDisplayDate(rawDate = endDateRaw),
                shortRangeLabel = formatShortRange(
                    startDateRaw = startDateRaw,
                    endDateRaw = endDateRaw,
                ),
                cycleDurationDays = calculateDurationDays(
                    startDateRaw = startDateRaw,
                    endDateRaw = endDateRaw,
                ),
                isIncomeCapacityLoaded = false,
                cycleIncome = 0L,
                existingAllocations = emptyList(),
            )
        }

        loadBudgetedCategoriesForPeriod(
            startDateRaw = startDateRaw,
            endDateRaw = endDateRaw,
        )
        observeIncomeCapacity(
            startDateRaw = startDateRaw,
            endDateRaw = endDateRaw,
        )
    }

    private fun loadBudgetedCategoriesForPeriod(
        startDateRaw: String,
        endDateRaw: String,
    ) = intent {
        if (startDateRaw.isBlank() || endDateRaw.isBlank()) return@intent

        getBudgetedCategoryIdsByPeriodUseCase.invoke(
            startDate = startDateRaw,
            endDate = endDateRaw,
        ).onSuccess { budgetedIds ->
            reduce {
                if (state.startDateRaw != startDateRaw || state.endDateRaw != endDateRaw) {
                    state
                } else {
                    state.copy(
                        budgetedCategoryIds = budgetedIds,
                        items = state.items.map { item ->
                            val isAlreadyBudgeted = item.categoryId in budgetedIds
                            item.copy(
                                isAlreadyBudgeted = isAlreadyBudgeted,
                                isSelected = if (isAlreadyBudgeted) false else item.isSelected,
                                amountInput = if (isAlreadyBudgeted) "" else item.amountInput,
                            )
                        },
                    )
                }
            }
        }
    }

    private fun observeIncomeCapacity(
        startDateRaw: String,
        endDateRaw: String,
    ) {
        if (startDateRaw.isBlank() || endDateRaw.isBlank()) return

        observeCapacityJob?.cancel()
        observeCapacityJob = viewModelScope.launch {
            getBudgetCycleCapacityUseCase.invoke(
                startDate = startDateRaw,
                endDate = endDateRaw,
                excludeBudgetId = null,
            ).collectLatest { result ->
                when (result) {
                    Result.Loading -> Unit

                    is Result.Success -> {
                        val capacity = result.data
                        val mappedAllocations = capacity.otherAllocations.map { allocation ->
                            BudgetBulkManageState.AllocatedBudget(
                                budgetId = allocation.budgetId,
                                categoryId = allocation.categoryId,
                                categoryName = allocation.categoryName,
                                amountLimit = allocation.amountLimit.roundToLong().coerceAtLeast(0L),
                            )
                        }
                        updateState {
                            if (startDateRaw != this.startDateRaw || endDateRaw != this.endDateRaw) {
                                this
                            } else {
                                copy(
                                    isIncomeCapacityLoaded = true,
                                    cycleIncome = capacity.totalIncome.roundToLong().coerceAtLeast(0L),
                                    existingAllocations = mappedAllocations,
                                )
                            }
                        }
                    }

                    is Result.Error -> {
                        updateState {
                            if (startDateRaw != this.startDateRaw || endDateRaw != this.endDateRaw) {
                                this
                            } else {
                                copy(isIncomeCapacityLoaded = false)
                            }
                        }
                        sideEffect {
                            BudgetBulkManageSideEffect.ShowErrorBottomSheet(
                                type = ErrorType.LOAD_BUDGET,
                            )
                        }
                    }
                }
            }
        }
    }

    private fun submitBudgets() = intent {
        val currentState = state
        if (!currentState.isSubmitEnabled) return@intent

        val params = currentState.selectedItems.map { item ->
            BudgetsParam(
                categoryId = item.categoryId,
                startDate = currentState.startDateRaw,
                endDate = currentState.endDateRaw,
                amountLimit = item.parsedAmount.toDouble(),
                warningThreshold = currentState.warningThreshold,
            )
        }

        reduce { state.copy(isSubmitting = true) }

        setMultipleBudgetsUseCase.invoke(params = params)
            .onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(BudgetBulkManageSideEffect.NavigateBack)
            }
            .onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    BudgetBulkManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.SAVE_BUDGETS,
                    ),
                )
            }
    }

    private fun resolveIncomeDefaultDateRaw(
        startDateRaw: String,
        endDateRaw: String,
        today: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): String {
        val start = DateTimeHelper.parseToLocalDateOrNull(startDateRaw, DateTimeHelper.Formats.DATE)
        val end = DateTimeHelper.parseToLocalDateOrNull(endDateRaw, DateTimeHelper.Formats.DATE)
        return if (start != null && end != null && today in start..end) {
            DateTimeHelper.formatDate(
                date = today,
                outputFormat = DateTimeHelper.Formats.DATE,
            )
        } else {
            startDateRaw
        }
    }

    private fun sanitizeAmountInput(raw: String): String {
        return raw.filter { it.isDigit() }
            .trimStart('0')
            .take(MAX_AMOUNT_DIGITS)
    }

    private fun formatDisplayDate(rawDate: String): String {
        if (rawDate.isBlank()) return ""
        return runCatching {
            DateTimeHelper.formatDate(
                date = rawDate,
                inputFormat = DateTimeHelper.Formats.DATE,
                outputFormat = DateTimeHelper.Formats.DATE_SHORT,
            )
        }.getOrDefault(rawDate)
    }

    private fun formatShortRange(
        startDateRaw: String,
        endDateRaw: String,
    ): String {
        val start = DateTimeHelper.parseToLocalDateOrNull(startDateRaw, DateTimeHelper.Formats.DATE)
        val end = DateTimeHelper.parseToLocalDateOrNull(endDateRaw, DateTimeHelper.Formats.DATE)
        if (start == null || end == null) return ""

        val startFormat = if (start.year == end.year) {
            DateTimeHelper.Formats.DAY_MONT
        } else {
            DateTimeHelper.Formats.DATE_SHORT
        }
        val startLabel = DateTimeHelper.formatDate(
            date = start,
            outputFormat = startFormat,
        )
        val endLabel = DateTimeHelper.formatDate(
            date = end,
            outputFormat = DateTimeHelper.Formats.DATE_SHORT,
        )
        return "$startLabel – $endLabel"
    }

    private fun calculateDurationDays(
        startDateRaw: String,
        endDateRaw: String,
    ): Int? {
        val start = DateTimeHelper.parseToLocalDateOrNull(startDateRaw, DateTimeHelper.Formats.DATE)
        val end = DateTimeHelper.parseToLocalDateOrNull(endDateRaw, DateTimeHelper.Formats.DATE)
        if (start == null || end == null || end < start) return null
        return start.daysUntil(end) + 1
    }

    private companion object {
        const val MAX_AMOUNT_DIGITS = 12
    }
}
