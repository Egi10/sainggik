package id.buaja.sainggik.feature.report.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.BarChart
import id.buaja.sainggik.core.ui.BarChartItem
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCompactAmount
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.report.contract.ReportState
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.array_day_full_names
import sainggik.shared.generated.resources.label_report_daily_average
import sainggik.shared.generated.resources.label_report_daily_average_value
import sainggik.shared.generated.resources.label_report_in_this_cycle
import sainggik.shared.generated.resources.label_report_no_data_dash
import sainggik.shared.generated.resources.label_report_peak_day
import sainggik.shared.generated.resources.label_report_peak_day_value
import sainggik.shared.generated.resources.label_report_week_short
import sainggik.shared.generated.resources.title_report_weekly_trend
import kotlin.math.roundToLong

@Composable
internal fun ReportWeeklyTrendSection(
    weeklyTrends: List<ReportState.Content.WeeklyTrend>,
    averageDailySpending: Double,
    peakSpendingDay: ReportState.Content.PeakDay?,
    modifier: Modifier = Modifier,
) {
    if (weeklyTrends.isEmpty()) return

    val dayNames = stringArrayResource(Res.array.array_day_full_names)
    val chartItems = weeklyTrends.map { trend ->
        val barColor = when {
            trend.totalExpense <= 0.0 -> SainggikTheme.colors.surfaceContainer
            trend.isPeak -> SainggikTheme.colors.primary
            trend.isLowest -> SainggikTheme.colors.secondaryContainer
            else -> SainggikTheme.colors.primaryContainer
        }
        val valueColor = if (trend.isPeak) {
            SainggikTheme.colors.primary
        } else {
            SainggikTheme.colors.onSurfaceVariant
        }

        BarChartItem(
            label = stringResource(
                Res.string.label_report_week_short,
                trend.weekNumber,
            ),
            value = trend.totalExpense,
            valueLabel = formatCompactAmount(
                amount = trend.totalExpense,
                showZeroDecimalForMillion = true,
            ),
            barColor = barColor,
            valueColor = valueColor,
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.title_report_weekly_trend),
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = stringResource(Res.string.label_report_in_this_cycle),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }

        SainggikCard(
            modifier = Modifier.fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(
                all = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            BarChart(
                items = chartItems,
            )

            Spacer(
                modifier = Modifier.height(SainggikTheme.spacing.gutterLg),
            )

            HorizontalDivider(
                color = SainggikTheme.colors.outlineVariant,
            )

            Spacer(
                modifier = Modifier.height(SainggikTheme.spacing.gutterMd),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd,
                ),
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = stringResource(Res.string.label_report_daily_average),
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )

                    Text(
                        text = stringResource(
                            Res.string.label_report_daily_average_value,
                            formatCurrency(
                                amount = averageDailySpending.roundToLong(),
                                locale = AppLocale.INDONESIA,
                            ),
                        ),
                        style = SainggikTheme.typography.titleSmall,
                        color = SainggikTheme.colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = stringResource(Res.string.label_report_peak_day),
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )

                    val peakLabel = peakSpendingDay?.let { peak ->
                        val dayName = dayNames.getOrElse(peak.dayOfWeekIndex) { "" }
                        stringResource(
                            Res.string.label_report_peak_day_value,
                            dayName,
                            peak.weekNumber,
                        )
                    } ?: stringResource(Res.string.label_report_no_data_dash)

                    Text(
                        text = peakLabel,
                        style = SainggikTheme.typography.titleSmall,
                        color = SainggikTheme.colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ReportWeeklyTrendSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ReportWeeklyTrendSection(
                weeklyTrends = listOf(
                    ReportState.Content.WeeklyTrend(
                        weekNumber = 1,
                        totalExpense = 2_100_000.0,
                        isPeak = true,
                        isLowest = false,
                    ),
                    ReportState.Content.WeeklyTrend(
                        weekNumber = 2,
                        totalExpense = 1_400_000.0,
                        isPeak = false,
                        isLowest = false,
                    ),
                    ReportState.Content.WeeklyTrend(
                        weekNumber = 3,
                        totalExpense = 1_300_000.0,
                        isPeak = false,
                        isLowest = false,
                    ),
                    ReportState.Content.WeeklyTrend(
                        weekNumber = 4,
                        totalExpense = 1_000_000.0,
                        isPeak = false,
                        isLowest = true,
                    ),
                ),
                averageDailySpending = 195_000.0,
                peakSpendingDay = ReportState.Content.PeakDay(
                    dayOfWeekIndex = 5,
                    weekNumber = 1,
                    totalExpense = 620_000.0,
                ),
            )
        }
    }
}
