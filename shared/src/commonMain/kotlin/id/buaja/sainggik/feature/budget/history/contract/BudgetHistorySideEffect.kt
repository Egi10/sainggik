package id.buaja.sainggik.feature.budget.history.contract

sealed interface BudgetHistorySideEffect {
    data object NavigateBack : BudgetHistorySideEffect
    data object ShowCyclePickerBottomSheet : BudgetHistorySideEffect
}
