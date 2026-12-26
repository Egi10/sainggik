package id.buaja.sainggik.feature.report

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.feature.report.component.ReportTopBar
import id.buaja.sainggik.feature.report.contract.OnReportIntent
import id.buaja.sainggik.feature.report.contract.ReportIntent
import id.buaja.sainggik.feature.report.contract.ReportState
import id.buaja.sainggik.feature.report.section.ReportContentSection
import id.buaja.sainggik.feature.report.section.ReportEmptySection
import id.buaja.sainggik.feature.report.section.ReportLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_error_load_data

@Composable
internal fun ReportScreen(
    state: ReportState,
    onIntent: OnReportIntent,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets(),
        topBar = {
            ReportTopBar(
                state = state,
                onIntent = onIntent,
            )
        },
    ) { paddingValues ->
        ReportContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun ReportContent(
    state: ReportState,
    onIntent: OnReportIntent,
    modifier: Modifier = Modifier,
) {
    when (state) {
        ReportState.Loading -> {
            ReportLoadingSection(
                modifier = modifier,
            )
        }

        ReportState.Empty -> {
            ReportEmptySection(
                modifier = modifier,
                onSetupBudgetClick = {
                    onIntent.invoke(ReportIntent.OnSetupBudgetClick)
                },
            )
        }

        is ReportState.Content -> {
            ReportContentSection(
                modifier = modifier,
                detail = state.detail,
            )
        }

        is ReportState.Error -> {
            ErrorState(
                modifier = modifier,
                description = state.message.ifBlank {
                    stringResource(Res.string.desc_error_load_data)
                },
                onRetryClick = {
                    onIntent.invoke(ReportIntent.OnRetryClick)
                },
            )
        }
    }
}

@Preview
@Composable
private fun ReportScreenLoadingPreview() {
    SainggikTheme {
        ReportScreen(
            state = ReportState.Loading,
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun ReportScreenEmptyPreview() {
    SainggikTheme {
        ReportScreen(
            state = ReportState.Empty,
            onIntent = {},
        )
    }
}

@Preview(heightDp = 1280)
@Composable
private fun ReportScreenContentPreview() {
    SainggikTheme {
        ReportScreen(
            state = previewReportContent(),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun ReportScreenErrorPreview() {
    SainggikTheme {
        ReportScreen(
            state = ReportState.Error(""),
            onIntent = {},
        )
    }
}

private fun previewReportContent(): ReportState.Content {
    val activeOption = ReportState.Content.CycleOption(
        periodLabel = "25 Nov – 26 Des 2026",
        shortMonthLabel = "Nov–Des",
        rawStartDate = "2026-11-25",
        rawEndDate = "2026-12-26",
        year = 2026,
        totalSpent = 5_850_000.0,
        totalLimit = 6_000_000.0,
        totalRemaining = 150_000.0,
        isActive = true,
    )
    return ReportState.Content(
        cycles = listOf(activeOption),
        selectedIndex = 0,
        detail = ReportState.Content.CycleDetail(
            periodLabel = "25 Nov – 26 Des 2026",
            rawStartDate = "2026-11-25",
            rawEndDate = "2026-12-26",
            year = 2026,
            isActive = true,
            totalSpent = 5_850_000.0,
            totalLimit = 6_000_000.0,
            totalRemaining = 150_000.0,
            usedPercentage = 97,
            totalIncome = 9_500_000.0,
            previousCycleSpentDelta = -510_000.0,
            insights = listOf(
                ReportState.Content.Insight.OverBudget(
                    categoryName = "Makanan & Minuman",
                    deltaPercent = 14,
                    sharePercent = 38,
                    spentAmount = 2_220_000.0,
                    suggestedLimit = 2_300_000.0,
                ),
                ReportState.Content.Insight.SafeCategories(
                    safeCount = 4,
                    totalCount = 5,
                    categoryNames = listOf("Tagihan", "Transportasi", "Belanja", "Hiburan"),
                    cashflowSurplus = 3_650_000.0,
                ),
            ),
            categories = listOf(
                ReportState.Content.CategoryItem(
                    budgetId = 1,
                    categoryId = 1,
                    name = "Makanan & Minuman",
                    iconResourceName = "ic_food",
                    budgetAmount = 2_000_000.0,
                    spentAmount = 2_220_000.0,
                    sharePercent = 38,
                    deltaPercent = 14,
                    isOverLimit = true,
                ),
                ReportState.Content.CategoryItem(
                    budgetId = 2,
                    categoryId = 4,
                    name = "Tagihan & Utilitas",
                    iconResourceName = "ic_bills",
                    budgetAmount = 1_500_000.0,
                    spentAmount = 1_400_000.0,
                    sharePercent = 24,
                    deltaPercent = 0,
                    isOverLimit = false,
                ),
                ReportState.Content.CategoryItem(
                    budgetId = 3,
                    categoryId = 2,
                    name = "Transportasi",
                    iconResourceName = "ic_transport",
                    budgetAmount = 1_000_000.0,
                    spentAmount = 935_000.0,
                    sharePercent = 16,
                    deltaPercent = -12,
                    isOverLimit = false,
                ),
                ReportState.Content.CategoryItem(
                    budgetId = 4,
                    categoryId = 3,
                    name = "Belanja",
                    iconResourceName = "ic_shopping",
                    budgetAmount = 1_000_000.0,
                    spentAmount = 820_000.0,
                    sharePercent = 14,
                    deltaPercent = -21,
                    isOverLimit = false,
                ),
                ReportState.Content.CategoryItem(
                    budgetId = 5,
                    categoryId = 5,
                    name = "Hiburan",
                    iconResourceName = "ic_entertainment",
                    budgetAmount = 500_000.0,
                    spentAmount = 475_000.0,
                    sharePercent = 8,
                    deltaPercent = -5,
                    isOverLimit = false,
                ),
            ),
            weeklyTrends = listOf(
                ReportState.Content.WeeklyTrend(1, 2_100_000.0, isPeak = true, isLowest = false),
                ReportState.Content.WeeklyTrend(2, 1_400_000.0, isPeak = false, isLowest = false),
                ReportState.Content.WeeklyTrend(3, 1_300_000.0, isPeak = false, isLowest = false),
                ReportState.Content.WeeklyTrend(4, 1_000_000.0, isPeak = false, isLowest = true),
            ),
            averageDailySpending = 195_000.0,
            peakSpendingDay = ReportState.Content.PeakDay(
                dayOfWeekIndex = 5,
                weekNumber = 1,
                totalExpense = 620_000.0,
            ),
        ),
    )
}
