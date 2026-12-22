package id.buaja.sainggik.feature.budget.manage

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.model.budgets.BudgetUpdateParam
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.usecase.budgets.DeleteBudgetUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetByIdUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetedCategoryIdsByPeriodUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetDefaultBudgetCycleUseCase
import id.buaja.sainggik.domain.usecase.budgets.SetBudgetsUseCase
import id.buaja.sainggik.domain.usecase.budgets.UpdateBudgetUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesByTypeUseCase
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageIntent
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageSideEffect
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState
import kotlin.math.roundToLong

class BudgetManageViewModel(
    private val getCategoriesByTypeUseCase: GetCategoriesByTypeUseCase,
    private val getDefaultBudgetCycleUseCase: GetDefaultBudgetCycleUseCase,
    private val getBudgetByIdUseCase: GetBudgetByIdUseCase,
    private val getBudgetedCategoryIdsByPeriodUseCase: GetBudgetedCategoryIdsByPeriodUseCase,
    private val setBudgetsUseCase: SetBudgetsUseCase,
    private val updateBudgetUseCase: UpdateBudgetUseCase,
    private val deleteBudgetUseCase: DeleteBudgetUseCase,
) : BaseViewModel<BudgetManageState, BudgetManageSideEffect>(
    initialState = BudgetManageState(),
) {
    fun onIntent(intent: BudgetManageIntent) {
        when (intent) {
            is BudgetManageIntent.Init -> {
                initialize(budgetId = intent.budgetId)
            }

            BudgetManageIntent.OnBackClick -> {
                sideEffect { BudgetManageSideEffect.NavigateBack }
            }

            is BudgetManageIntent.OnCategorySelected -> {
                updateState {
                    val isAlreadyBudgeted = categories
                        .firstOrNull { it.id == intent.categoryId }
                        ?.isAlreadyBudgeted == true

                    if (isEditMode || isAlreadyBudgeted) {
                        this
                    } else {
                        copy(selectedCategoryId = intent.categoryId)
                    }
                }
            }

            is BudgetManageIntent.OnAmountChanged -> {
                val sanitized = sanitizeAmountInput(raw = intent.value)
                updateState {
                    copy(amountInput = sanitized)
                }
            }

            is BudgetManageIntent.OnAmountPresetSelected -> {
                updateState {
                    copy(amountInput = intent.amount.toString())
                }
            }

            BudgetManageIntent.OnStartDateClick -> {
                openDateRangeSheet(initialField = DateRangeField.START)
            }

            BudgetManageIntent.OnEndDateClick -> {
                openDateRangeSheet(initialField = DateRangeField.END)
            }

            is BudgetManageIntent.OnDateRangeApplied -> {
                applyDateRange(
                    startDateRaw = intent.startDateRaw,
                    endDateRaw = intent.endDateRaw,
                )
            }

            is BudgetManageIntent.OnWarningThresholdSelected -> {
                updateState {
                    copy(warningThreshold = intent.threshold)
                }
            }

            BudgetManageIntent.OnSubmitClick -> {
                submitBudget()
            }

            BudgetManageIntent.OnDeleteClick -> {
                requestDeleteBudget()
            }

            BudgetManageIntent.OnConfirmDeleteBudget -> {
                deleteBudget()
            }

            BudgetManageIntent.OnAddCategoryClick -> {
                sideEffect { BudgetManageSideEffect.NavigateToAddCategory }
            }
        }
    }

    private fun initialize(budgetId: Long?) {
        updateState {
            copy(
                budgetId = budgetId,
                budgetedCategoryIds = emptySet(),
            )
        }

        loadExpenseCategories()

        if (budgetId != null) {
            loadBudgetForEdit(budgetId = budgetId)
        } else {
            loadDefaultCycle()
        }
    }

    private fun loadExpenseCategories() = intent {
        getCategoriesByTypeUseCase.invoke(type = TypeCategory.EXPENSE)
            .onSuccess { categories ->
                reduce {
                    val mappedCategories = categories.map { category ->
                        BudgetManageState.Category(
                            id = category.id,
                            name = category.name,
                            iconResourceName = category.iconResourceName,
                            isAlreadyBudgeted = !state.isEditMode &&
                                    (category.id in state.budgetedCategoryIds),
                        )
                    }

                    state.copy(
                        categories = mappedCategories,
                        selectedCategoryId = resolveSelectedCategoryId(
                            categories = mappedCategories,
                            currentSelectedId = state.selectedCategoryId,
                            isEditMode = state.isEditMode,
                        ),
                    )
                }

                if (categories.isEmpty()) {
                    postSideEffect(BudgetManageSideEffect.ShowEmptyCategoryBottomSheet)
                }
            }
            .onError {
                postSideEffect(
                    BudgetManageSideEffect.ShowErrorBottomSheet(
                        type = BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType.LOAD_CATEGORIES,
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
                    )
                }

                loadBudgetedCategoriesForPeriod(
                    startDateRaw = startRaw,
                    endDateRaw = endRaw,
                )
            }
            .onError {
                postSideEffect(
                    BudgetManageSideEffect.ShowErrorBottomSheet(
                        type = BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType.LOAD_BUDGET,
                    ),
                )
            }
    }

    private fun loadBudgetForEdit(budgetId: Long) = intent {
        getBudgetByIdUseCase.invoke(id = budgetId)
            .onSuccess { budget ->
                val amountLong = budget.amountLimit.roundToLong()
                reduce {
                    state.copy(
                        selectedCategoryId = budget.categoryId,
                        amountInput = if (amountLong > 0L) amountLong.toString() else "",
                        startDateRaw = budget.startDate,
                        startDateLabel = formatDisplayDate(rawDate = budget.startDate),
                        endDateRaw = budget.endDate,
                        endDateLabel = formatDisplayDate(rawDate = budget.endDate),
                        warningThreshold = budget.warningThreshold,
                    )
                }
            }
            .onError {
                postSideEffect(
                    BudgetManageSideEffect.ShowErrorBottomSheet(
                        type = BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType.LOAD_BUDGET,
                    ),
                )
            }
    }

    private fun openDateRangeSheet(initialField: DateRangeField) = intent {
        if (state.isEditMode) return@intent

        postSideEffect(
            BudgetManageSideEffect.ShowDateRangeBottomSheet(
                initialField = initialField,
            ),
        )
    }

    private fun applyDateRange(
        startDateRaw: String,
        endDateRaw: String,
    ) = intent {
        if (state.isEditMode) return@intent

        reduce {
            state.copy(
                startDateRaw = startDateRaw,
                startDateLabel = formatDisplayDate(rawDate = startDateRaw),
                endDateRaw = endDateRaw,
                endDateLabel = formatDisplayDate(rawDate = endDateRaw),
            )
        }

        loadBudgetedCategoriesForPeriod(
            startDateRaw = startDateRaw,
            endDateRaw = endDateRaw,
        )
    }

    private fun loadBudgetedCategoriesForPeriod(
        startDateRaw: String,
        endDateRaw: String,
    ) = intent {
        if (state.isEditMode || startDateRaw.isBlank() || endDateRaw.isBlank()) return@intent

        getBudgetedCategoryIdsByPeriodUseCase.invoke(
            startDate = startDateRaw,
            endDate = endDateRaw,
        ).onSuccess { budgetedIds ->
            reduce {
                if ((state.startDateRaw != startDateRaw) || (state.endDateRaw != endDateRaw)) {
                    state
                } else {
                    val updatedCategories = state.categories.map { category ->
                        category.copy(
                            isAlreadyBudgeted = category.id in budgetedIds,
                        )
                    }

                    state.copy(
                        budgetedCategoryIds = budgetedIds,
                        categories = updatedCategories,
                        selectedCategoryId = resolveSelectedCategoryId(
                            categories = updatedCategories,
                            currentSelectedId = state.selectedCategoryId,
                            isEditMode = state.isEditMode,
                        ),
                    )
                }
            }
        }
    }

    private fun submitBudget() = intent {
        val currentState = state
        val categoryId = currentState.selectedCategoryId ?: return@intent
        val amount = currentState.amountInput.toLongOrNull() ?: return@intent
        if (!currentState.isSubmitEnabled) return@intent

        reduce {
            state.copy(isSubmitting = true)
        }

        val budgetId = currentState.budgetId
        if (budgetId == null) {
            setBudgetsUseCase.invoke(
                param = BudgetsParam(
                    categoryId = categoryId,
                    startDate = currentState.startDateRaw,
                    endDate = currentState.endDateRaw,
                    amountLimit = amount.toDouble(),
                    warningThreshold = currentState.warningThreshold,
                ),
            ).onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(BudgetManageSideEffect.NavigateBack)
            }.onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    BudgetManageSideEffect.ShowErrorBottomSheet(
                        type = BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType.SAVE_BUDGET,
                    ),
                )
            }
        } else {
            updateBudgetUseCase.invoke(
                param = BudgetUpdateParam(
                    id = budgetId,
                    categoryId = categoryId,
                    startDate = currentState.startDateRaw,
                    endDate = currentState.endDateRaw,
                    amountLimit = amount.toDouble(),
                    warningThreshold = currentState.warningThreshold,
                ),
            ).onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(BudgetManageSideEffect.NavigateBack)
            }.onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    BudgetManageSideEffect.ShowErrorBottomSheet(
                        type = BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType.UPDATE_BUDGET,
                    ),
                )
            }
        }
    }

    private fun requestDeleteBudget() = intent {
        val currentState = state
        if (!currentState.isEditMode || currentState.isSubmitting) return@intent

        val categoryName = currentState.selectedCategory?.name.orEmpty()

        postSideEffect(
            BudgetManageSideEffect.ShowDeleteBudgetConfirmationBottomSheet(
                categoryName = categoryName,
                startDateLabel = currentState.startDateLabel,
                endDateLabel = currentState.endDateLabel,
            ),
        )
    }

    private fun deleteBudget() = intent {
        val currentState = state
        val budgetId = currentState.budgetId ?: return@intent
        if (currentState.isSubmitting) return@intent

        reduce {
            state.copy(isSubmitting = true)
        }

        deleteBudgetUseCase.invoke(id = budgetId)
            .onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(BudgetManageSideEffect.NavigateBack)
            }
            .onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    BudgetManageSideEffect.ShowErrorBottomSheet(
                        type = BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType.DELETE_BUDGET,
                    ),
                )
            }
    }

    private fun resolveSelectedCategoryId(
        categories: List<BudgetManageState.Category>,
        currentSelectedId: Long?,
        isEditMode: Boolean,
    ): Long? {
        if (isEditMode) return currentSelectedId

        val currentAvailable = (currentSelectedId != null) &&
                categories.any { (it.id == currentSelectedId) && !it.isAlreadyBudgeted }

        return if (currentAvailable) {
            currentSelectedId
        } else {
            categories.firstOrNull { !it.isAlreadyBudgeted }?.id
        }
    }

    private fun sanitizeAmountInput(raw: String): String {
        val digitsOnly = raw.filter { it.isDigit() }
            .trimStart('0')
        return digitsOnly.take(MAX_AMOUNT_DIGITS)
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

    private companion object {
        const val MAX_AMOUNT_DIGITS = 12
    }
}
