package id.buaja.sainggik.feature.budget.main.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikElevatedCard
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicator
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicatorDefaults
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.StatBox
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_past_history
import sainggik.shared.generated.resources.label_budget_remaining_period
import sainggik.shared.generated.resources.label_budget_reset_cycle
import sainggik.shared.generated.resources.label_budget_spent
import sainggik.shared.generated.resources.label_budget_total_limit
import sainggik.shared.generated.resources.label_budget_used_percentage
import kotlin.math.roundToLong

@Composable
internal fun BudgetSummaryHeroCard(
    shortPeriodLabel: String,
    nextResetDateLabel: String,
    totalRemaining: Double,
    totalSpent: Double,
    totalLimit: Double,
    usedPercentage: Int,
    onHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val badgeContainerColor = when {
        usedPercentage >= 100 -> SainggikTheme.colors.errorContainer
        usedPercentage >= 80 -> SainggikTheme.colors.tertiaryContainer
        else -> SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = when {
        usedPercentage >= 100 -> SainggikTheme.colors.onErrorContainer
        usedPercentage >= 80 -> SainggikTheme.colors.onTertiaryContainer
        else -> SainggikTheme.colors.onSecondaryContainer
    }

    SainggikElevatedCard(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            )
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterXs
                )
            ) {
                Text(
                    text = stringResource(
                        Res.string.label_budget_remaining_period,
                        shortPeriodLabel,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onPrimaryContainer,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = formatCurrency(
                        amount = totalRemaining.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                    style = SainggikTheme.typography.displayLargeMobile,
                    color = SainggikTheme.colors.onPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            StatusBadge(
                modifier = Modifier.padding(
                    start = SainggikTheme.spacing.gutterSm,
                ),
                text = stringResource(
                    Res.string.label_budget_used_percentage,
                    usedPercentage,
                ),
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        SainggikProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            progress = usedPercentage,
            showLabel = false,
            warningThreshold = 80,
            colors = SainggikProgressIndicatorDefaults.onPrimaryColors(),
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            StatBox(
                modifier = Modifier.weight(1f),
                label = stringResource(Res.string.label_budget_spent),
                value = formatCurrency(
                    amount = totalSpent.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                containerColor = SainggikTheme.colors.onPrimary.copy(alpha = 0.12f),
                labelColor = SainggikTheme.colors.onPrimaryContainer,
                valueColor = SainggikTheme.colors.onPrimary,
            )

            StatBox(
                modifier = Modifier.weight(1f),
                label = stringResource(Res.string.label_budget_total_limit),
                value = formatCurrency(
                    amount = totalLimit.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                containerColor = SainggikTheme.colors.onPrimary.copy(alpha = 0.12f),
                labelColor = SainggikTheme.colors.onPrimaryContainer,
                valueColor = SainggikTheme.colors.onPrimary,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        HorizontalDivider(
            color = SainggikTheme.colors.primaryContainer,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXs)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(
                    Res.string.label_budget_reset_cycle,
                    nextResetDateLabel,
                ),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onPrimaryContainer,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                modifier = Modifier
                    .clip(shape = SainggikTheme.shapes.small)
                    .rippleClickable(
                        onClick = onHistoryClick,
                        role = Role.Button,
                        rippleColor = SainggikTheme.colors.secondaryContainer,
                    )
                    .padding(
                        horizontal = SainggikTheme.spacing.gutterXs,
                        vertical = 2.dp,
                    ),
                text = stringResource(Res.string.label_budget_past_history),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.secondaryContainer,
            )
        }
    }
}

@Preview
@Composable
private fun BudgetSummaryHeroCardPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BudgetSummaryHeroCard(
                shortPeriodLabel = "26 Des – 25 Jan",
                nextResetDateLabel = "26 Jan 2027",
                totalRemaining = 1_950_000.0,
                totalSpent = 4_050_000.0,
                totalLimit = 6_000_000.0,
                usedPercentage = 68,
                onHistoryClick = {},
            )
        }
    }
}
