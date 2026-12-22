package id.buaja.sainggik.feature.budget.history.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CompareArrows
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingDown
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_budget_history_comparison_unavailable
import sainggik.shared.generated.resources.label_budget_history_comparison_active_subtitle
import sainggik.shared.generated.resources.label_budget_history_comparison_next_subtitle
import sainggik.shared.generated.resources.label_budget_history_comparison_previous_subtitle
import sainggik.shared.generated.resources.label_budget_history_comparison_row
import sainggik.shared.generated.resources.label_budget_history_delta_controlled
import sainggik.shared.generated.resources.label_budget_history_delta_increased
import sainggik.shared.generated.resources.label_budget_history_delta_same
import sainggik.shared.generated.resources.label_budget_history_first_cycle_badge
import sainggik.shared.generated.resources.title_budget_history_comparison_unavailable
import sainggik.shared.generated.resources.title_budget_history_comparison_vs
import kotlin.math.roundToLong

@Composable
internal fun BudgetHistoryComparisonCard(
    comparison: BudgetHistoryState.Content.Comparison,
    modifier: Modifier = Modifier,
) {
    val subtitleText = when (comparison.source) {
        BudgetComparisonSource.ACTIVE_CYCLE -> {
            stringResource(Res.string.label_budget_history_comparison_active_subtitle)
        }

        BudgetComparisonSource.PREVIOUS_CYCLE -> {
            stringResource(Res.string.label_budget_history_comparison_previous_subtitle)
        }

        BudgetComparisonSource.NEXT_CYCLE -> {
            stringResource(Res.string.label_budget_history_comparison_next_subtitle)
        }
    }
    val overallBadgeIcon = if (comparison.isIncreased) {
        SainggikIcon.TrendingUp
    } else {
        SainggikIcon.TrendingDown
    }
    val overallBadgeContainer = if (comparison.isIncreased) {
        SainggikTheme.colors.tertiaryContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val overallBadgeContent = if (comparison.isIncreased) {
        SainggikTheme.colors.onTertiaryContainer
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }

    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.pageMargin,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterXs,
                ),
            ) {
                Text(
                    text = stringResource(
                        Res.string.title_budget_history_comparison_vs,
                        comparison.referenceShortLabel,
                    ),
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = subtitleText,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }

            StatusBadge(
                text = formatDeltaBadgeText(deltaPercent = comparison.overallDeltaPercent),
                leadingIcon = overallBadgeIcon,
                containerColor = overallBadgeContainer,
                contentColor = overallBadgeContent,
            )
        }

        if (comparison.items.isNotEmpty()) {
            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd),
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(
                        shape = SainggikTheme.shapes.large,
                    )
                    .background(
                        color = SainggikTheme.colors.surfaceContainerLow,
                        shape = SainggikTheme.shapes.large,
                    )
                    .border(
                        width = 1.dp,
                        color = SainggikTheme.colors.outlineVariant,
                        shape = SainggikTheme.shapes.large,
                    ),
            ) {
                comparison.items.forEachIndexed { index, item ->
                    BudgetHistoryComparisonItemRow(
                        primaryShortLabel = comparison.primaryShortLabel,
                        item = item,
                    )

                    if (index < comparison.items.lastIndex) {
                        HorizontalDivider(
                            color = SainggikTheme.colors.outlineVariant,
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun BudgetHistoryComparisonUnavailableCard(
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.pageMargin,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
            verticalAlignment = Alignment.Top,
        ) {
            IconBadge(
                icon = SainggikIcon.CompareArrows,
                containerSize = 40.dp,
                iconSize = 20.dp,
                shape = SainggikTheme.shapes.full,
            )

            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
            ) {
                Text(
                    text = stringResource(Res.string.title_budget_history_comparison_unavailable),
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onSurface,
                )

                StatusBadge(
                    text = stringResource(Res.string.label_budget_history_first_cycle_badge),
                    containerColor = SainggikTheme.colors.surfaceContainer,
                    contentColor = SainggikTheme.colors.onSurfaceVariant,
                )

                Text(
                    text = stringResource(Res.string.desc_budget_history_comparison_unavailable),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun BudgetHistoryComparisonItemRow(
    primaryShortLabel: String,
    item: BudgetHistoryState.Content.ComparisonItem,
    modifier: Modifier = Modifier,
) {
    val badgeContainerColor = if (item.isIncreased) {
        SainggikTheme.colors.tertiaryContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = if (item.isIncreased) {
        SainggikTheme.colors.onTertiaryContainer
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = 14.dp,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = item.name,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = stringResource(
                    Res.string.label_budget_history_comparison_row,
                    primaryShortLabel,
                    formatCurrency(
                        amount = item.primarySpent.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                    formatCurrency(
                        amount = item.baselineSpent.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                ),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }

        StatusBadge(
            text = formatDeltaBadgeText(deltaPercent = item.deltaPercent),
            containerColor = badgeContainerColor,
            contentColor = badgeContentColor,
        )
    }
}

@Composable
private fun formatDeltaBadgeText(deltaPercent: Int): String {
    return when {
        deltaPercent > 0 -> {
            stringResource(
                Res.string.label_budget_history_delta_increased,
                deltaPercent,
            )
        }

        deltaPercent < 0 -> {
            stringResource(
                Res.string.label_budget_history_delta_controlled,
                deltaPercent,
            )
        }

        else -> {
            stringResource(Res.string.label_budget_history_delta_same)
        }
    }
}

@Preview
@Composable
private fun BudgetHistoryComparisonCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterLg),
        ) {
            BudgetHistoryComparisonCard(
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
            )

            BudgetHistoryComparisonUnavailableCard()
        }
    }
}
