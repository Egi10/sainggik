package id.buaja.sainggik.feature.budget.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import id.buaja.sainggik.feature.budget.main.BudgetRoute
import kotlinx.serialization.Serializable

@Serializable
data object BudgetRoute

fun NavGraphBuilder.budgetScreen(
    onBudgetDestination: OnBudgetDestination,
) {
    composable<BudgetRoute> {
        BudgetRoute(
            onBudgetDestination = onBudgetDestination,
        )
    }
}
