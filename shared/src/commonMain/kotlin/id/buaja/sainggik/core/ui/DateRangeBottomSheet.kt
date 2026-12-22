package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCalendar
import id.buaja.sainggik.core.designsystem.components.SainggikIconButton
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.array_calendar_weekdays
import sainggik.shared.generated.resources.button_apply_date
import sainggik.shared.generated.resources.desc_select_cycle_date
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.label_end_date
import sainggik.shared.generated.resources.label_next_month
import sainggik.shared.generated.resources.label_previous_month
import sainggik.shared.generated.resources.label_start_date
import sainggik.shared.generated.resources.title_select_cycle_date

enum class DateRangeField {
    START,
    END,
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateRangeBottomSheet(
    initialStartDateRaw: String,
    initialEndDateRaw: String,
    initialActiveField: DateRangeField,
    onDismiss: () -> Unit,
    onApply: (startDateRaw: String, endDateRaw: String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.title_select_cycle_date),
    subtitle: String = stringResource(Res.string.desc_select_cycle_date),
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
            DateRangePickerContent(
                initialStartDateRaw = initialStartDateRaw,
                initialEndDateRaw = initialEndDateRaw,
                initialActiveField = initialActiveField,
                title = title,
                subtitle = subtitle,
                onDismiss = onDismiss,
                onApply = onApply,
            )
        },
    )
}

@Composable
private fun DateRangePickerContent(
    initialStartDateRaw: String,
    initialEndDateRaw: String,
    initialActiveField: DateRangeField,
    onDismiss: () -> Unit,
    onApply: (startDateRaw: String, endDateRaw: String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.title_select_cycle_date),
    subtitle: String = stringResource(Res.string.desc_select_cycle_date),
) {
    val fallbackToday = remember { DateTimeHelper.getCurrentLocalDate() }
    val parsedInitialStart = remember(initialStartDateRaw) {
        DateTimeHelper.parseToLocalDateOrNull(
            date = initialStartDateRaw,
            format = DateTimeHelper.Formats.DATE,
        ) ?: fallbackToday
    }
    val parsedInitialEnd = remember(initialEndDateRaw, parsedInitialStart) {
        DateTimeHelper.parseToLocalDateOrNull(
            date = initialEndDateRaw,
            format = DateTimeHelper.Formats.DATE,
        ) ?: parsedInitialStart.plus(value = 1, unit = DateTimeUnit.MONTH)
            .minus(value = 1, unit = DateTimeUnit.DAY)
    }

    var activeField by remember(initialActiveField) {
        mutableStateOf(initialActiveField)
    }
    var selectedStart by remember(parsedInitialStart) {
        mutableStateOf(parsedInitialStart)
    }
    var selectedEnd by remember(parsedInitialEnd) {
        mutableStateOf(parsedInitialEnd)
    }
    var displayedMonth by remember(initialActiveField, parsedInitialStart, parsedInitialEnd) {
        val anchor = when (initialActiveField) {
            DateRangeField.START -> parsedInitialStart
            DateRangeField.END -> parsedInitialEnd
        }
        mutableStateOf(
            LocalDate(
                year = anchor.year,
                month = anchor.month,
                day = 1,
            ),
        )
    }

    val weekdays = stringArrayResource(Res.array.array_calendar_weekdays)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            ),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = 2.dp
                ),
            ) {
                Text(
                    text = title,
                    style = SainggikTheme.typography.titleLarge,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = subtitle,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }

            SainggikIconButton(
                modifier = Modifier
                    .size(36.dp),
                icon = SainggikIcon.Close,
                contentDescription = stringResource(Res.string.label_close),
                onClick = onDismiss,
                colors = SainggikButtonDefaults.iconColors(
                    containerColor = SainggikTheme.colors.surfaceContainer,
                    contentColor = SainggikTheme.colors.onSurface,
                    borderColor = Color.Transparent,
                ),
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm
            ),
        ) {
            DateRangeModeSelector(
                modifier = Modifier
                    .weight(1f),
                label = stringResource(Res.string.label_start_date),
                dateLabel = DateTimeHelper.formatDate(
                    date = selectedStart,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                ),
                selected = activeField == DateRangeField.START,
                onClick = {
                    activeField = DateRangeField.START
                    displayedMonth = LocalDate(
                        year = selectedStart.year,
                        month = selectedStart.month,
                        day = 1,
                    )
                },
            )

            DateRangeModeSelector(
                modifier = Modifier.weight(1f),
                label = stringResource(Res.string.label_end_date),
                dateLabel = DateTimeHelper.formatDate(
                    date = selectedEnd,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                ),
                selected = activeField == DateRangeField.END,
                onClick = {
                    activeField = DateRangeField.END
                    displayedMonth = LocalDate(
                        year = selectedEnd.year,
                        month = selectedEnd.month,
                        day = 1,
                    )
                },
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        SainggikCalendar(
            displayedMonth = displayedMonth,
            monthTitle = DateTimeHelper.formatDate(
                date = displayedMonth,
                outputFormat = DateTimeHelper.Formats.MONTH_YEAR,
            ),
            onPreviousMonthClick = {
                displayedMonth = displayedMonth.minus(
                    value = 1,
                    unit = DateTimeUnit.MONTH,
                )
            },
            onNextMonthClick = {
                displayedMonth = displayedMonth.plus(
                    value = 1,
                    unit = DateTimeUnit.MONTH,
                )
            },
            selectedStartDate = selectedStart,
            selectedEndDate = selectedEnd,
            weekdays = weekdays,
            previousMonthContentDescription = stringResource(Res.string.label_previous_month),
            nextMonthContentDescription = stringResource(Res.string.label_next_month),
            onDateClick = { clickedDate ->
                when (activeField) {
                    DateRangeField.START -> {
                        selectedStart = clickedDate
                        if (clickedDate > selectedEnd) {
                            selectedEnd = clickedDate
                                .plus(value = 1, unit = DateTimeUnit.MONTH)
                                .minus(value = 1, unit = DateTimeUnit.DAY)
                        }
                        activeField = DateRangeField.END
                    }

                    DateRangeField.END -> {
                        if (clickedDate < selectedStart) {
                            selectedStart = clickedDate
                        } else {
                            selectedEnd = clickedDate
                        }
                    }
                }
            },
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(Res.string.button_apply_date),
            size = SainggikButtonSize.Medium,
            onClick = {
                val startRaw = DateTimeHelper.formatDate(
                    date = selectedStart,
                    outputFormat = DateTimeHelper.Formats.DATE,
                )
                val endRaw = DateTimeHelper.formatDate(
                    date = selectedEnd,
                    outputFormat = DateTimeHelper.Formats.DATE,
                )
                onApply(startRaw, endRaw)
            },
        )
    }
}

