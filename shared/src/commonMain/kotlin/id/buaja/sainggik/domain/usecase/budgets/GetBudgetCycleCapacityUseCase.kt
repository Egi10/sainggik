package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResultStreamingFlow
import id.buaja.sainggik.domain.model.budgets.BudgetCycleCapacity
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetBudgetCycleCapacityUseCase(
    private val transactionsRepository: TransactionsRepository,
    private val budgetsRepository: BudgetsRepository,
) {
    operator fun invoke(
        startDate: String,
        endDate: String,
        excludeBudgetId: Long? = null,
    ): Flow<Result<BudgetCycleCapacity>> {
        return executeWithResultStreamingFlow {
            combine(
                transactionsRepository.getSummaryTransactionByDateRange(
                    startDate = startDate,
                    endDate = endDate,
                ),
                budgetsRepository.getOverlappingBudgetsByPeriod(
                    startDate = startDate,
                    endDate = endDate,
                ),
            ) { summary, overlappingBudgets ->
                val otherAllocations = if (excludeBudgetId == null) {
                    overlappingBudgets
                } else {
                    overlappingBudgets.filterNot { it.budgetId == excludeBudgetId }
                }
                BudgetCycleCapacity(
                    totalIncome = summary.totalIncome,
                    otherAllocations = otherAllocations,
                )
            }
        }
    }
}
