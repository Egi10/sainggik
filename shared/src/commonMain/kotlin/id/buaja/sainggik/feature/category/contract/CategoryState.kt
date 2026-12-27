package id.buaja.sainggik.feature.category.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory

@Immutable
data class CategoryState(
    val selectedType: TypeCategory = TypeCategory.EXPENSE,
    val cachedCategories: List<CategoryOverview> = emptyList(),
    val hasLoadedOnce: Boolean = false,
    val contentState: CategoryContentState = CategoryContentState.Loading,
    val formState: FormState = FormState(),
    val isDeleting: Boolean = false,
) {
    @Stable
    sealed interface CategoryContentState {
        @Immutable
        data object Loading : CategoryContentState

        @Immutable
        data class Error(
            val message: String,
        ) : CategoryContentState

        @Immutable
        data object Empty : CategoryContentState

        @Immutable
        data class Content(
            val categories: List<CategoryOverview>,
        ) : CategoryContentState
    }

    @Immutable
    data class FormState(
        val editingCategory: CategoryOverview? = null,
        val name: String = "",
        val selectedIconResourceName: String = "ic_food",
        val showNameError: Boolean = false,
        val isSubmitting: Boolean = false,
    ) {
        val isEditMode: Boolean
            get() = editingCategory != null
    }
}
