package id.buaja.sainggik.feature.report.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.report.contract.ReportState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_report_insight_all_safe_only
import sainggik.shared.generated.resources.desc_report_insight_all_safe_with_surplus
import sainggik.shared.generated.resources.desc_report_insight_near_limit
import sainggik.shared.generated.resources.desc_report_insight_over_budget
import sainggik.shared.generated.resources.desc_report_insight_safe_only
import sainggik.shared.generated.resources.desc_report_insight_safe_with_surplus
import sainggik.shared.generated.resources.label_report_badge_monitor
import sainggik.shared.generated.resources.label_report_badge_reset
import sainggik.shared.generated.resources.label_report_badge_within_limit
import sainggik.shared.generated.resources.label_report_insight_count
import sainggik.shared.generated.resources.title_report_insight_all_safe
import sainggik.shared.generated.resources.title_report_insight_near_limit
import sainggik.shared.generated.resources.title_report_insight_over_increase
import sainggik.shared.generated.resources.title_report_insight_over_limit
import sainggik.shared.generated.resources.title_report_insight_some_safe
import sainggik.shared.generated.resources.title_report_next_month_insights
import kotlin.math.roundToLong

@Composable
internal fun ReportRecommendationsSection(
    insights: List<ReportState.Content.Insight>,
    modifier: Modifier = Modifier,
) {
    if (insights.isEmpty()) return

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
                text = stringResource(Res.string.title_report_next_month_insights),
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = stringResource(
                    Res.string.label_report_insight_count,
                    insights.size,
                ),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            insights.forEach { insight ->
                ReportRecommendationCard(
                    insight = insight,
                )
            }
        }
    }
}

@Composable
private fun ReportRecommendationCard(
    insight: ReportState.Content.Insight,
    modifier: Modifier = Modifier,
) {
    val isPositive = insight is ReportState.Content.Insight.SafeCategories
    val icon = if (isPositive) SainggikIcon.CheckCircle else SainggikIcon.Warning
    val containerColor = if (isPositive) {
        SainggikTheme.colors.secondaryContainer
    } else {
        SainggikTheme.colors.tertiaryContainer
    }
    val contentColor = if (isPositive) {
        SainggikTheme.colors.onSecondaryContainer
    } else {
        SainggikTheme.colors.onTertiaryContainer
    }

    val title = when (insight) {
        is ReportState.Content.Insight.OverBudget -> {
            if (insight.deltaPercent != null && insight.deltaPercent > 0) {
                stringResource(
                    Res.string.title_report_insight_over_increase,
                    insight.categoryName,
                    insight.deltaPercent,
                )
            } else {
                stringResource(
                    Res.string.title_report_insight_over_limit,
                    insight.categoryName,
                )
            }
        }

        is ReportState.Content.Insight.NearLimit -> {
            stringResource(
                Res.string.title_report_insight_near_limit,
                insight.categoryName,
            )
        }

        is ReportState.Content.Insight.SafeCategories -> {
            if (insight.safeCount == insight.totalCount) {
                stringResource(
                    Res.string.title_report_insight_all_safe,
                    insight.totalCount,
                )
            } else {
                stringResource(
                    Res.string.title_report_insight_some_safe,
                    insight.safeCount,
                    insight.totalCount,
                )
            }
        }
    }

    val badgeText = when (insight) {
        is ReportState.Content.Insight.OverBudget -> {
            stringResource(Res.string.label_report_badge_reset)
        }

        is ReportState.Content.Insight.NearLimit -> {
            stringResource(Res.string.label_report_badge_monitor)
        }

        is ReportState.Content.Insight.SafeCategories -> {
            stringResource(Res.string.label_report_badge_within_limit)
        }
    }

    val description = when (insight) {
        is ReportState.Content.Insight.OverBudget -> {
            stringResource(
                Res.string.desc_report_insight_over_budget,
                insight.sharePercent,
                formatCurrency(
                    amount = insight.spentAmount.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                formatCurrency(
                    amount = insight.suggestedLimit.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
            )
        }

        is ReportState.Content.Insight.NearLimit -> {
            stringResource(
                Res.string.desc_report_insight_near_limit,
                insight.progressPercent,
                formatCurrency(
                    amount = insight.spentAmount.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                formatCurrency(
                    amount = insight.limitAmount.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
            )
        }

        is ReportState.Content.Insight.SafeCategories -> {
            val formattedSurplus = formatCurrency(
                amount = insight.cashflowSurplus.roundToLong(),
                locale = AppLocale.INDONESIA,
            )
            val allSafe = insight.safeCount == insight.totalCount
            when {
                allSafe && insight.cashflowSurplus > 0.0 -> {
                    stringResource(
                        Res.string.desc_report_insight_all_safe_with_surplus,
                        formattedSurplus,
                    )
                }

                allSafe -> {
                    stringResource(Res.string.desc_report_insight_all_safe_only)
                }

                insight.cashflowSurplus > 0.0 -> {
                    stringResource(
                        Res.string.desc_report_insight_safe_with_surplus,
                        formatCategoryList(insight.categoryNames),
                        formattedSurplus,
                    )
                }

                else -> {
                    stringResource(
                        Res.string.desc_report_insight_safe_only,
                        formatCategoryList(insight.categoryNames),
                    )
                }
            }
        }
    }

    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
            verticalAlignment = Alignment.Top,
        ) {
            IconBadge(
                icon = icon,
                containerSize = 44.dp,
                iconSize = 22.dp,
                shape = SainggikTheme.shapes.medium,
                containerColor = containerColor,
                iconTint = contentColor,
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = 6.dp,
                ),
            ) {
                if (isPositive) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            space = SainggikTheme.spacing.gutterSm,
                        ),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            modifier = Modifier.weight(1f, fill = false),
                            text = title,
                            style = SainggikTheme.typography.titleMedium,
                            color = SainggikTheme.colors.onSurface,
                        )

                        StatusBadge(
                            text = badgeText,
                            containerColor = containerColor,
                            contentColor = contentColor,
                            contentPadding = PaddingValues(
                                horizontal = 10.dp,
                                vertical = 2.dp,
                            ),
                        )
                    }
                } else {
                    Text(
                        text = title,
                        style = SainggikTheme.typography.titleMedium,
                        color = SainggikTheme.colors.onSurface,
                    )

                    StatusBadge(
                        text = badgeText,
                        containerColor = containerColor,
                        contentColor = contentColor,
                        contentPadding = PaddingValues(
                            horizontal = 10.dp,
                            vertical = 2.dp,
                        ),
                    )
                }

                Text(
                    text = description,
                    style = SainggikTheme.typography.bodyMedium,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }
    }
}

private fun formatCategoryList(names: List<String>): String {
    return when (names.size) {
        0 -> ""
        1 -> names.first()
        2 -> "${names[0]} dan ${names[1]}"
        else -> "${names.dropLast(1).joinToString(", ")}, dan ${names.last()}"
    }
}

@Preview
@Composable
private fun ReportRecommendationsSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ReportRecommendationsSection(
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
            )
        }
    }
}
