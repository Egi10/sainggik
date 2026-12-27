package id.buaja.sainggik.feature.category.contract

import id.buaja.sainggik.domain.model.category.CategoryOverview

sealed interface CategorySideEffect {
    data object NavigateBack : CategorySideEffect
    data object ShowFormBottomSheet : CategorySideEffect
    data object DismissFormBottomSheet : CategorySideEffect
    data class ShowDeleteConfirmBottomSheet(
        val category: CategoryOverview,
    ) : CategorySideEffect

    data object DismissDeleteConfirmBottomSheet : CategorySideEffect
    data class ShowDeleteBlockedBottomSheet(
        val category: CategoryOverview,
    ) : CategorySideEffect

    data class ShowErrorBottomSheet(
        val action: ErrorAction,
    ) : CategorySideEffect {
        enum class ErrorAction {
            SAVE,
            DELETE,
        }
    }
}
