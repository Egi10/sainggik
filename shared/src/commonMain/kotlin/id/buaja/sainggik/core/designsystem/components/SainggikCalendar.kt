package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.ChevronLeft
import id.buaja.sainggik.core.designsystem.icon.collection.ChevronRight
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month
import kotlinx.datetime.isoDayNumber
import kotlinx.datetime.minus
import kotlinx.datetime.plus

@Immutable
data class SainggikCalendarColors(
    val monthTitleColor: Color,
    val navigationContainerColor: Color,
    val navigationContentColor: Color,
    val weekdayColor: Color,
    val dayTextColor: Color,
    val disabledDayTextColor: Color,
    val selectedDayContainerColor: Color,
    val selectedDayContentColor: Color,
    val inRangeDayContainerColor: Color,
    val inRangeDayContentColor: Color,
)

object SainggikCalendarDefaults {
    val Weekdays: List<String> = listOf("Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")
    val NavigationButtonSize = 32.dp
    val DayRowHeight = 42.dp
    val DayCellSize = 36.dp

    @Composable
    fun colors(
        monthTitleColor: Color = SainggikTheme.colors.onSurface,
        navigationContainerColor: Color = SainggikTheme.colors.surfaceContainer,
        navigationContentColor: Color = SainggikTheme.colors.onSurface,
        weekdayColor: Color = SainggikTheme.colors.onSurfaceVariant,
        dayTextColor: Color = SainggikTheme.colors.onSurface,
        disabledDayTextColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.35f),
        selectedDayContainerColor: Color = SainggikTheme.colors.primary,
        selectedDayContentColor: Color = SainggikTheme.colors.onPrimary,
        inRangeDayContainerColor: Color = SainggikTheme.colors.primary.copy(alpha = 0.16f),
        inRangeDayContentColor: Color = SainggikTheme.colors.primary,
    ): SainggikCalendarColors = SainggikCalendarColors(
        monthTitleColor = monthTitleColor,
        navigationContainerColor = navigationContainerColor,
        navigationContentColor = navigationContentColor,
        weekdayColor = weekdayColor,
        dayTextColor = dayTextColor,
        disabledDayTextColor = disabledDayTextColor,
        selectedDayContainerColor = selectedDayContainerColor,
        selectedDayContentColor = selectedDayContentColor,
        inRangeDayContainerColor = inRangeDayContainerColor,
        inRangeDayContentColor = inRangeDayContentColor,
    )
}

