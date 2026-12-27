package id.buaja.sainggik.feature.home.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import id.buaja.sainggik.feature.home.HomeRoute
import kotlinx.serialization.Serializable

typealias OnHomeDestination = (HomeDestination) -> Unit

sealed interface HomeDestination {
    data object NavigateToAddTransaction : HomeDestination
    data class NavigateToTransactionDetail(val transactionId: Long) : HomeDestination
    data object NavigateToActivity : HomeDestination
    data object NavigateToBudget : HomeDestination
    data object NavigateToBudgetHistory : HomeDestination
    data object NavigateToReport : HomeDestination
    data object NavigateToSettings : HomeDestination
}

@Serializable
data object HomeRoute

@Serializable
data object HomeBaseRoute

fun NavGraphBuilder.homeSection(
    bottomBarPadding: Dp = 0.dp,
    onHomeDestination: OnHomeDestination,
    settingDestination: NavGraphBuilder.() -> Unit,
) {
    navigation<HomeBaseRoute>(
        startDestination = HomeRoute,
    ) {
        composable<HomeRoute> {
            HomeRoute(
                modifier = Modifier.padding(bottom = bottomBarPadding),
                onHomeDestination = onHomeDestination,
            )
        }
        settingDestination()
    }
}
