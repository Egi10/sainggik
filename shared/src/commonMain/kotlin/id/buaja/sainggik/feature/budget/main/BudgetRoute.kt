package id.buaja.sainggik.feature.budget.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.feature.budget.main.contract.BudgetIntent
import id.buaja.sainggik.feature.budget.main.contract.BudgetSideEffect
import id.buaja.sainggik.feature.budget.navigation.BudgetDestination
import id.buaja.sainggik.feature.budget.navigation.OnBudgetDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_add_category
import sainggik.shared.generated.resources.button_later
import sainggik.shared.generated.resources.desc_empty_budget_category
import sainggik.shared.generated.resources.title_empty_budget_category

@Composable
internal fun BudgetRoute(
    onBudgetDestination: OnBudgetDestination,
    modifier: Modifier = Modifier,
    viewModel: BudgetViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var showEmptyCategorySheet by remember { mutableStateOf(false) }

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

            BudgetSideEffect.NavigateToBulkAddBudget -> {
                onBudgetDestination.invoke(BudgetDestination.NavigateToBulkAddBudget)
            }

            is BudgetSideEffect.NavigateToEditBudget -> {
                onBudgetDestination.invoke(
                    BudgetDestination.NavigateToEditBudget(budgetId = sideEffect.budgetId),
                )
            }

            BudgetSideEffect.NavigateToHistory -> {
                onBudgetDestination.invoke(BudgetDestination.NavigateToHistory)
            }

            BudgetSideEffect.ShowEmptyCategorySheet -> {
                showEmptyCategorySheet = true
            }
        }
    }

    BudgetScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    if (showEmptyCategorySheet) {
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Warning,
            title = stringResource(Res.string.title_empty_budget_category),
            description = stringResource(Res.string.desc_empty_budget_category),
            primaryButtonText = stringResource(Res.string.button_add_category),
            primaryButtonLeadingIcon = SainggikIcon.Add,
            onPrimaryClick = {
                showEmptyCategorySheet = false
                onBudgetDestination.invoke(BudgetDestination.NavigateToManageCategory)
            },
            secondaryButtonText = stringResource(Res.string.button_later),
            onDismiss = {
                showEmptyCategorySheet = false
            },
        )
    }
}
