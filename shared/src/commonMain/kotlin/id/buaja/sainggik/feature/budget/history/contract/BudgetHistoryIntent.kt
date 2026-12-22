package id.buaja.sainggik.feature.budget.history.contract

typealias OnBudgetHistoryIntent = (BudgetHistoryIntent) -> Unit

sealed interface BudgetHistoryIntent {
    data object Init : BudgetHistoryIntent
    data object OnBackClick : BudgetHistoryIntent
    data object OnRetryClick : BudgetHistoryIntent
    data object OnPreviousCycleClick : BudgetHistoryIntent
    data object OnNextCycleClick : BudgetHistoryIntent
    data object OnOpenCyclePickerClick : BudgetHistoryIntent
    data class OnSelectPickerYear(val year: Int) : BudgetHistoryIntent
    data class OnSelectCycle(val cycleId: String) : BudgetHistoryIntent
}
