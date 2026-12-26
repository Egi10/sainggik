package id.buaja.sainggik.core.utils

import kotlin.math.abs
import kotlin.math.roundToLong

enum class AppLocale(
    val languageCode: String,
    val countryCode: String,
    val currencyCode: String
) {
    INDONESIA("id", "ID", "IDR"),
    USA("en", "US", "USD"),
    UK("en", "GB", "GBP"),
    SINGAPORE("en", "SG", "SGD"),
    MALAYSIA("ms", "MY", "MYR"),
    THAILAND("th", "TH", "THB"),
    JAPAN("ja", "JP", "JPY"),
    KOREA("ko", "KR", "KRW"),
    AUSTRALIA("en", "AU", "AUD")
}

expect fun formatCurrency(amount: Long, locale: AppLocale): String

fun formatCompactRupiah(amount: Double): String {
    val value = abs(amount).roundToLong()
    return when {
        value >= 1_000_000_000L -> {
            val scaled = (value / 100_000_000.0).roundToLong()
            formatCompactUnit(scaled = scaled, unit = "M")
        }

        value >= 1_000_000L -> {
            val scaled = (value / 100_000.0).roundToLong()
            formatCompactUnit(scaled = scaled, unit = "jt")
        }

        (value >= 1_000L) && (value % 1_000L == 0L) -> {
            "Rp ${value / 1_000L} rb"
        }

        value >= 10_000L -> {
            val scaled = (value / 100.0).roundToLong()
            formatCompactUnit(scaled = scaled, unit = "rb")
        }

        else -> {
            formatCurrency(
                amount = value,
                locale = AppLocale.INDONESIA,
            )
        }
    }
}

fun formatCompactAmount(
    amount: Double,
    showZeroDecimalForMillion: Boolean = false,
): String {
    val value = abs(amount).roundToLong()
    return when {
        value >= 1_000_000_000L -> {
            val scaled = (value / 100_000_000.0).roundToLong()
            formatCompactNumber(scaled = scaled, unit = "M", showZeroDecimal = showZeroDecimalForMillion)
        }

        value >= 1_000_000L -> {
            val scaled = (value / 100_000.0).roundToLong()
            formatCompactNumber(scaled = scaled, unit = "jt", showZeroDecimal = showZeroDecimalForMillion)
        }

        (value >= 1_000L) && (value % 1_000L == 0L) -> {
            "${value / 1_000L} rb"
        }

        value >= 10_000L -> {
            val scaled = (value / 100.0).roundToLong()
            formatCompactNumber(scaled = scaled, unit = "rb", showZeroDecimal = false)
        }

        else -> {
            value.toString()
        }
    }
}

private fun formatCompactUnit(
    scaled: Long,
    unit: String,
): String {
    return "Rp ${formatCompactNumber(scaled = scaled, unit = unit, showZeroDecimal = false)}"
}

private fun formatCompactNumber(
    scaled: Long,
    unit: String,
    showZeroDecimal: Boolean,
): String {
    val whole = scaled / 10L
    val decimal = scaled % 10L
    return if (decimal == 0L && !showZeroDecimal) {
        "$whole $unit"
    } else {
        "$whole,$decimal $unit"
    }
}