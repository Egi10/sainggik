package id.buaja.sainggik.core.datetime

import kotlinx.datetime.*
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.format.char
import kotlin.time.Clock
import kotlin.time.Instant

object DateTimeHelper {
    fun getCurrentDateTime(
        timeZone: TimeZone = TimeZone.currentSystemDefault()
    ): String {
        val currentMoment: Instant = Clock.System.now()
        val formatted = currentMoment.toLocalDateTime(timeZone = timeZone)
        return formatted.format(Formats.DATE_TIME_ISO)
    }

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

    fun parseToLocalDateTimeOrNull(
        dateTime: String?,
        format: DateTimeFormat<LocalDateTime> = Formats.DATE_TIME_ISO,
    ): LocalDateTime? {
        if (dateTime.isNullOrBlank()) return null
        return runCatching {
            format.parse(
                input = dateTime,
            )
        }.getOrElse {
            runCatching {
                LocalDateTime.Formats.ISO.parse(
                    input = dateTime,
                )
            }.getOrNull()
        }
    }

    fun formatDateTime(
        dateTime: LocalDateTime,
        outputFormat: DateTimeFormat<LocalDateTime>,
    ): String {
        return dateTime.format(outputFormat)
    }

    fun formatDateOrRaw(
        date: String,
        inputFormat: DateTimeFormat<LocalDate> = Formats.DATE,
        outputFormat: DateTimeFormat<LocalDate> = Formats.DATE_SHORT,
    ): String {
        val parsed = parseToLocalDateOrNull(
            date = date,
            format = inputFormat,
        ) ?: return date

        return formatDate(
            date = parsed,
            outputFormat = outputFormat,
        )
    }

    fun formatDateTimeLabel(
        date: String,
        createdAt: String,
        dateInputFormat: DateTimeFormat<LocalDate> = Formats.DATE,
        dateTimeInputFormat: DateTimeFormat<LocalDateTime> = Formats.DATE_TIME_ISO,
        dateOutputFormat: DateTimeFormat<LocalDate> = Formats.DATE_SHORT,
        dateTimeOutputFormat: DateTimeFormat<LocalDateTime> = Formats.DATE_SHORT_WITH_TIME,
    ): String {
        val parsedDate = parseToLocalDateOrNull(
            date = date,
            format = dateInputFormat,
        ) ?: return date

        val parsedCreatedAt = parseToLocalDateTimeOrNull(
            dateTime = createdAt,
            format = dateTimeInputFormat,
        ) ?: return formatDate(
            date = parsedDate,
            outputFormat = dateOutputFormat,
        )

        return formatDateTime(
            dateTime = LocalDateTime(
                date = parsedDate,
                time = parsedCreatedAt.time,
            ),
            outputFormat = dateTimeOutputFormat,
        )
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

        val DATE_TIME_ISO: DateTimeFormat<LocalDateTime> = LocalDateTime.Format {
            year()
            char('-')
            monthNumber()
            char('-')
            day()
            char('T')
            hour()
            char(':')
            minute()
            char(':')
            second()
            char('Z')
        }

        val DATE_SHORT_WITH_TIME: DateTimeFormat<LocalDateTime> = LocalDateTime.Format {
            day()
            char(' ')
            monthName(
                names = SainggikMonthNames.INDONESIAN_ABBREVIATED
            )
            char(' ')
            year()
            chars(" · ")
            hour()
            char(':')
            minute()
        }
    }
}