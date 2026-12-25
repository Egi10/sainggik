package id.buaja.sainggik.feature.activity.navigation

typealias OnActivityDestination = (ActivityDestination) -> Unit

sealed interface ActivityDestination {
    data object NavigateToAddTransaction : ActivityDestination
    data class NavigateToEditTransaction(val transactionId: Long) : ActivityDestination
}
