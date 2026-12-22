package id.buaja.sainggik.feature.budget.history.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.StatBox
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCompactRupiah
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_history_category_count
import sainggik.shared.generated.resources.label_budget_history_exceeded_badge
import sainggik.shared.generated.resources.label_budget_history_overlimit_categories
import sainggik.shared.generated.resources.label_budget_history_saved_badge
import sainggik.shared.generated.resources.label_budget_history_total_limit_cycle
import sainggik.shared.generated.resources.label_budget_history_total_realized
import kotlin.math.roundToLong

@Composable
internal fun BudgetHistorySummaryCard(
    cycle: BudgetHistoryState.Content.Cycle,
    modifier: Modifier = Modifier,
) {
    val badgeText = if (cycle.isOverLimit) {
        stringResource(
            Res.string.label_budget_history_exceeded_badge,
            formatCompactRupiah(cycle.totalRemaining),
        )
    } else {
        stringResource(
            Res.string.label_budget_history_saved_badge,
            formatCompactRupiah(cycle.totalRemaining),
        )
    }
    val badgeContainerColor = if (cycle.isOverLimit) {
        SainggikTheme.colors.errorContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = if (cycle.isOverLimit) {
        SainggikTheme.colors.onErrorContainer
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
                space = SainggikTheme.spacing.gutterSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier
                    .weight(1f),
                text = stringResource(Res.string.label_budget_history_total_realized),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            StatusBadge(
                text = badgeText,
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXs),
        )

        Text(
            text = formatCurrency(
                amount = cycle.totalSpent.roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
            style = SainggikTheme.typography.displayLargeMobile,
            color = SainggikTheme.colors.onSurface,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            StatBox(
                modifier = Modifier
                    .weight(1f),
                label = stringResource(Res.string.label_budget_history_total_limit_cycle),
                value = formatCurrency(
                    amount = cycle.totalLimit.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                labelStyle = SainggikTheme.typography.labelSmall,
                valueStyle = SainggikTheme.typography.titleSmall,
            )

            StatBox(
                modifier = Modifier
                    .weight(1f),
                label = stringResource(Res.string.label_budget_history_overlimit_categories),
                value = stringResource(
                    Res.string.label_budget_history_category_count,
                    cycle.overlimitCount,
                ),
                valueColor = if (cycle.overlimitCount > 0) {
                    SainggikTheme.colors.error
                } else {
                    SainggikTheme.colors.onSurface
                },
                labelStyle = SainggikTheme.typography.labelSmall,
                valueStyle = SainggikTheme.typography.titleSmall,
            )
        }
    }
}

@Preview
@Composable
private fun BudgetHistorySummaryCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterLg),
        ) {
            BudgetHistorySummaryCard(
                cycle = BudgetHistoryState.Content.Cycle(
                    periodLabel = "26 Nov – 25 Des 2026",
                    shortMonthLabel = "Nov–Des",
                    rawStartDate = "2026-11-26",
                    rawEndDate = "2026-12-25",
                    totalSpent = 5_620_000.0,
                    totalLimit = 6_000_000.0,
                    totalRemaining = 380_000.0,
                    overlimitCount = 1,
                    categories = emptyList(),
                    comparison = null,
                ),
            )

            BudgetHistorySummaryCard(
                cycle = BudgetHistoryState.Content.Cycle(
                    periodLabel = "26 Okt – 25 Nov 2026",
                    shortMonthLabel = "Okt–Nov",
                    rawStartDate = "2026-10-26",
                    rawEndDate = "2026-11-25",
                    totalSpent = 6_450_000.0,
                    totalLimit = 6_000_000.0,
                    totalRemaining = -450_000.0,
                    overlimitCount = 2,
                    categories = emptyList(),
                    comparison = null,
                ),
            )
        }
    }
}
