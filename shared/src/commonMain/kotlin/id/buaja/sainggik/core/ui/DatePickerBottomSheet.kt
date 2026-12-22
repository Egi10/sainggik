package id.buaja.sainggik.core.ui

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.array_calendar_weekdays
import sainggik.shared.generated.resources.button_select_date
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.label_next_month
import sainggik.shared.generated.resources.label_previous_month
import sainggik.shared.generated.resources.title_select_date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerBottomSheet(
    initialDateRaw: String,
    onDismiss: () -> Unit,
    onApply: (dateRaw: String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.title_select_date),
    buttonText: String = stringResource(Res.string.button_select_date),
    minDateRaw: String? = null,
    maxDateRaw: String? = null,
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
            DatePickerContent(
                initialDateRaw = initialDateRaw,
                title = title,
                buttonText = buttonText,
                minDateRaw = minDateRaw,
                maxDateRaw = maxDateRaw,
                onDismiss = onDismiss,
                onApply = onApply,
            )
        },
    )
}

@Composable
fun DatePickerContent(
    initialDateRaw: String,
    onDismiss: () -> Unit,
    onApply: (dateRaw: String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.title_select_date),
    buttonText: String = stringResource(Res.string.button_select_date),
    minDateRaw: String? = null,
    maxDateRaw: String? = null,
) {
    val fallbackToday = remember { DateTimeHelper.getCurrentLocalDate() }
    val parsedInitialDate = remember(initialDateRaw) {
        DateTimeHelper.parseToLocalDateOrNull(
            date = initialDateRaw,
            format = DateTimeHelper.Formats.DATE,
        ) ?: fallbackToday
    }
    val parsedMinDate = remember(minDateRaw) {
        DateTimeHelper.parseToLocalDateOrNull(
            date = minDateRaw,
            format = DateTimeHelper.Formats.DATE,
        )
    }
    val parsedMaxDate = remember(maxDateRaw) {
        DateTimeHelper.parseToLocalDateOrNull(
            date = maxDateRaw,
            format = DateTimeHelper.Formats.DATE,
        )
    }

    var selectedDate by remember(parsedInitialDate) {
        mutableStateOf(parsedInitialDate)
    }
    var displayedMonth by remember(parsedInitialDate) {
        mutableStateOf(
            LocalDate(
                year = parsedInitialDate.year,
                month = parsedInitialDate.month,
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
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterXs),
            ) {
                Text(
                    text = title,
                    style = SainggikTheme.typography.headlineMedium,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = DateTimeHelper.formatDate(
                        date = selectedDate,
                        outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                    ),
                    style = SainggikTheme.typography.labelMedium,
                    color = SainggikTheme.colors.primary,
                )
            }

            SainggikIconButton(
                modifier = Modifier
                    .padding(start = SainggikTheme.spacing.gutterMd)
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

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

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
            selectedStartDate = selectedDate,
            minDate = parsedMinDate,
            maxDate = parsedMaxDate,
            weekdays = weekdays,
            previousMonthContentDescription = stringResource(Res.string.label_previous_month),
            nextMonthContentDescription = stringResource(Res.string.label_next_month),
            onDateClick = { clickedDate ->
                selectedDate = clickedDate
            },
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = buttonText,
            size = SainggikButtonSize.Large,
            onClick = {
                val dateRaw = DateTimeHelper.formatDate(
                    date = selectedDate,
                    outputFormat = DateTimeHelper.Formats.DATE,
                )
                onApply(dateRaw)
            },
        )
    }
}

@Preview
@Composable
private fun DatePickerContentPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            DatePickerContent(
                initialDateRaw = "2026-12-18",
                title = "Pilih Tanggal Transaksi",
                onDismiss = {},
                onApply = {},
            )
        }
    }
}
