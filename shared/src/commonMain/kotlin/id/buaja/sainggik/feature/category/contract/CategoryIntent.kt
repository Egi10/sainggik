package id.buaja.sainggik.feature.category.contract

import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory

sealed interface CategoryIntent {
    data object Init : CategoryIntent
    data object OnBackClick : CategoryIntent
    data object OnRetryClick : CategoryIntent
    data class OnTypeSelected(val type: TypeCategory) : CategoryIntent
    data object OnAddCategoryClick : CategoryIntent
    data class OnEditCategoryClick(val category: CategoryOverview) : CategoryIntent
    data class OnDeleteCategoryClick(val category: CategoryOverview) : CategoryIntent
    data class OnNameChanged(val name: String) : CategoryIntent
    data class OnIconSelected(val resourceName: String) : CategoryIntent
    data object OnSubmitFormClick : CategoryIntent
    data class OnConfirmDeleteClick(val categoryId: Long) : CategoryIntent
}
