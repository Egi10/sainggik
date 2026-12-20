package id.buaja.sainggik.core.datetime

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.DateTimeFormat

data class CyclePeriod(
    val startDate: LocalDate,
    val endDate: LocalDate,
) {
    fun formatLabel(
        format: DateTimeFormat<LocalDate> = DateTimeHelper.Formats.DATE_SHORT,
        separator: String = " – ",
    ): String {
        val startLabel = DateTimeHelper.formatDate(
            date = startDate,
            outputFormat = format,
        )
        val endLabel = DateTimeHelper.formatDate(
            date = endDate,
            outputFormat = format,
        )

        return "$startLabel$separator$endLabel"
    }
}
