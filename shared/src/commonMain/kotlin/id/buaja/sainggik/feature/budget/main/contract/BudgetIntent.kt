package id.buaja.sainggik.feature.budget.main.contract

typealias OnBudgetIntent = (BudgetIntent) -> Unit

sealed interface BudgetIntent {
    data object Init : BudgetIntent
    data class OnFilterSelected(val filter: BudgetState.Active.Filter) : BudgetIntent
    data object OnDismissWarningBanner : BudgetIntent
    data object OnAddBudgetClick : BudgetIntent
    data object OnBulkAddBudgetClick : BudgetIntent
    data class OnBudgetItemClick(val budgetId: Long) : BudgetIntent
    data object OnHistoryClick : BudgetIntent
    data object OnCopyFromPreviousCycleClick : BudgetIntent
    data object OnRetryClick : BudgetIntent
}
