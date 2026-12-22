package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.repository.BudgetsRepository

class SetBudgetsUseCase(
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(
        param: BudgetsParam,
    ): Result<Long> {
        return executeWithResult {
            val overlappingCategoryIds = budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = param.startDate,
                endDate = param.endDate,
            )
            check(param.categoryId !in overlappingCategoryIds) {
                "Budget already exists for category ${param.categoryId} in period ${param.startDate}..${param.endDate}"
            }

            budgetsRepository.setBudget(
                param = param,
            )
        }
    }
}
