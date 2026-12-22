package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryGroup
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.coroutines.flow.first
import kotlinx.datetime.LocalDate

class CopyBudgetsToCycleUseCase(
    private val budgetsRepository: BudgetsRepository,
    private val configurationRepository: ConfigurationRepository,
) {
    suspend operator fun invoke(
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Result<Unit> {
        return executeWithResult {
            val payday = configurationRepository.getPayday()
            val targetCycle = DateTimeHelper.getActiveCyclePeriod(
                payday = payday,
                referenceDate = referenceDate,
            )

            val startDate = DateTimeHelper.formatDate(
                date = targetCycle.startDate,
                outputFormat = DateTimeHelper.Formats.DATE,
            )
            val endDate = DateTimeHelper.formatDate(
                date = targetCycle.endDate,
                outputFormat = DateTimeHelper.Formats.DATE,
            )

            val latestGroup = budgetsRepository.getBudgetSummaries()
                .first()
                .sortedWith(
                    compareByDescending<BudgetSummaryGroup> { it.rawEndDate }
                        .thenByDescending { it.rawStartDate }
                )
                .firstOrNull()
                ?: return@executeWithResult

            if (latestGroup.rawStartDate == startDate && latestGroup.rawEndDate == endDate) {
                return@executeWithResult
            }

            val categoriesToCopy = latestGroup.categories
                .groupBy { it.categoryId }
                .values
                .map { sameCategoryBudgets ->
                    sameCategoryBudgets.maxBy { it.budgetId }
                }

            categoriesToCopy.forEach { category ->
                budgetsRepository.setBudget(
                    param = BudgetsParam(
                        categoryId = category.categoryId,
                        startDate = startDate,
                        endDate = endDate,
                        amountLimit = category.budgetAmount,
                        warningThreshold = category.warningThreshold,
                    ),
                )
            }
        }
    }
}
