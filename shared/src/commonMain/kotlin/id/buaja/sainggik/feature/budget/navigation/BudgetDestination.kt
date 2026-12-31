package id.buaja.sainggik.feature.budget.navigation

typealias OnBudgetDestination = (BudgetDestination) -> Unit
typealias OnBudgetManageDestination = (BudgetManageDestination) -> Unit
typealias OnBudgetBulkManageDestination = (BudgetBulkManageDestination) -> Unit
typealias OnBudgetHistoryDestination = (BudgetHistoryDestination) -> Unit

sealed interface BudgetDestination {
    data object NavigateToAddBudget : BudgetDestination
    data object NavigateToBulkAddBudget : BudgetDestination
    data class NavigateToEditBudget(val budgetId: Long) : BudgetDestination
    data object NavigateToHistory : BudgetDestination
    data object NavigateToManageCategory : BudgetDestination
}

sealed interface BudgetManageDestination {
    data object NavigateBack : BudgetManageDestination
    data object NavigateToAddCategory : BudgetManageDestination
    data class NavigateToRecordIncome(val initialDateRaw: String) : BudgetManageDestination
}

sealed interface BudgetBulkManageDestination {
    data object NavigateBack : BudgetBulkManageDestination
    data object NavigateToAddCategory : BudgetBulkManageDestination
    data class NavigateToRecordIncome(val initialDateRaw: String) : BudgetBulkManageDestination
}

sealed interface BudgetHistoryDestination {
    data object NavigateBack : BudgetHistoryDestination
}
