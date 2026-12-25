package id.buaja.sainggik.feature.activity.main.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.components.SainggikSelectableTextField
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldSize
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CalendarToday
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Event
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.BottomSheetHeader
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_apply_range
import sainggik.shared.generated.resources.label_custom_range_prompt
import sainggik.shared.generated.resources.label_from
import sainggik.shared.generated.resources.label_to
import sainggik.shared.generated.resources.placeholder_end_date
import sainggik.shared.generated.resources.placeholder_start_date
import sainggik.shared.generated.resources.title_filter_period

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ActivityPeriodFilterBottomSheet(
    periodOptions: List<ActivityState.PeriodOption>,
    selectedPeriodId: String,
    customStartDateLabel: String,
    customEndDateLabel: String,
    onSelectPeriod: (String) -> Unit,
    onCustomStartDateClick: () -> Unit,
    onCustomEndDateClick: () -> Unit,
    onApplyCustomRangeClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentPadding = PaddingValues(
            start = SainggikTheme.spacing.pageMargin,
            end = SainggikTheme.spacing.pageMargin,
            bottom = SainggikTheme.spacing.gutterLg,
        ),
        content = {
            ActivityPeriodFilterContent(
                modifier = Modifier
                    .navigationBarsPadding(),
                periodOptions = periodOptions,
                selectedPeriodId = selectedPeriodId,
                customStartDateLabel = customStartDateLabel,
                customEndDateLabel = customEndDateLabel,
                onSelectPeriod = onSelectPeriod,
                onCustomStartDateClick = onCustomStartDateClick,
                onCustomEndDateClick = onCustomEndDateClick,
                onApplyCustomRangeClick = onApplyCustomRangeClick,
                onDismiss = onDismiss,
            )
        },
    )
}

@Composable
private fun ActivityPeriodFilterContent(
    periodOptions: List<ActivityState.PeriodOption>,
    selectedPeriodId: String,
    customStartDateLabel: String,
    customEndDateLabel: String,
    onSelectPeriod: (String) -> Unit,
    onCustomStartDateClick: () -> Unit,
    onCustomEndDateClick: () -> Unit,
    onApplyCustomRangeClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dateFieldColors = SainggikTextFieldDefaults.colors(
        containerColor = SainggikTheme.colors.surfaceContainerLow,
        labelColor = SainggikTheme.colors.onSurfaceVariant,
        iconColor = SainggikTheme.colors.primary,
    )

    Column(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        BottomSheetHeader(
            title = stringResource(Res.string.title_filter_period),
            onCloseClick = onDismiss,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        SainggikCard(
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(
                all = 0.dp
            ),
        ) {
            periodOptions.forEachIndexed { index, option ->
                PeriodOptionRow(
                    option = option,
                    isSelected = option.id == selectedPeriodId,
                    onClick = {
                        onSelectPeriod(option.id)
                    },
                )

                if (index < periodOptions.lastIndex) {
                    HorizontalDivider(
                        color = SainggikTheme.colors.outlineVariant,
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        HorizontalDivider(
            color = SainggikTheme.colors.outlineVariant,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXs),
        )

        Text(
            text = stringResource(Res.string.label_custom_range_prompt),
            style = SainggikTheme.typography.labelMedium,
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
            SainggikSelectableTextField(
                modifier = Modifier
                    .weight(1f),
                value = customStartDateLabel,
                label = stringResource(Res.string.label_from),
                placeholder = stringResource(Res.string.placeholder_start_date),
                trailingIcon = SainggikIcon.CalendarToday,
                onTrailingIconClick = onCustomStartDateClick,
                shape = SainggikTheme.shapes.full,
                labelStyle = SainggikTheme.typography.labelMedium,
                colors = dateFieldColors,
                size = SainggikTextFieldSize.Compact,
            )

            SainggikSelectableTextField(
                modifier = Modifier
                    .weight(1f),
                value = customEndDateLabel,
                label = stringResource(Res.string.label_to),
                placeholder = stringResource(Res.string.placeholder_end_date),
                trailingIcon = SainggikIcon.Event,
                onTrailingIconClick = onCustomEndDateClick,
                shape = SainggikTheme.shapes.full,
                labelStyle = SainggikTheme.typography.labelMedium,
                colors = dateFieldColors,
                size = SainggikTextFieldSize.Compact,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd),
        )

        SainggikButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(Res.string.button_apply_range),
            size = SainggikButtonSize.Medium,
            onClick = onApplyCustomRangeClick,
        )
    }
}

@Composable
private fun PeriodOptionRow(
    option: ActivityState.PeriodOption,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rowBackground = if (isSelected) {
        SainggikTheme.colors.surfaceContainerLow
    } else {
        SainggikTheme.colors.surfaceContainerLowest
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = rowBackground)
            .rippleClickable(
                onClick = onClick,
                role = Role.RadioButton,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = 14.dp,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            ),
        ) {
            Text(
                text = option.title,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = option.subtitle,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }

        if (isSelected) {
            Icon(
                modifier = Modifier
                    .size(16.dp),
                imageVector = SainggikIcon.CheckCircle,
                contentDescription = null,
                tint = SainggikTheme.colors.primary,
            )
        }
    }
}

@Preview
@Composable
private fun ActivityPeriodFilterContentPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ActivityPeriodFilterContent(
                periodOptions = listOf(
                    ActivityState.PeriodOption(
                        id = "2026-12",
                        title = "Desember 2026",
                        subtitle = "Bulan berjalan · 6 transaksi",
                        startDateRaw = "2026-12-01",
                        endDateRaw = "2026-12-31",
                    ),
                    ActivityState.PeriodOption(
                        id = "2026-11",
                        title = "November 2026",
                        subtitle = "Bulan lalu · 18 transaksi",
                        startDateRaw = "2026-11-01",
                        endDateRaw = "2026-11-30",
                    ),
                    ActivityState.PeriodOption(
                        id = "last-7-days",
                        title = "7 Hari Terakhir",
                        subtitle = "12 – 18 Des 2026",
                        startDateRaw = "2026-12-12",
                        endDateRaw = "2026-12-18",
                    ),
                    ActivityState.PeriodOption(
                        id = "last-30-days",
                        title = "30 Hari Terakhir",
                        subtitle = "19 Nov – 18 Des 2026",
                        startDateRaw = "2026-11-19",
                        endDateRaw = "2026-12-18",
                    ),
                ),
                selectedPeriodId = "2026-12",
                customStartDateLabel = "01 Des 2026",
                customEndDateLabel = "18 Des 2026",
                onSelectPeriod = {},
                onCustomStartDateClick = {},
                onCustomEndDateClick = {},
                onApplyCustomRangeClick = {},
                onDismiss = {},
            )
        }
    }
}
