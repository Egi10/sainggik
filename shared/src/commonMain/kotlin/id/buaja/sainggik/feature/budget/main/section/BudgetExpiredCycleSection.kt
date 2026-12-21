package id.buaja.sainggik.feature.budget.main.section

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikSecondaryButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.ContentCopy
import id.buaja.sainggik.core.designsystem.icon.collection.EventAvailable
import id.buaja.sainggik.core.designsystem.icon.collection.EventRepeat
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.InfoBanner
import id.buaja.sainggik.core.ui.StatBox
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.main.contract.BudgetState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_copy_previous_cycle
import sainggik.shared.generated.resources.button_set_new_budget
import sainggik.shared.generated.resources.button_view_history
import sainggik.shared.generated.resources.desc_budget_cycle_ended
import sainggik.shared.generated.resources.desc_budget_new_cycle_unset
import sainggik.shared.generated.resources.label_budget_over_limit
import sainggik.shared.generated.resources.label_budget_saved_remaining
import sainggik.shared.generated.resources.label_budget_total_spent
import sainggik.shared.generated.resources.title_budget_cycle_ended
import sainggik.shared.generated.resources.title_budget_new_cycle_unset
import sainggik.shared.generated.resources.title_budget_previous_archive
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun BudgetExpiredCycleSection(
    state: BudgetState.ExpiredCycle,
    onAddBudgetClick: () -> Unit,
    onCopyFromPreviousCycleClick: () -> Unit,
    onHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterSm,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        InfoBanner(
            icon = SainggikIcon.EventAvailable,
            title = stringResource(
                Res.string.title_budget_cycle_ended,
                state.previousPeriodLabel,
            ),
            message = stringResource(
                Res.string.desc_budget_cycle_ended,
                state.todayLabel,
            ),
        )

        BudgetNewCycleCard(
            periodLabel = state.periodLabel,
            isCopying = state.isCopying,
            onAddBudgetClick = onAddBudgetClick,
            onCopyFromPreviousCycleClick = onCopyFromPreviousCycleClick,
        )

        BudgetPreviousArchiveCard(
            previousPeriodLabel = state.previousPeriodLabel,
            totalSpent = state.previousTotalSpent,
            totalRemaining = state.previousTotalRemaining,
            onHistoryClick = onHistoryClick,
        )
    }
}

@Composable
private fun BudgetNewCycleCard(
    periodLabel: String,
    isCopying: Boolean,
    onAddBudgetClick: () -> Unit,
    onCopyFromPreviousCycleClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.section
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconBadge(
            icon = SainggikIcon.EventRepeat,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        Text(
            text = stringResource(Res.string.title_budget_new_cycle_unset),
            style = SainggikTheme.typography.headlineMedium,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        Text(
            text = stringResource(
                Res.string.desc_budget_new_cycle_unset,
                periodLabel,
            ),
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        SainggikButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(Res.string.button_set_new_budget),
            leadingIcon = SainggikIcon.Add,
            size = SainggikButtonSize.Medium,
            enable = !isCopying,
            onClick = onAddBudgetClick,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        SainggikSecondaryButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(Res.string.button_copy_previous_cycle),
            leadingIcon = SainggikIcon.ContentCopy,
            size = SainggikButtonSize.Large,
            enabled = !isCopying,
            colors = SainggikButtonDefaults.secondaryColors(
                containerColor = SainggikTheme.colors.surfaceContainerLow,
                contentColor = SainggikTheme.colors.onSurface,
            ),
            onClick = onCopyFromPreviousCycleClick,
        )
    }
}

@Composable
private fun BudgetPreviousArchiveCard(
    previousPeriodLabel: String,
    totalSpent: Double,
    totalRemaining: Double,
    onHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isOverLimit = totalRemaining < 0
    val remainingLabel = if (isOverLimit) {
        stringResource(Res.string.label_budget_over_limit)
    } else {
        stringResource(Res.string.label_budget_saved_remaining)
    }
    val remainingColor = if (isOverLimit) {
        SainggikTheme.colors.error
    } else {
        SainggikTheme.colors.secondary
    }

    SainggikCard(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.pageMargin
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
            ) {
                Text(
                    text = stringResource(Res.string.title_budget_previous_archive),
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = previousPeriodLabel,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }

            Text(
                modifier = Modifier
                    .clip(shape = SainggikTheme.shapes.small)
                    .rippleClickable(
                        onClick = onHistoryClick,
                        role = Role.Button,
                        rippleColor = SainggikTheme.colors.primary,
                    )
                    .padding(
                        horizontal = SainggikTheme.spacing.gutterXs,
                        vertical = 2.dp,
                    ),
                text = stringResource(Res.string.button_view_history),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.primary,
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            StatBox(
                modifier = Modifier
                    .weight(1f),
                label = stringResource(Res.string.label_budget_total_spent),
                value = formatCurrency(
                    amount = totalSpent.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                labelStyle = SainggikTheme.typography.labelSmall,
                valueStyle = SainggikTheme.typography.titleSmall,
                contentPadding = PaddingValues(
                    all = SainggikTheme.spacing.gutterMd,
                ),
            )

            StatBox(
                modifier = Modifier
                    .weight(1f),
                label = remainingLabel,
                value = formatCurrency(
                    amount = abs(totalRemaining).roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                valueColor = remainingColor,
                labelStyle = SainggikTheme.typography.labelSmall,
                valueStyle = SainggikTheme.typography.titleSmall,
                contentPadding = PaddingValues(
                    all = SainggikTheme.spacing.gutterMd,
                ),
            )
        }
    }
}

@Preview
@Composable
private fun BudgetExpiredCycleSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetExpiredCycleSection(
                state = BudgetState.ExpiredCycle(
                    periodLabel = "27 Des 2026 – 26 Jan 2027",
                    previousPeriodLabel = "25 Nov – 26 Des 2026",
                    todayLabel = "27 Des 2026",
                    previousTotalSpent = 5_620_000.0,
                    previousTotalRemaining = 380_000.0,
                ),
                onAddBudgetClick = {},
                onCopyFromPreviousCycleClick = {},
                onHistoryClick = {},
            )
        }
    }
}
