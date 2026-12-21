package id.buaja.sainggik.feature.budget.navigation

typealias OnBudgetDestination = (BudgetDestination) -> Unit

sealed interface BudgetDestination {
    data object NavigateToAddBudget : BudgetDestination
    data class NavigateToEditBudget(val budgetId: Long) : BudgetDestination
    data object NavigateToHistory : BudgetDestination
}
