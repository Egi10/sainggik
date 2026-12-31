package id.buaja.sainggik.feature.budget.main.contract

sealed interface BudgetSideEffect {
    data object NavigateToAddBudget : BudgetSideEffect
    data object NavigateToBulkAddBudget : BudgetSideEffect
    data class NavigateToEditBudget(val budgetId: Long) : BudgetSideEffect
    data object NavigateToHistory : BudgetSideEffect
    data object ShowEmptyCategorySheet : BudgetSideEffect
}
