package id.buaja.sainggik.feature.budget.history

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryIntent
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import id.buaja.sainggik.feature.budget.history.contract.OnBudgetHistoryIntent
import id.buaja.sainggik.feature.budget.history.section.BudgetHistoryContentSection
import id.buaja.sainggik.feature.budget.history.section.BudgetHistoryEmptySection
import id.buaja.sainggik.feature.budget.history.section.BudgetHistoryLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_error_load_data
import sainggik.shared.generated.resources.label_back
import sainggik.shared.generated.resources.label_budget_history

@Composable
internal fun BudgetHistoryScreen(
    state: BudgetHistoryState,
    onIntent: OnBudgetHistoryIntent,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets(),
        topBar = {
            SainggikTopBar(
                modifier = Modifier.statusBarsPadding(),
                title = stringResource(Res.string.label_budget_history),
                mode = SainggikTopBarMode.BACK,
                navigationContentDescription = stringResource(Res.string.label_back),
                onNavigationClick = {
                    onIntent.invoke(BudgetHistoryIntent.OnBackClick)
                },
            )
        },
    ) { paddingValues ->
        BudgetHistoryContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
                .navigationBarsPadding(),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun BudgetHistoryContent(
    state: BudgetHistoryState,
    onIntent: OnBudgetHistoryIntent,
    modifier: Modifier = Modifier,
) {
    when (state) {
        BudgetHistoryState.Loading -> {
            BudgetHistoryLoadingSection(
                modifier = modifier,
            )
        }

        BudgetHistoryState.Empty -> {
            BudgetHistoryEmptySection(
                modifier = modifier,
                onViewActiveBudgetClick = {
                    onIntent.invoke(BudgetHistoryIntent.OnBackClick)
                },
            )
        }

        is BudgetHistoryState.Content -> {
            BudgetHistoryContentSection(
                modifier = modifier,
                state = state,
                onIntent = onIntent,
            )
        }

        is BudgetHistoryState.Error -> {
            ErrorState(
                modifier = modifier,
                description = state.message.ifBlank {
                    stringResource(Res.string.desc_error_load_data)
                },
                onRetryClick = {
                    onIntent.invoke(BudgetHistoryIntent.OnRetryClick)
                },
            )
        }
    }
}

@Preview
@Composable
private fun BudgetHistoryScreenLoadingPreview() {
    SainggikTheme {
        BudgetHistoryScreen(
            state = BudgetHistoryState.Loading,
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryScreenEmptyPreview() {
    SainggikTheme {
        BudgetHistoryScreen(
            state = BudgetHistoryState.Empty,
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryScreenContentPreview() {
    SainggikTheme {
        BudgetHistoryScreen(
            state = BudgetHistoryState.Content(
                cycles = listOf(
                    BudgetHistoryState.Content.CycleOption(
                        periodLabel = "26 Nov – 25 Des 2026",
                        rawStartDate = "2026-11-26",
                        rawEndDate = "2026-12-25",
                        year = 2026,
                        totalSpent = 5_620_000.0,
                        totalLimit = 6_000_000.0,
                        totalRemaining = 380_000.0,
                    ),
                ),
                selectedCycle = BudgetHistoryState.Content.Cycle(
                    periodLabel = "26 Nov – 25 Des 2026",
                    shortMonthLabel = "Nov–Des",
                    rawStartDate = "2026-11-26",
                    rawEndDate = "2026-12-25",
                    year = 2026,
                    totalSpent = 5_620_000.0,
                    totalLimit = 6_000_000.0,
                    totalRemaining = 380_000.0,
                    overlimitCount = 1,
                    categories = listOf(
                        BudgetHistoryState.Content.Category(
                            budgetId = 1,
                            categoryId = 1,
                            name = "Makanan & Minuman",
                            iconResourceName = "ic_food",
                            budgetAmount = 1_500_000.0,
                            spentAmount = 1_650_000.0,
                            progress = 110,
                        ),
                        BudgetHistoryState.Content.Category(
                            budgetId = 2,
                            categoryId = 3,
                            name = "Belanja",
                            iconResourceName = "ic_shopping",
                            budgetAmount = 1_500_000.0,
                            spentAmount = 1_320_000.0,
                            progress = 88,
                        ),
                    ),
                    comparison = BudgetHistoryState.Content.Comparison(
                        referenceShortLabel = "Des–Jan",
                        primaryShortLabel = "Des–Jan",
                        source = BudgetComparisonSource.ACTIVE_CYCLE,
                        overallDeltaPercent = -13,
                        items = listOf(
                            BudgetHistoryState.Content.ComparisonItem(
                                categoryId = 1,
                                name = "Makanan & Minuman",
                                primarySpent = 1_275_000.0,
                                baselineSpent = 1_100_000.0,
                                deltaPercent = 16,
                            ),
                            BudgetHistoryState.Content.ComparisonItem(
                                categoryId = 4,
                                name = "Tagihan",
                                primarySpent = 900_000.0,
                                baselineSpent = 1_000_000.0,
                                deltaPercent = -10,
                            ),
                        ),
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryScreenFirstCyclePreview() {
    SainggikTheme {
        BudgetHistoryScreen(
            state = BudgetHistoryState.Content(
                cycles = listOf(
                    BudgetHistoryState.Content.CycleOption(
                        periodLabel = "26 Nov – 25 Des 2026",
                        rawStartDate = "2026-11-26",
                        rawEndDate = "2026-12-25",
                        year = 2026,
                        totalSpent = 5_620_000.0,
                        totalLimit = 6_000_000.0,
                        totalRemaining = 380_000.0,
                    ),
                ),
                selectedCycle = BudgetHistoryState.Content.Cycle(
                    periodLabel = "26 Nov – 25 Des 2026",
                    shortMonthLabel = "Nov–Des",
                    rawStartDate = "2026-11-26",
                    rawEndDate = "2026-12-25",
                    year = 2026,
                    totalSpent = 5_620_000.0,
                    totalLimit = 6_000_000.0,
                    totalRemaining = 380_000.0,
                    overlimitCount = 1,
                    categories = listOf(
                        BudgetHistoryState.Content.Category(
                            budgetId = 1,
                            categoryId = 1,
                            name = "Makanan & Minuman",
                            iconResourceName = "ic_food",
                            budgetAmount = 1_500_000.0,
                            spentAmount = 1_650_000.0,
                            progress = 110,
                        ),
                    ),
                    comparison = null,
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryScreenErrorPreview() {
    SainggikTheme {
        BudgetHistoryScreen(
            state = BudgetHistoryState.Error(message = ""),
            onIntent = {},
        )
    }
}
