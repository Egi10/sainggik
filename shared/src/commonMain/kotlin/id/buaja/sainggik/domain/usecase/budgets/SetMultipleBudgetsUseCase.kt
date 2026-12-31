package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.repository.BudgetsRepository

class SetMultipleBudgetsUseCase(
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(
        params: List<BudgetsParam>,
    ): Result<List<Long>> {
        return executeWithResult {
            check(params.isNotEmpty()) {
                "At least one budget is required"
            }

            val duplicateCategoryIds = params
                .groupingBy { it.categoryId }
                .eachCount()
                .filterValues { it > 1 }
                .keys
            check(duplicateCategoryIds.isEmpty()) {
                "Duplicate categories in batch budget request: $duplicateCategoryIds"
            }

            val periods = params.map { it.startDate to it.endDate }.distinct()
            periods.forEach { period ->
                val startDate = period.first
                val endDate = period.second
                val overlappingCategoryIds = budgetsRepository.getOverlappingBudgetCategoryIds(
                    startDate = startDate,
                    endDate = endDate,
                )
                val conflictingIds = params
                    .filter { it.startDate == startDate && it.endDate == endDate }
                    .map { it.categoryId }
                    .filter { it in overlappingCategoryIds }
                check(conflictingIds.isEmpty()) {
                    "Budget already exists for categories $conflictingIds in period $startDate..$endDate"
                }
            }

            params.map { param ->
                budgetsRepository.setBudget(param = param)
            }
        }
    }
}
