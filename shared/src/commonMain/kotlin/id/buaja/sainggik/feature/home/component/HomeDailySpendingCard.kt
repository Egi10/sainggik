package id.buaja.sainggik.feature.home.component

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingDown
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.BarChart
import id.buaja.sainggik.core.ui.BarChartItem
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCompactAmount
import id.buaja.sainggik.core.utils.formatCompactRupiah
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.home.contract.HomeState
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.array_day_initials
import sainggik.shared.generated.resources.label_home_daily_avg
import sainggik.shared.generated.resources.label_home_day_today
import sainggik.shared.generated.resources.label_home_day_yesterday
import sainggik.shared.generated.resources.label_home_detail
import sainggik.shared.generated.resources.label_home_last_7_days
import sainggik.shared.generated.resources.label_home_today_higher
import sainggik.shared.generated.resources.label_home_today_lower
import sainggik.shared.generated.resources.label_home_today_multiplier
import sainggik.shared.generated.resources.label_home_today_same
import sainggik.shared.generated.resources.label_home_yesterday_to_today
import sainggik.shared.generated.resources.title_home_daily_spending
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun HomeDailySpendingSection(
    summary: HomeState.DailySpendingSummary,
    onDetailClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dayInitials = stringArrayResource(Res.array.array_day_initials)
    val yesterdayLabel = stringResource(Res.string.label_home_day_yesterday)
    val todayLabel = stringResource(Res.string.label_home_day_today)

    val chartItems = summary.days.map { entry ->
        val label = when {
            entry.isToday -> todayLabel
            entry.isYesterday -> yesterdayLabel
            else -> dayInitials.getOrElse(entry.dayOfWeekIndex) { "" }
        }
        val barColor = when {
            entry.amount <= 0.0 -> SainggikTheme.colors.surfaceContainer
            entry.isToday && summary.isTodayHigher -> SainggikTheme.colors.tertiary
            entry.isToday -> SainggikTheme.colors.secondary
            entry.isYesterday -> SainggikTheme.colors.primary
            else -> SainggikTheme.colors.outlineVariant
        }
        val valueColor = when {
            entry.isToday && summary.isTodayHigher -> SainggikTheme.colors.tertiary
            entry.isToday -> SainggikTheme.colors.secondary
            entry.isYesterday -> SainggikTheme.colors.primary
            else -> SainggikTheme.colors.onSurfaceVariant
        }

        BarChartItem(
            label = label,
            value = entry.amount,
            valueLabel = formatCompactAmount(entry.amount).replace(" ", ""),
            barColor = barColor,
            valueColor = valueColor,
        )
    }

    val badgeText = when {
        summary.todayMultiplier != null -> {
            stringResource(
                Res.string.label_home_today_multiplier,
                summary.todayMultiplier ?: 2,
            )
        }

        summary.todayIncreasePercent != null -> {
            stringResource(
                Res.string.label_home_today_higher,
                summary.todayIncreasePercent ?: 0,
            )
        }

        summary.todaySpending < summary.yesterdaySpending -> {
            stringResource(Res.string.label_home_today_lower)
        }

        else -> stringResource(Res.string.label_home_today_same)
    }
    val badgeIsHigher = summary.isTodayHigher
    val badgeContainerColor = if (badgeIsHigher) {
        SainggikTheme.colors.tertiaryContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = if (badgeIsHigher) {
        SainggikTheme.colors.onTertiaryContainer
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }
    val badgeIcon = if (badgeIsHigher) {
        SainggikIcon.TrendingUp
    } else {
        SainggikIcon.TrendingDown
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
    ) {
        HomeSectionHeader(
            title = stringResource(Res.string.title_home_daily_spending),
            actionText = stringResource(Res.string.label_home_detail),
            onActionClick = onDetailClick,
        )

        SainggikCard(
            modifier = Modifier.fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                verticalAlignment = Alignment.Top,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = stringResource(Res.string.label_home_last_7_days),
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )

                    Text(
                        text = formatCurrency(
                            amount = summary.totalLast7Days.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                        style = SainggikTheme.typography.headlineMedium,
                        color = SainggikTheme.colors.onSurface,
                    )

                    Text(
                        text = stringResource(
                            Res.string.label_home_daily_avg,
                            formatCompactRupiah(summary.averageDaily).replace(" ", ""),
                        ),
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )
                }

                StatusBadge(
                    text = badgeText,
                    leadingIcon = badgeIcon,
                    containerColor = badgeContainerColor,
                    contentColor = badgeContentColor,
                )
            }

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            BarChart(
                items = chartItems,
                chartHeight = 160.dp,
                maxBarHeight = 104.dp,
                barWidth = 28.dp,
                barShape = RoundedCornerShape(
                    topStart = 14.dp,
                    topEnd = 14.dp,
                    bottomStart = 4.dp,
                    bottomEnd = 4.dp,
                ),
                valueLabelStyle = SainggikTheme.typography.monoSmall,
            )

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            val delta = summary.todayDelta
            val deltaPrefix = when {
                delta > 0.0 -> "+"
                delta < 0.0 -> "-"
                else -> ""
            }
            val deltaColor = when {
                delta > 0.0 -> SainggikTheme.colors.tertiary
                delta < 0.0 -> SainggikTheme.colors.secondary
                else -> SainggikTheme.colors.onSurfaceVariant
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = SainggikTheme.shapes.full)
                    .background(color = SainggikTheme.colors.surfaceContainerLow)
                    .padding(
                        horizontal = SainggikTheme.spacing.gutterMd,
                        vertical = SainggikTheme.spacing.gutterSm,
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = stringResource(
                        Res.string.label_home_yesterday_to_today,
                        formatCurrency(
                            amount = summary.yesterdaySpending.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                        formatCurrency(
                            amount = summary.todaySpending.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = "$deltaPrefix${formatCompactRupiah(abs(delta))}",
                    style = SainggikTheme.typography.labelMedium,
                    color = deltaColor,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
internal fun HomeSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = title,
            style = SainggikTheme.typography.titleLarge,
            color = SainggikTheme.colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        if (!actionText.isNullOrBlank() && onActionClick != null) {
            Text(
                modifier = Modifier
                    .clip(shape = SainggikTheme.shapes.small)
                    .rippleClickable(
                        onClick = onActionClick,
                        role = Role.Button,
                    )
                    .padding(
                        horizontal = SainggikTheme.spacing.gutterXs,
                        vertical = 2.dp,
                    ),
                text = actionText,
                style = SainggikTheme.typography.labelLarge,
                color = SainggikTheme.colors.primary,
            )
        }
    }
}

@Preview
@Composable
private fun HomeDailySpendingSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            HomeDailySpendingSection(
                summary = previewHomeActiveState().dailySpending,
                onDetailClick = {},
            )
        }
    }
}
