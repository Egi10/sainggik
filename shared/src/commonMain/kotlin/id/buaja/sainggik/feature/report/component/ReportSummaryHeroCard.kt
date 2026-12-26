package id.buaja.sainggik.feature.report.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikElevatedCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Savings
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingDown
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCompactRupiah
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.report.contract.ReportState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_report_comparison_first
import sainggik.shared.generated.resources.label_report_comparison_higher
import sainggik.shared.generated.resources.label_report_comparison_same
import sainggik.shared.generated.resources.label_report_comparison_saved
import sainggik.shared.generated.resources.label_report_cycle_income
import sainggik.shared.generated.resources.label_report_cycle_realization
import sainggik.shared.generated.resources.label_report_deficit
import sainggik.shared.generated.resources.label_report_over_badge
import sainggik.shared.generated.resources.label_report_saved_badge
import sainggik.shared.generated.resources.label_report_surplus
import sainggik.shared.generated.resources.label_report_total_limit_budget
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun ReportSummaryHeroCard(
    detail: ReportState.Content.CycleDetail,
    modifier: Modifier = Modifier,
) {
    val badgeIcon = if (detail.isOverLimit) SainggikIcon.Warning else SainggikIcon.Savings
    val badgeText = if (detail.isOverLimit) {
        stringResource(
            Res.string.label_report_over_badge,
            formatCompactRupiah(detail.totalRemaining),
        )
    } else {
        stringResource(
            Res.string.label_report_saved_badge,
            formatCompactRupiah(detail.totalRemaining),
        )
    }
    val badgeContainerColor = if (detail.isOverLimit) {
        SainggikTheme.colors.errorContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = if (detail.isOverLimit) {
        SainggikTheme.colors.onErrorContainer
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }

    SainggikElevatedCard(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.label_report_cycle_realization),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onPrimaryContainer,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            StatusBadge(
                text = badgeText,
                leadingIcon = badgeIcon,
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterXs),
        )

        Text(
            text = formatCurrency(
                amount = detail.totalSpent.roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
            style = SainggikTheme.typography.displayLargeMobile,
            color = SainggikTheme.colors.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterLg),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            HeroStatCard(
                modifier = Modifier.weight(1f),
                label = stringResource(Res.string.label_report_total_limit_budget),
                trailingTag = "${detail.usedPercentage}%",
                trailingTagColor = if (detail.usedPercentage > 100) {
                    SainggikTheme.colors.errorContainer
                } else {
                    SainggikTheme.colors.secondaryContainer
                },
                value = formatCurrency(
                    amount = detail.totalLimit.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
            )

            HeroStatCard(
                modifier = Modifier.weight(1f),
                label = stringResource(Res.string.label_report_cycle_income),
                trailingTag = if (detail.isSurplus) {
                    stringResource(Res.string.label_report_surplus)
                } else {
                    stringResource(Res.string.label_report_deficit)
                },
                trailingTagColor = if (detail.isSurplus) {
                    SainggikTheme.colors.secondaryContainer
                } else {
                    SainggikTheme.colors.errorContainer
                },
                value = formatCurrency(
                    amount = detail.totalIncome.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
            )
        }

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterLg),
        )

        HorizontalDivider(
            color = SainggikTheme.colors.onPrimary.copy(alpha = 0.14f),
        )

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterMd),
        )

        ComparisonFooter(
            previousCycleSpentDelta = detail.previousCycleSpentDelta,
        )
    }
}

@Composable
private fun HeroStatCard(
    label: String,
    trailingTag: String,
    trailingTagColor: Color,
    value: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = SainggikTheme.colors.onPrimary.copy(alpha = 0.1f),
                shape = SainggikTheme.shapes.large,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterMd,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs,
            ),
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = label,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onPrimaryContainer,
                maxLines = 2,
            )

            Text(
                text = trailingTag,
                style = SainggikTheme.typography.labelMedium,
                color = trailingTagColor,
                maxLines = 1,
            )
        }

        Text(
            text = value,
            style = SainggikTheme.typography.titleMedium,
            color = SainggikTheme.colors.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun ComparisonFooter(
    previousCycleSpentDelta: Double?,
    modifier: Modifier = Modifier,
) {
    val icon = when {
        previousCycleSpentDelta == null -> SainggikIcon.TrendingUp
        previousCycleSpentDelta < 0.0 -> SainggikIcon.TrendingUp
        previousCycleSpentDelta > 0.0 -> SainggikIcon.TrendingDown
        else -> SainggikIcon.TrendingUp
    }
    val iconTint = when {
        previousCycleSpentDelta == null -> SainggikTheme.colors.onPrimaryContainer
        previousCycleSpentDelta <= 0.0 -> SainggikTheme.colors.secondaryContainer
        else -> SainggikTheme.colors.errorContainer
    }
    val text = when {
        previousCycleSpentDelta == null -> {
            stringResource(Res.string.label_report_comparison_first)
        }

        previousCycleSpentDelta < 0.0 -> {
            stringResource(
                Res.string.label_report_comparison_saved,
                formatCurrency(
                    amount = abs(previousCycleSpentDelta).roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
            )
        }

        previousCycleSpentDelta > 0.0 -> {
            stringResource(
                Res.string.label_report_comparison_higher,
                formatCurrency(
                    amount = abs(previousCycleSpentDelta).roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
            )
        }

        else -> {
            stringResource(Res.string.label_report_comparison_same)
        }
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            modifier = Modifier.size(18.dp),
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
        )

        Text(
            modifier = Modifier.weight(1f),
            text = text,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onPrimaryContainer,
        )
    }
}

@Preview
@Composable
private fun ReportSummaryHeroCardPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ReportSummaryHeroCard(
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
                    insights = emptyList(),
                    categories = emptyList(),
                    weeklyTrends = emptyList(),
                    averageDailySpending = 195_000.0,
                    peakSpendingDay = null,
                ),
            )
        }
    }
}