@Composable
fun SainggikCalendar(
    displayedMonth: LocalDate,
    monthTitle: String,
    onPreviousMonthClick: () -> Unit,
    onNextMonthClick: () -> Unit,
    selectedStartDate: LocalDate?,
    onDateClick: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    selectedEndDate: LocalDate? = null,
    minDate: LocalDate? = null,
    maxDate: LocalDate? = null,
    weekdays: List<String> = SainggikCalendarDefaults.Weekdays,
    previousMonthContentDescription: String = "Bulan Sebelumnya",
    nextMonthContentDescription: String = "Bulan Berikutnya",
    colors: SainggikCalendarColors = SainggikCalendarDefaults.colors(),
) {
    val canGoPrevious = remember(displayedMonth, minDate) {
        if (minDate == null) {
            true
        } else {
            val prevMonth = displayedMonth.minus(value = 1, unit = DateTimeUnit.MONTH)
            val lastDayOfPrevMonth = LocalDate(
                year = prevMonth.year,
                month = prevMonth.month,
                day = calendarDaysInMonth(year = prevMonth.year, month = prevMonth.month),
            )
            lastDayOfPrevMonth >= minDate
        }
    }

    val canGoNext = remember(displayedMonth, maxDate) {
        if (maxDate == null) {
            true
        } else {
            val nextMonth = displayedMonth.plus(value = 1, unit = DateTimeUnit.MONTH)
            val firstDayOfNextMonth = LocalDate(
                year = nextMonth.year,
                month = nextMonth.month,
                day = 1,
            )
            firstDayOfNextMonth <= maxDate
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikIconButton(
                modifier = Modifier.size(SainggikCalendarDefaults.NavigationButtonSize),
                icon = SainggikIcon.ChevronLeft,
                contentDescription = previousMonthContentDescription,
                enabled = canGoPrevious,
                onClick = onPreviousMonthClick,
                colors = SainggikButtonDefaults.iconColors(
                    containerColor = colors.navigationContainerColor,
                    contentColor = colors.navigationContentColor,
                    borderColor = Color.Transparent,
                ),
            )

            Text(
                text = monthTitle,
                style = SainggikTheme.typography.titleSmall,
                color = colors.monthTitleColor,
            )

            SainggikIconButton(
                modifier = Modifier.size(SainggikCalendarDefaults.NavigationButtonSize),
                icon = SainggikIcon.ChevronRight,
                contentDescription = nextMonthContentDescription,
                enabled = canGoNext,
                onClick = onNextMonthClick,
                colors = SainggikButtonDefaults.iconColors(
                    containerColor = colors.navigationContainerColor,
                    contentColor = colors.navigationContentColor,
                    borderColor = Color.Transparent,
                ),
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            weekdays.forEach { dayName ->
                Text(
                    modifier = Modifier.weight(1f),
                    text = dayName,
                    style = SainggikTheme.typography.labelSmall,
                    color = colors.weekdayColor,
                    textAlign = TextAlign.Center,
                )
            }
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        SainggikCalendarGrid(
            displayedMonth = displayedMonth,
            selectedStartDate = selectedStartDate,
            selectedEndDate = selectedEndDate,
            minDate = minDate,
            maxDate = maxDate,
            colors = colors,
            onDateClick = onDateClick,
        )
    }
}

@Composable
private fun SainggikCalendarGrid(
    displayedMonth: LocalDate,
    selectedStartDate: LocalDate?,
    selectedEndDate: LocalDate?,
    minDate: LocalDate?,
    maxDate: LocalDate?,
    colors: SainggikCalendarColors,
    onDateClick: (LocalDate) -> Unit,
) {
    val monthStart = remember(displayedMonth) {
        LocalDate(
            year = displayedMonth.year,
            month = displayedMonth.month,
            day = 1,
        )
    }
    val daysInMonth = remember(monthStart) {
        calendarDaysInMonth(
            year = monthStart.year,
            month = monthStart.month,
        )
    }
    val leadingEmptyCells = remember(monthStart) {
        if (monthStart.dayOfWeek == DayOfWeek.SUNDAY) {
            0
        } else {
            monthStart.dayOfWeek.isoDayNumber
        }
    }
    val cells = remember(monthStart, daysInMonth, leadingEmptyCells) {
        buildList<LocalDate?> {
            repeat(leadingEmptyCells) { add(null) }
            for (day in 1..daysInMonth) {
                add(
                    LocalDate(
                        year = monthStart.year,
                        month = monthStart.month,
                        day = day,
                    ),
                )
            }
            val remainder = size % 7
            if (remainder != 0) {
                repeat(7 - remainder) { add(null) }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterXs
        ),
    ) {
        cells.chunked(7).forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                week.forEach { date ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(SainggikCalendarDefaults.DayRowHeight),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (date != null) {
                            val isEnabled = (minDate == null || date >= minDate) &&
                                    (maxDate == null || date <= maxDate)
                            val isEdge = date == selectedStartDate ||
                                    (selectedEndDate != null && date == selectedEndDate)
                            val isInRange = selectedStartDate != null &&
                                    selectedEndDate != null &&
                                    date > selectedStartDate &&
                                    date < selectedEndDate

                            val circleColor = when {
                                isEdge -> colors.selectedDayContainerColor
                                isInRange -> colors.inRangeDayContainerColor
                                else -> Color.Transparent
                            }
                            val textColor = when {
                                !isEnabled -> colors.disabledDayTextColor
                                isEdge -> colors.selectedDayContentColor
                                isInRange -> colors.inRangeDayContentColor
                                else -> colors.dayTextColor
                            }

                            Box(
                                modifier = Modifier
                                    .size(SainggikCalendarDefaults.DayCellSize)
                                    .clip(shape = SainggikTheme.shapes.full)
                                    .background(
                                        color = circleColor,
                                        shape = SainggikTheme.shapes.full,
                                    )
                                    .then(
                                        if (isEnabled) {
                                            Modifier.rippleClickable(
                                                onClick = { onDateClick(date) },
                                                role = Role.Button,
                                            )
                                        } else {
                                            Modifier
                                        },
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = date.day.toString(),
                                    style = if (isEdge || isInRange) {
                                        SainggikTheme.typography.labelMedium
                                    } else {
                                        SainggikTheme.typography.bodySmall
                                    },
                                    color = textColor,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun calendarDaysInMonth(
    year: Int,
    month: Month,
): Int = when (month) {
    Month.JANUARY,
    Month.MARCH,
    Month.MAY,
    Month.JULY,
    Month.AUGUST,
    Month.OCTOBER,
    Month.DECEMBER,
        -> 31

    Month.APRIL,
    Month.JUNE,
    Month.SEPTEMBER,
    Month.NOVEMBER,
        -> 30

    Month.FEBRUARY -> {
        val isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
        if (isLeapYear) 29 else 28
    }
}

@Preview
@Composable
private fun SainggikCalendarSinglePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            SainggikCalendar(
                displayedMonth = LocalDate(year = 2026, month = Month.DECEMBER, day = 1),
                monthTitle = "Desember 2026",
                onPreviousMonthClick = {},
                onNextMonthClick = {},
                selectedStartDate = LocalDate(year = 2026, month = Month.DECEMBER, day = 18),
                onDateClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun SainggikCalendarRangePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            SainggikCalendar(
                displayedMonth = LocalDate(year = 2026, month = Month.DECEMBER, day = 1),
                monthTitle = "Desember 2026",
                onPreviousMonthClick = {},
                onNextMonthClick = {},
                selectedStartDate = LocalDate(year = 2026, month = Month.DECEMBER, day = 10),
                selectedEndDate = LocalDate(year = 2026, month = Month.DECEMBER, day = 25),
                onDateClick = {},
            )
        }
    }
}
