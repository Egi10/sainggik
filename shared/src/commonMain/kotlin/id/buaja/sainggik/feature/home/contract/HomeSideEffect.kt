package id.buaja.sainggik.feature.home.contract

sealed interface HomeSideEffect {
    data object NavigateToAddTransaction : HomeSideEffect
    data class NavigateToTransactionDetail(val transactionId: Long) : HomeSideEffect
    data object NavigateToActivity : HomeSideEffect
    data object NavigateToBudget : HomeSideEffect
    data object NavigateToBudgetHistory : HomeSideEffect
    data object NavigateToReport : HomeSideEffect
    data object NavigateToSettings : HomeSideEffect
}
