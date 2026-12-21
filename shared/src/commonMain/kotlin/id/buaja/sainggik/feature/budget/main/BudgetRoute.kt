package id.buaja.sainggik.feature.budget.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.feature.budget.main.contract.BudgetIntent
import id.buaja.sainggik.feature.budget.main.contract.BudgetSideEffect
import id.buaja.sainggik.feature.budget.navigation.BudgetDestination
import id.buaja.sainggik.feature.budget.navigation.OnBudgetDestination
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Composable
internal fun BudgetRoute(
    onBudgetDestination: OnBudgetDestination,
    modifier: Modifier = Modifier,
    viewModel: BudgetViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onIntent(
            intent = BudgetIntent.Init,
        )
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            BudgetSideEffect.NavigateToAddBudget -> {
                onBudgetDestination.invoke(BudgetDestination.NavigateToAddBudget)
            }

            is BudgetSideEffect.NavigateToEditBudget -> {
                onBudgetDestination.invoke(
                    BudgetDestination.NavigateToEditBudget(budgetId = sideEffect.budgetId),
                )
            }

            BudgetSideEffect.NavigateToHistory -> {
                onBudgetDestination.invoke(BudgetDestination.NavigateToHistory)
            }
        }
    }

    BudgetScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )
}
