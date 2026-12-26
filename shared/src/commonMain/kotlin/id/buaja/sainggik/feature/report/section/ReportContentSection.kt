package id.buaja.sainggik.feature.report.section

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
import id.buaja.sainggik.feature.report.component.ReportCategoryBreakdownSection
import id.buaja.sainggik.feature.report.component.ReportRecommendationsSection
import id.buaja.sainggik.feature.report.component.ReportSummaryHeroCard
import id.buaja.sainggik.feature.report.component.ReportWeeklyTrendSection
import id.buaja.sainggik.feature.report.contract.ReportState

@Composable
internal fun ReportContentSection(
    detail: ReportState.Content.CycleDetail,
    modifier: Modifier = Modifier,
) {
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
            space = SainggikTheme.spacing.section,
        ),
    ) {
        ReportSummaryHeroCard(
            detail = detail,
        )

        ReportRecommendationsSection(
            insights = detail.insights,
        )

        ReportCategoryBreakdownSection(
            categories = detail.categories,
            totalSpent = detail.totalSpent,
        )

        ReportWeeklyTrendSection(
            weeklyTrends = detail.weeklyTrends,
            averageDailySpending = detail.averageDailySpending,
            peakSpendingDay = detail.peakSpendingDay,
        )
    }
}

@Preview(heightDp = 1280)
@Composable
private fun ReportContentSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            ReportContentSection(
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
    }
}
