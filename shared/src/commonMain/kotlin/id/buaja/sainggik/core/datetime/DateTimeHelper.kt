package id.buaja.sainggik.core.datetime

import kotlinx.datetime.*
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern
import kotlinx.datetime.format.char
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

object DateTimeHelper {
    @OptIn(FormatStringsInDatetimeFormats::class, ExperimentalTime::class)
    fun getCurrentDateTime(
        timeZone: TimeZone = TimeZone.currentSystemDefault()
    ): String {
        val dateTimeFormat = LocalDateTime.Format {
            byUnicodePattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
        }
        val currentMoment: Instant = Clock.System.now()

        val formatted = currentMoment.toLocalDateTime(timeZone = timeZone)
        return formatted.format(dateTimeFormat)
    }

    @OptIn(ExperimentalTime::class)
    fun getCurrentLocalDate(
        timeZone: TimeZone = TimeZone.currentSystemDefault()
    ): LocalDate {
        val currentMoment: Instant = Clock.System.now()
        return currentMoment.toLocalDateTime(
            timeZone = timeZone
        ).date
    }

    fun parseToLocalDate(
        date: String,
        format: DateTimeFormat<LocalDate>,
    ): LocalDate {
        return format.parse(
            input = date
        )
    }

    fun parseToLocalDateOrNull(
        date: String?,
        format: DateTimeFormat<LocalDate>,
    ): LocalDate? {
        if (date.isNullOrBlank()) return null
        return runCatching {
            format.parse(
                input = date
            )
        }.getOrNull()
    }

    fun formatDate(
        date: String,
        inputFormat: DateTimeFormat<LocalDate>,
        outputFormat: DateTimeFormat<LocalDate>
    ): String {
        val parsedDate = inputFormat.parse(
            input = date
        )
        return parsedDate.format(outputFormat)
    }

    fun formatDate(
        date: LocalDate,
        outputFormat: DateTimeFormat<LocalDate>
    ): String {
        return date.format(outputFormat)
    }

    fun formatDateLabel(
        date: String,
        inputFormat: DateTimeFormat<LocalDate>,
        outputFormat: DateTimeFormat<LocalDate>
    ): String {
        val parsedDate = inputFormat.parse(
            input = date
        )
        val today = getCurrentLocalDate()
        val yesterday = today.minus(
            value = 1,
            unit = DateTimeUnit.DAY
        )

        return when (parsedDate) {
            today -> {
                "Hari Ini"
            }

            yesterday -> {
                "Kemarin"
            }

            else -> {
                formatDate(
                    date = date,
                    inputFormat = inputFormat,
                    outputFormat = outputFormat
                )
            }
        }
    }

    fun getCyclePeriod(
        payday: Int,
        referenceDate: LocalDate = getCurrentLocalDate(),
    ): CyclePeriod {
        val startDay = payday.coerceIn(1, daysInMonth(referenceDate.year, referenceDate.month))
        val startDate = LocalDate(
            year = referenceDate.year,
            month = referenceDate.month,
            day = startDay,
        )
        val nextMonth = startDate.plus(value = 1, unit = DateTimeUnit.MONTH)
        val nextPaydayDay = payday.coerceIn(1, daysInMonth(nextMonth.year, nextMonth.month))
        val endDate = LocalDate(
            year = nextMonth.year,
            month = nextMonth.month,
            day = nextPaydayDay,
        ).minus(value = 1, unit = DateTimeUnit.DAY)

        return CyclePeriod(
            startDate = startDate,
            endDate = endDate,
        )
    }

    fun getActiveCyclePeriod(
        payday: Int,
        referenceDate: LocalDate = getCurrentLocalDate(),
    ): CyclePeriod {
        val currentMonthPayday = payday.coerceIn(1, daysInMonth(referenceDate.year, referenceDate.month))
        val cycleAnchorDate = if (referenceDate.day >= currentMonthPayday) {
            referenceDate
        } else {
            referenceDate.minus(value = 1, unit = DateTimeUnit.MONTH)
        }

        return getCyclePeriod(
            payday = payday,
            referenceDate = cycleAnchorDate,
        )
    }

    fun getMonthRange(
        referenceDate: LocalDate = getCurrentLocalDate(),
    ): DateRange {
        val startDate = LocalDate(
            year = referenceDate.year,
            month = referenceDate.month,
            day = 1,
        )
        val endDate = LocalDate(
            year = referenceDate.year,
            month = referenceDate.month,
            day = daysInMonth(
                year = referenceDate.year,
                month = referenceDate.month,
            ),
        )
        return DateRange(
            startDate = startDate,
            endDate = endDate,
            startRaw = formatDate(
                date = startDate,
                outputFormat = Formats.DATE,
            ),
            endRaw = formatDate(
                date = endDate,
                outputFormat = Formats.DATE,
            ),
        )
    }

    fun daysInMonth(
        year: Int,
        month: Month,
    ): Int {
        val firstOfMonth = LocalDate(
            year = year,
            month = month,
            day = 1,
        )
        return firstOfMonth
            .plus(value = 1, unit = DateTimeUnit.MONTH)
            .minus(value = 1, unit = DateTimeUnit.DAY)
            .day
    }

    data class DateRange(
        val startDate: LocalDate,
        val endDate: LocalDate,
        val startRaw: String,
        val endRaw: String,
    )

    object Formats {
        val DATE: DateTimeFormat<LocalDate> = LocalDate.Format {
            year()
            char('-')
            monthNumber()
            char('-')
            day()
        }

        val DATE_SHORT: DateTimeFormat<LocalDate> = LocalDate.Format {
            day()
            char(' ')
            monthName(
                names = SainggikMonthNames.INDONESIAN_ABBREVIATED
            )
            char(' ')
            year()
        }

        val DATE_WITH_DAY: DateTimeFormat<LocalDate> = LocalDate.Format {
            dayOfWeek(
                names = SainggikDayOfWeekNames.INDONESIAN_ABBREVIATED
            )
            char(',')
            char(' ')
            day()
            char(' ')
            monthName(
                names = SainggikMonthNames.INDONESIAN_ABBREVIATED
            )
            char(' ')
            year()
        }

        val YEAR: DateTimeFormat<LocalDate> = LocalDate.Format {
            year()
        }

        val DAY_MONT: DateTimeFormat<LocalDate> = LocalDate.Format {
            day()
            char(' ')
            monthName(
                names = SainggikMonthNames.INDONESIAN_ABBREVIATED
            )
        }

        val DAY_WEEK: DateTimeFormat<LocalDate> = LocalDate.Format {
            dayOfWeek(
                names = SainggikDayOfWeekNames.INDONESIAN_ABBREVIATED
            )
        }

        val MONTH_YEAR: DateTimeFormat<LocalDate> = LocalDate.Format {
            monthName(
                names = SainggikMonthNames.INDONESIAN_FULL
            )
            char(' ')
            year()
        }
    }
}