package id.buaja.sainggik.feature.activity.navigation

typealias OnActivityDestination = (ActivityDestination) -> Unit
typealias OnActivityManageDestination = (ActivityManageDestination) -> Unit

sealed interface ActivityDestination {
    data object NavigateToAddTransaction : ActivityDestination
    data class NavigateToEditTransaction(val transactionId: Long) : ActivityDestination
}

sealed interface ActivityManageDestination {
    data object NavigateBack : ActivityManageDestination
    data object NavigateToAddCategory : ActivityManageDestination
}
