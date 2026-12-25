package id.buaja.sainggik.feature.budget.main.component

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.History
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.AppHeader
import id.buaja.sainggik.core.ui.AppHeaderMode
import id.buaja.sainggik.feature.budget.main.contract.BudgetIntent
import id.buaja.sainggik.feature.budget.main.contract.BudgetState
import id.buaja.sainggik.feature.budget.main.contract.OnBudgetIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_history
import sainggik.shared.generated.resources.label_budget_not_set
import sainggik.shared.generated.resources.title_budget

@Composable
internal fun BudgetTopBar(
    state: BudgetState,
    onIntent: OnBudgetIntent,
    modifier: Modifier = Modifier,
) {
    val subtitle = when (state) {
        BudgetState.Empty -> {
            stringResource(Res.string.label_budget_not_set)
        }

        is BudgetState.ExpiredCycle -> {
            state.periodLabel.takeIf { it.isNotEmpty() }
        }

        is BudgetState.Active -> {
            state.periodLabel.takeIf { it.isNotEmpty() }
        }

        BudgetState.Loading, is BudgetState.Error -> {
            null
        }
    }

    val mode = when (state) {
        is BudgetState.Active -> {
            AppHeaderMode.IconWithAction(
                icon = SainggikIcon.History,
                iconContentDescription = stringResource(Res.string.label_budget_history),
                onIconClick = {
                    onIntent.invoke(BudgetIntent.OnHistoryClick)
                },
                actionText = stringResource(Res.string.title_budget),
                actionLeadingIcon = SainggikIcon.Add,
                onActionClick = {
                    onIntent.invoke(BudgetIntent.OnAddBudgetClick)
                },
            )
        }

        is BudgetState.ExpiredCycle -> {
            AppHeaderMode.IconOnly(
                icon = SainggikIcon.History,
                contentDescription = stringResource(Res.string.label_budget_history),
                onClick = {
                    onIntent.invoke(BudgetIntent.OnHistoryClick)
                },
            )
        }

        BudgetState.Loading,
        BudgetState.Empty,
        is BudgetState.Error -> {
            AppHeaderMode.None
        }
    }

    AppHeader(
        modifier = modifier.statusBarsPadding(),
        title = stringResource(Res.string.title_budget),
        subtitle = subtitle,
        mode = mode,
    )
}

@Preview(name = "BudgetTopBar - Empty")
@Composable
private fun BudgetTopBarEmptyPreview() {
    SainggikTheme {
        BudgetTopBar(
            state = BudgetState.Empty,
            onIntent = {},
        )
    }
}

@Preview(name = "BudgetTopBar - ExpiredCycle")
@Composable
private fun BudgetTopBarExpiredCyclePreview() {
    SainggikTheme {
        BudgetTopBar(
            state = BudgetState.ExpiredCycle(
                periodLabel = "27 Des 2026 – 26 Jan 2027",
                previousPeriodLabel = "25 Nov – 26 Des 2026",
                todayLabel = "27 Des 2026",
                previousTotalSpent = 5_620_000.0,
                previousTotalRemaining = 380_000.0,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "BudgetTopBar - Active")
@Composable
private fun BudgetTopBarActivePreview() {
    SainggikTheme {
        BudgetTopBar(
            state = BudgetState.Active(
                periodLabel = "26 Des 2026 – 25 Jan 2027",
                shortPeriodLabel = "26 Des – 25 Jan",
                nextResetDateLabel = "26 Jan 2027",
                totalLimit = 6_000_000.0,
                totalSpent = 4_050_000.0,
                totalRemaining = 1_950_000.0,
                usedPercentage = 68,
                warningCategoryCount = 0,
            ),
            onIntent = {},
        )
    }
}
