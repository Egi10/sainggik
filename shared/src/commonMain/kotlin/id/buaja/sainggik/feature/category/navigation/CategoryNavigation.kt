package id.buaja.sainggik.feature.category.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import id.buaja.sainggik.feature.category.CategoryRoute
import id.buaja.sainggik.feature.root.extensions.animatedComposable
import kotlinx.serialization.Serializable

typealias OnCategoryDestination = (CategoryDestination) -> Unit

sealed interface CategoryDestination {
    data object NavigateBack : CategoryDestination
}

@Serializable
data object CategoryRoute

fun NavHostController.navigateToCategory() {
    navigate(route = CategoryRoute) {
        launchSingleTop = true
    }
}

fun NavGraphBuilder.categoryScreen(
    onCategoryDestination: OnCategoryDestination,
) {
    animatedComposable<CategoryRoute> {
        CategoryRoute(
            onCategoryDestination = onCategoryDestination,
        )
    }
}
