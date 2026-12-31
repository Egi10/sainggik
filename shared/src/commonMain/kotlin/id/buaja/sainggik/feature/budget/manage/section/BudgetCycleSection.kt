package id.buaja.sainggik.feature.budget.manage.section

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikCardDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikSelectableTextField
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldSize
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.Lock
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.StatusBadge
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_budget_cycle_auto_archive
import sainggik.shared.generated.resources.label_budget_cycle
import sainggik.shared.generated.resources.label_budget_cycle_duration_days
import sainggik.shared.generated.resources.label_end_date
import sainggik.shared.generated.resources.label_locked
import sainggik.shared.generated.resources.label_start_date
import sainggik.shared.generated.resources.placeholder_end_date
import sainggik.shared.generated.resources.placeholder_start_date

@Composable
internal fun BudgetCycleSection(
    startDateLabel: String,
    endDateLabel: String,
    onStartDateClick: () -> Unit,
    onEndDateClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.label_budget_cycle),
    enabled: Boolean = true,
    durationDays: Int? = null,
) {
    val cardColors = SainggikCardDefaults.cardColors(
        containerColor = if (enabled) {
            SainggikTheme.colors.surfaceContainerLowest
        } else {
            SainggikTheme.colors.surfaceContainerLow
        },
    )
    val dateFieldColors = SainggikTextFieldDefaults.colors(
        containerColor = SainggikTheme.colors.surfaceContainerLow,
        disabledContainerColor = SainggikTheme.colors.surfaceContainerLowest,
        disabledTextColor = SainggikTheme.colors.onSurfaceVariant,
        labelColor = SainggikTheme.colors.onSurfaceVariant,
        iconColor = SainggikTheme.colors.primary,
    )

    SainggikCard(
        modifier = modifier,
        colors = cardColors,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
            )

            if (!enabled) {
                StatusBadge(
                    text = stringResource(Res.string.label_locked),
                    leadingIcon = SainggikIcon.Lock,
                    iconSize = 14.dp,
                    containerColor = SainggikTheme.colors.surfaceContainerLowest,
                    contentColor = SainggikTheme.colors.onSurfaceVariant,
                    borderColor = SainggikTheme.colors.outlineVariant,
                    contentPadding = PaddingValues(
                        horizontal = 10.dp,
                        vertical = 6.dp,
                    ),
                )
            } else if (durationDays != null && durationDays > 0) {
                Text(
                    text = stringResource(
                        Res.string.label_budget_cycle_duration_days,
                        durationDays,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }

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
            SainggikSelectableTextField(
                modifier = Modifier
                    .weight(1f),
                value = startDateLabel,
                label = stringResource(Res.string.label_start_date),
                placeholder = stringResource(Res.string.placeholder_start_date),
                trailingIcon = SainggikIcon.Calendar,
                onTrailingIconClick = onStartDateClick,
                enabled = enabled,
                shape = SainggikTheme.shapes.full,
                labelStyle = SainggikTheme.typography.labelMedium,
                trailingIconSize = 18.dp,
                colors = dateFieldColors,
                size = SainggikTextFieldSize.ExtraSmall,
            )

            SainggikSelectableTextField(
                modifier = Modifier
                    .weight(1f),
                value = endDateLabel,
                label = stringResource(Res.string.label_end_date),
                placeholder = stringResource(Res.string.placeholder_end_date),
                trailingIcon = SainggikIcon.Calendar,
                onTrailingIconClick = onEndDateClick,
                enabled = enabled,
                shape = SainggikTheme.shapes.full,
                labelStyle = SainggikTheme.typography.labelMedium,
                trailingIconSize = 18.dp,
                colors = dateFieldColors,
                size = SainggikTextFieldSize.ExtraSmall,
            )
        }

        if (endDateLabel.isNotBlank()) {
            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd),
            )

            Text(
                text = stringResource(
                    Res.string.desc_budget_cycle_auto_archive,
                    endDateLabel,
                ),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
private fun BudgetCycleSectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            BudgetCycleSection(
                startDateLabel = "26 Des 2026",
                endDateLabel = "25 Jan 2027",
                onStartDateClick = {},
                onEndDateClick = {},
            )

            BudgetCycleSection(
                startDateLabel = "26 Des 2026",
                endDateLabel = "25 Jan 2027",
                enabled = false,
                onStartDateClick = {},
                onEndDateClick = {},
            )
        }
    }
}