@Composable
private fun DateRangeModeSelector(
    label: String,
    dateLabel: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(18.dp)
    val containerColor = if (selected) {
        SainggikTheme.colors.primary.copy(alpha = 0.08f)
    } else {
        SainggikTheme.colors.surfaceContainerLow
    }
    val borderColor = if (selected) {
        SainggikTheme.colors.primary
    } else {
        SainggikTheme.colors.outlineVariant
    }
    val borderWidth = if (selected) 2.dp else 1.dp
    val labelColor = if (selected) {
        SainggikTheme.colors.primary
    } else {
        SainggikTheme.colors.onSurfaceVariant
    }

    Column(
        modifier = modifier
            .clip(shape = shape)
            .background(
                color = containerColor,
                shape = shape,
            )
            .border(
                width = borderWidth,
                color = borderColor,
                shape = shape,
            )
            .rippleClickable(
                onClick = onClick,
                role = Role.RadioButton,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterMd,
                vertical = SainggikTheme.spacing.gutterSm + 2.dp,
            ),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelSmall,
            color = labelColor,
        )

        Text(
            text = dateLabel,
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurface,
        )
    }
}

@Preview
@Composable
private fun DateRangePickerContentPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            DateRangePickerContent(
                initialStartDateRaw = "2026-12-26",
                initialEndDateRaw = "2027-01-25",
                initialActiveField = DateRangeField.START,
                onDismiss = {},
                onApply = { _, _ -> },
            )
        }
    }
}
