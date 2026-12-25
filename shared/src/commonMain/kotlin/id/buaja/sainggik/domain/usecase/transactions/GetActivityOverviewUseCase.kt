package id.buaja.sainggik.domain.usecase.transactions

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResultStreamingFlow
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.ActivityOverview
import id.buaja.sainggik.domain.repository.TransactionsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus

class GetActivityOverviewUseCase(
    private val transactionsRepository: TransactionsRepository,
) {
    operator fun invoke(
        startDate: String? = null,
        endDate: String? = null,
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Flow<Result<ActivityOverview>> {
        val currentMonthRange = DateTimeHelper.getMonthRange(referenceDate = referenceDate)
        val previousMonthRange = DateTimeHelper.getMonthRange(
            referenceDate = currentMonthRange.startDate.minus(
                value = 1,
                unit = DateTimeUnit.MONTH,
            ),
        )
        val queryStartDate = startDate?.takeIf { it.isNotBlank() } ?: currentMonthRange.startRaw
        val queryEndDate = endDate?.takeIf { it.isNotBlank() } ?: currentMonthRange.endRaw

        return executeWithResultStreamingFlow {
            combine(
                transactionsRepository.getTransactionsByDateRange(
                    startDate = queryStartDate,
                    endDate = queryEndDate,
                ),
                transactionsRepository.countAllTransactions(),
                transactionsRepository.countTransactionsByDateRange(
                    startDate = currentMonthRange.startRaw,
                    endDate = currentMonthRange.endRaw,
                ),
                transactionsRepository.countTransactionsByDateRange(
                    startDate = previousMonthRange.startRaw,
                    endDate = previousMonthRange.endRaw,
                ),
            ) { transactions, totalCount, currentMonthCount, previousMonthCount ->
                if ((totalCount == 0L) && transactions.isEmpty()) {
                    ActivityOverview.Empty(
                        referenceDate = referenceDate,
                    )
                } else {
                    val totalIncome = transactions
                        .filter { it.categoryType == TypeCategory.INCOME }
                        .sumOf { it.amount }
                    val totalExpense = transactions
                        .filter { it.categoryType == TypeCategory.EXPENSE }
                        .sumOf { it.amount }

                    ActivityOverview.Active(
                        referenceDate = referenceDate,
                        startDateRaw = queryStartDate,
                        endDateRaw = queryEndDate,
                        transactions = transactions,
                        totalIncome = totalIncome,
                        totalExpense = totalExpense,
                        currentMonthCount = currentMonthCount,
                        previousMonthCount = previousMonthCount,
                    )
                }
            }
        }
    }
}
