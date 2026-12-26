package id.buaja.sainggik.feature.activity.detail.contract

sealed interface ActivityDetailSideEffect {
    data object NavigateBack : ActivityDetailSideEffect
    data class NavigateToEditTransaction(val transactionId: Long) : ActivityDetailSideEffect
    data class ShareTransaction(val shareText: String) : ActivityDetailSideEffect
    data class ShowDeleteConfirmationBottomSheet(
        val amountFormatted: String,
        val title: String,
    ) : ActivityDetailSideEffect

    data object ShowDeleteErrorBottomSheet : ActivityDetailSideEffect
}
