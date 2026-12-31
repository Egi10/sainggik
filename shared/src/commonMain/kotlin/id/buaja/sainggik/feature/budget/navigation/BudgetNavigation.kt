package id.buaja.sainggik.feature.budget.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.navOptions
import androidx.navigation.toRoute
import id.buaja.sainggik.feature.budget.bulk.BudgetBulkManageRoute
import id.buaja.sainggik.feature.budget.history.BudgetHistoryRoute
import id.buaja.sainggik.feature.budget.main.BudgetRoute
import id.buaja.sainggik.feature.budget.manage.BudgetManageRoute
import id.buaja.sainggik.feature.root.extensions.animatedComposable
import kotlinx.serialization.Serializable

@Serializable
data object BudgetRoute

@Serializable
data class BudgetManageRoute(
    val budgetId: Long? = null,
)

@Serializable
data object BudgetBulkManageRoute

@Serializable
data object BudgetHistoryRoute

fun NavGraphBuilder.budgetScreen(
    bottomBarPadding: Dp = 0.dp,
    onBudgetDestination: OnBudgetDestination,
) {
    composable<BudgetRoute> {
        BudgetRoute(
            modifier = Modifier.padding(bottom = bottomBarPadding),
            onBudgetDestination = onBudgetDestination,
        )
    }
}

fun NavGraphBuilder.budgetManageScreen(
    onBudgetManageDestination: OnBudgetManageDestination,
) {
    animatedComposable<BudgetManageRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<BudgetManageRoute>()
        BudgetManageRoute(
            budgetId = route.budgetId,
            onBudgetManageDestination = onBudgetManageDestination,
        )
    }
}

fun NavGraphBuilder.budgetBulkManageScreen(
    onDestination: OnBudgetBulkManageDestination,
) {
    animatedComposable<BudgetBulkManageRoute> {
        BudgetBulkManageRoute(
            onDestination = onDestination,
        )
    }
}

fun NavGraphBuilder.budgetHistoryScreen(
    onBudgetHistoryDestination: OnBudgetHistoryDestination,
) {
    animatedComposable<BudgetHistoryRoute> {
        BudgetHistoryRoute(
            onBudgetHistoryDestination = onBudgetHistoryDestination,
        )
    }
}

fun NavController.navigateToBudgetManage(
    budgetId: Long? = null,
    navOptions: NavOptions? = null,
) {
    navigate(
        route = BudgetManageRoute(budgetId = budgetId),
        navOptions = navOptions,
    )
}

fun NavController.navigateToBudgetBulkManage(
    navOptions: NavOptions? = null,
) {
    navigate(
        route = BudgetBulkManageRoute,
        navOptions = navOptions ?: navOptions {
            launchSingleTop = true
        },
    )
}

fun NavController.navigateToBudgetHistory(
    navOptions: NavOptions? = null,
) {
    navigate(
        route = BudgetHistoryRoute,
        navOptions = navOptions,
    )
}
