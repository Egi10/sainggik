package id.buaja.sainggik.feature.budget.history.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.feature.budget.history.component.BudgetHistoryComparisonCard
import id.buaja.sainggik.feature.budget.history.component.BudgetHistoryComparisonUnavailableCard
import id.buaja.sainggik.feature.budget.history.component.BudgetHistoryCycleSelector
import id.buaja.sainggik.feature.budget.history.component.BudgetHistorySummaryCard
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryIntent
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import id.buaja.sainggik.feature.budget.history.contract.OnBudgetHistoryIntent

@Composable
internal fun BudgetHistoryContentSection(
    state: BudgetHistoryState.Content,
    onIntent: OnBudgetHistoryIntent,
    modifier: Modifier = Modifier,
) {
    val cycle = state.selectedCycle

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterXs,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        BudgetHistoryCycleSelector(
            periodLabel = state.selectedCycleOption.periodLabel,
            canGoPrevious = state.canGoPrevious,
            canGoNext = state.canGoNext,
            onPreviousClick = {
                onIntent.invoke(BudgetHistoryIntent.OnPreviousCycleClick)
            },
            onNextClick = {
                onIntent.invoke(BudgetHistoryIntent.OnNextCycleClick)
            },
            onOpenPickerClick = {
                onIntent.invoke(BudgetHistoryIntent.OnOpenCyclePickerClick)
            },
        )

        BudgetHistorySummaryCard(
            cycle = cycle,
        )

        val comparison = cycle.comparison
        if (comparison != null) {
            BudgetHistoryComparisonCard(
                comparison = comparison,
            )
        } else {
            BudgetHistoryComparisonUnavailableCard()
        }

        BudgetHistoryAllocationSection(
            categories = cycle.categories,
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryContentWithComparisonPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            val cycle = previewCycle(withComparison = true)
            BudgetHistoryContentSection(
                state = BudgetHistoryState.Content(
                    cycles = listOf(
                        previewCycleOption(),
                        previewCycleOption(
                            periodLabel = "26 Okt – 25 Nov 2026",
                            rawStartDate = "2026-10-26",
                            rawEndDate = "2026-11-25",
                        ),
                    ),
                    selectedIndex = 0,
                    selectedCycle = cycle,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview
@Composable
private fun BudgetHistoryContentFirstCyclePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            val cycle = previewCycle(withComparison = false)
            BudgetHistoryContentSection(
                state = BudgetHistoryState.Content(
                    cycles = listOf(previewCycleOption()),
                    selectedIndex = 0,
                    selectedCycle = cycle,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview
@Composable
private fun BudgetHistoryContentOverLimitPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            val cycle = previewCycle(withComparison = true).copy(
                totalSpent = 6_450_000.0,
                totalLimit = 6_000_000.0,
                totalRemaining = -450_000.0,
                overlimitCount = 2,
                comparison = previewCycle(withComparison = true).comparison?.copy(
                    source = BudgetComparisonSource.PREVIOUS_CYCLE,
                    overallDeltaPercent = 12,
                ),
            )
            BudgetHistoryContentSection(
                state = BudgetHistoryState.Content(
                    cycles = listOf(
                        previewCycleOption(
                            totalSpent = 6_450_000.0,
                            totalLimit = 6_000_000.0,
                            totalRemaining = -450_000.0,
                        ),
                    ),
                    selectedIndex = 0,
                    selectedCycle = cycle,
                ),
                onIntent = {},
            )
        }
    }
}

private fun previewCycleOption(
    periodLabel: String = "26 Nov – 25 Des 2026",
    rawStartDate: String = "2026-11-26",
    rawEndDate: String = "2026-12-25",
    totalSpent: Double = 5_620_000.0,
    totalLimit: Double = 6_000_000.0,
    totalRemaining: Double = 380_000.0,
): BudgetHistoryState.Content.CycleOption {
    return BudgetHistoryState.Content.CycleOption(
        periodLabel = periodLabel,
        rawStartDate = rawStartDate,
        rawEndDate = rawEndDate,
        year = 2026,
        totalSpent = totalSpent,
        totalLimit = totalLimit,
        totalRemaining = totalRemaining,
    )
}

private fun previewCycle(withComparison: Boolean): BudgetHistoryState.Content.Cycle {
    return BudgetHistoryState.Content.Cycle(
        periodLabel = "26 Nov – 25 Des 2026",
        shortMonthLabel = "Nov–Des",
        rawStartDate = "2026-11-26",
        rawEndDate = "2026-12-25",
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
            BudgetHistoryState.Content.Category(
                budgetId = 3,
                categoryId = 4,
                name = "Tagihan",
                iconResourceName = "ic_bills",
                budgetAmount = 1_200_000.0,
                spentAmount = 1_180_000.0,
                progress = 98,
            ),
            BudgetHistoryState.Content.Category(
                budgetId = 4,
                categoryId = 2,
                name = "Transportasi",
                iconResourceName = "ic_transport",
                budgetAmount = 1_000_000.0,
                spentAmount = 890_000.0,
                progress = 89,
            ),
            BudgetHistoryState.Content.Category(
                budgetId = 5,
                categoryId = 5,
                name = "Hiburan",
                iconResourceName = "ic_entertainment",
                budgetAmount = 800_000.0,
                spentAmount = 580_000.0,
                progress = 73,
            ),
        ),
        comparison = if (withComparison) {
            BudgetHistoryState.Content.Comparison(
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
                    BudgetHistoryState.Content.ComparisonItem(
                        categoryId = 3,
                        name = "Belanja",
                        primarySpent = 650_000.0,
                        baselineSpent = 900_000.0,
                        deltaPercent = -28,
                    ),
                ),
            )
        } else {
            null
        },
    )
}
