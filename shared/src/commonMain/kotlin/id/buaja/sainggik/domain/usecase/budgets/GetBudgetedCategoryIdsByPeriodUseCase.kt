package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.repository.BudgetsRepository

class GetBudgetedCategoryIdsByPeriodUseCase(
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(
        startDate: String,
        endDate: String,
    ): Result<Set<Long>> {
        return executeWithResult {
            budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = startDate,
                endDate = endDate,
            )
        }
    }
}
