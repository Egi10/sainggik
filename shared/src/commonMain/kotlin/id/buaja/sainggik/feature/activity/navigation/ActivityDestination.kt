package id.buaja.sainggik.feature.activity.navigation

typealias OnActivityDestination = (ActivityDestination) -> Unit
typealias OnActivityDetailDestination = (ActivityDetailDestination) -> Unit
typealias OnActivityManageDestination = (ActivityManageDestination) -> Unit

sealed interface ActivityDestination {
    data object NavigateToAddTransaction : ActivityDestination
    data class NavigateToTransactionDetail(val transactionId: Long) : ActivityDestination
}

sealed interface ActivityDetailDestination {
    data object NavigateBack : ActivityDetailDestination
    data class NavigateToEditTransaction(val transactionId: Long) : ActivityDetailDestination
}

sealed interface ActivityManageDestination {
    data object NavigateBack : ActivityManageDestination
    data object NavigateToAddCategory : ActivityManageDestination
}
