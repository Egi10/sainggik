package id.buaja.sainggik.feature.activity.main.contract

sealed interface ActivitySideEffect {
    data object NavigateToAddTransaction : ActivitySideEffect
    data class NavigateToTransactionDetail(val transactionId: Long) : ActivitySideEffect
    data object ShowPeriodFilterSheet : ActivitySideEffect
}
