package id.buaja.sainggik.feature.budget.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.History
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.AppHeader
import id.buaja.sainggik.core.ui.AppHeaderMode
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.feature.budget.main.contract.BudgetIntent
import id.buaja.sainggik.feature.budget.main.contract.BudgetState
import id.buaja.sainggik.feature.budget.main.contract.OnBudgetIntent
import id.buaja.sainggik.feature.budget.main.section.BudgetActiveSection
import id.buaja.sainggik.feature.budget.main.section.BudgetEmptySection
import id.buaja.sainggik.feature.budget.main.section.BudgetExpiredCycleSection
import id.buaja.sainggik.feature.budget.main.section.BudgetLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_error_load_data
import sainggik.shared.generated.resources.label_budget_history
import sainggik.shared.generated.resources.label_budget_not_set
import sainggik.shared.generated.resources.title_budget

@Composable
internal fun BudgetScreen(
    state: BudgetState,
    onIntent: OnBudgetIntent,
    modifier: Modifier = Modifier,
) {
    val headerSubtitle = when (state) {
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

    val headerMode = when (state) {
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

    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets(),
        topBar = {
            AppHeader(
                modifier = Modifier.statusBarsPadding(),
                title = stringResource(Res.string.title_budget),
                subtitle = headerSubtitle,
                mode = headerMode,
            )
        },
    ) { paddingValues ->
        BudgetContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun BudgetContent(
    state: BudgetState,
    onIntent: OnBudgetIntent,
    modifier: Modifier = Modifier,
) {
    when (state) {
        BudgetState.Loading -> {
            BudgetLoadingSection(
                modifier = modifier,
            )
        }

        BudgetState.Empty -> {
            BudgetEmptySection(
                modifier = modifier,
                onAddBudgetClick = {
                    onIntent.invoke(BudgetIntent.OnAddBudgetClick)
                },
            )
        }

        is BudgetState.ExpiredCycle -> {
            BudgetExpiredCycleSection(
                modifier = modifier,
                state = state,
                onAddBudgetClick = {
                    onIntent.invoke(BudgetIntent.OnAddBudgetClick)
                },
                onCopyFromPreviousCycleClick = {
                    onIntent.invoke(BudgetIntent.OnCopyFromPreviousCycleClick)
                },
                onHistoryClick = {
                    onIntent.invoke(BudgetIntent.OnHistoryClick)
                },
            )
        }

        is BudgetState.Active -> {
            BudgetActiveSection(
                modifier = modifier,
                state = state,
                onIntent = onIntent,
            )
        }

        is BudgetState.Error -> {
            ErrorState(
                modifier = modifier,
                description = state.message.ifBlank {
                    stringResource(Res.string.desc_error_load_data)
                },
                onRetryClick = {
                    onIntent.invoke(BudgetIntent.OnRetryClick)
                },
            )
        }
    }
}

@Preview
@Composable
private fun BudgetScreenLoadingPreview() {
    SainggikTheme {
        BudgetScreen(
            state = BudgetState.Loading,
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetScreenEmptyPreview() {
    SainggikTheme {
        BudgetScreen(
            state = BudgetState.Empty,
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetScreenExpiredCyclePreview() {
    SainggikTheme {
        BudgetScreen(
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

@Preview
@Composable
private fun BudgetScreenActivePreview() {
    SainggikTheme {
        BudgetScreen(
            state = BudgetState.Active(
                periodLabel = "26 Des 2026 – 25 Jan 2027",
                shortPeriodLabel = "26 Des – 25 Jan",
                nextResetDateLabel = "26 Jan 2027",
                totalLimit = 6_000_000.0,
                totalSpent = 4_050_000.0,
                totalRemaining = 1_950_000.0,
                usedPercentage = 68,
                warningCategoryCount = 1,
                categories = listOf(
                    BudgetState.Active.Category(
                        budgetId = 1,
                        categoryId = 1,
                        name = "Makanan & Minuman",
                        iconResourceName = "ic_food",
                        budgetAmount = 1_500_000.0,
                        spentAmount = 1_275_000.0,
                        remainingAmount = 225_000.0,
                        progress = 85,
                        status = BudgetState.Active.Category.Status.WARNING,
                    ),
                    BudgetState.Active.Category(
                        budgetId = 2,
                        categoryId = 4,
                        name = "Tagihan",
                        iconResourceName = "ic_bills",
                        budgetAmount = 1_200_000.0,
                        spentAmount = 900_000.0,
                        remainingAmount = 300_000.0,
                        progress = 75,
                        status = BudgetState.Active.Category.Status.SAFE,
                    ),
                    BudgetState.Active.Category(
                        budgetId = 3,
                        categoryId = 3,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                        budgetAmount = 1_500_000.0,
                        spentAmount = 1_035_000.0,
                        remainingAmount = 465_000.0,
                        progress = 69,
                        status = BudgetState.Active.Category.Status.SAFE,
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetScreenErrorPreview() {
    SainggikTheme {
        BudgetScreen(
            state = BudgetState.Error(""),
            onIntent = {},
        )
    }
}
