package id.buaja.sainggik.feature.activity.detail.contract

typealias OnActivityDetailIntent = (ActivityDetailIntent) -> Unit

sealed interface ActivityDetailIntent {
    data class Init(val transactionId: Long) : ActivityDetailIntent
    data object OnBackClick : ActivityDetailIntent
    data object OnShareClick : ActivityDetailIntent
    data object OnEditClick : ActivityDetailIntent
    data object OnDeleteClick : ActivityDetailIntent
    data object OnConfirmDelete : ActivityDetailIntent
    data object OnRetryClick : ActivityDetailIntent
}
