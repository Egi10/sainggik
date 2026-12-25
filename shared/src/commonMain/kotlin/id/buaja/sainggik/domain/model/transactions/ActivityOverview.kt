package id.buaja.sainggik.domain.model.transactions

import kotlinx.datetime.LocalDate

sealed interface ActivityOverview {
    data class Empty(
        val referenceDate: LocalDate,
    ) : ActivityOverview

    data class Active(
        val referenceDate: LocalDate,
        val startDateRaw: String,
        val endDateRaw: String,
        val transactions: List<TransactionWithCategory>,
        val totalIncome: Double,
        val totalExpense: Double,
        val currentMonthCount: Long,
        val previousMonthCount: Long,
    ) : ActivityOverview
}
