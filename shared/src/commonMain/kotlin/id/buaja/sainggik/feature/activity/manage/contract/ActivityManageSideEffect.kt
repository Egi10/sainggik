package id.buaja.sainggik.feature.activity.manage.contract

sealed interface ActivityManageSideEffect {
    data object NavigateBack : ActivityManageSideEffect
    data object NavigateToAddCategory : ActivityManageSideEffect
    data object ShowDatePickerBottomSheet : ActivityManageSideEffect
    data class ShowDeleteConfirmationBottomSheet(
        val categoryName: String,
        val dateLabel: String,
    ) : ActivityManageSideEffect

    data class ShowErrorBottomSheet(
        val type: ErrorType,
    ) : ActivityManageSideEffect {
        enum class ErrorType {
            LOAD_CATEGORIES,
            LOAD_TRANSACTION,
            SAVE_TRANSACTION,
            UPDATE_TRANSACTION,
            DELETE_TRANSACTION,
        }
    }
}
