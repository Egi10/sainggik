package id.buaja.sainggik.feature.budget.manage.contract

sealed interface BudgetManageIntent {
    data class Init(val budgetId: Long?) : BudgetManageIntent
    data object OnBackClick : BudgetManageIntent
    data class OnCategorySelected(val categoryId: Long) : BudgetManageIntent
    data class OnAmountChanged(val value: String) : BudgetManageIntent
    data class OnAmountPresetSelected(val amount: Long) : BudgetManageIntent
    data object OnUseRemainingAmountClick : BudgetManageIntent
    data object OnRecordIncomeClick : BudgetManageIntent
    data object OnAdjustOtherBudgetsClick : BudgetManageIntent
    data object OnStartDateClick : BudgetManageIntent
    data object OnEndDateClick : BudgetManageIntent
    data class OnDateRangeApplied(
        val startDateRaw: String,
        val endDateRaw: String,
    ) : BudgetManageIntent
    data class OnWarningThresholdSelected(val threshold: Int) : BudgetManageIntent
    data object OnSubmitClick : BudgetManageIntent
    data object OnDeleteClick : BudgetManageIntent
    data object OnConfirmDeleteBudget : BudgetManageIntent
    data object OnAddCategoryClick : BudgetManageIntent
}
