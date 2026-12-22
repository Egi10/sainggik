package id.buaja.sainggik.feature.budget.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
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

fun NavGraphBuilder.budgetScreen(
    onBudgetDestination: OnBudgetDestination,
) {
    composable<BudgetRoute> {
        BudgetRoute(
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

fun NavController.navigateToBudgetManage(
    budgetId: Long? = null,
    navOptions: NavOptions? = null,
) {
    navigate(
        route = BudgetManageRoute(budgetId = budgetId),
        navOptions = navOptions,
    )
}
