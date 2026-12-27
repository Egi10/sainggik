package id.buaja.sainggik.feature.category.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import id.buaja.sainggik.feature.category.CategoryRoute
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
    composable<CategoryRoute> {
        CategoryRoute(
            onCategoryDestination = onCategoryDestination,
        )
    }
}
