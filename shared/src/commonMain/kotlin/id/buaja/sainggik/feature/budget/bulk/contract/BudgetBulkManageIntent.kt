package id.buaja.sainggik.feature.budget.bulk.contract

sealed interface BudgetBulkManageIntent {
    data object Init : BudgetBulkManageIntent
    data object OnBackClick : BudgetBulkManageIntent
    data object OnStartDateClick : BudgetBulkManageIntent
    data object OnEndDateClick : BudgetBulkManageIntent
    data class OnDateRangeApplied(
        val startDateRaw: String,
        val endDateRaw: String,
    ) : BudgetBulkManageIntent

    data class OnToggleCategory(val categoryId: Long) : BudgetBulkManageIntent
    data object OnToggleSelectAll : BudgetBulkManageIntent
    data class OnAmountChanged(
        val categoryId: Long,
        val value: String,
    ) : BudgetBulkManageIntent

    data class OnWarningThresholdSelected(val threshold: Int) : BudgetBulkManageIntent
    data object OnRecordIncomeClick : BudgetBulkManageIntent
    data object OnSubmitClick : BudgetBulkManageIntent
    data object OnAddCategoryClick : BudgetBulkManageIntent
}
