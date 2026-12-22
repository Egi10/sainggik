package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.budgets.BudgetCategoryComparison
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.domain.model.budgets.BudgetCycleComparison
import id.buaja.sainggik.domain.model.budgets.BudgetHistoryCycle
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.repository.BudgetsRepository
import kotlin.math.abs
import kotlin.math.roundToInt

class GetBudgetHistoryUseCase(
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(
        startDate: String,
        endDate: String,
        compareStartDate: String? = null,
        compareEndDate: String? = null,
        comparisonSource: BudgetComparisonSource? = null,
    ): Result<BudgetHistoryCycle> {
        return executeWithResult {
            val currentCategories = budgetsRepository.getBudgetSummaryByPeriod(
                startDate = startDate,
                endDate = endDate,
            ).deduplicatedAndSorted()

            val totalSpent = currentCategories.sumOf { it.spentAmount }
            val totalLimit = currentCategories.sumOf { it.budgetAmount }
            val totalRemaining = totalLimit - totalSpent
            val overlimitCount = currentCategories.count { it.spentAmount > it.budgetAmount }
            val currentShortLabel = formatBudgetShortMonthLabel(
                rawStartDate = startDate,
                rawEndDate = endDate,
            )

            val comparison = if (
                compareStartDate != null &&
                compareEndDate != null &&
                comparisonSource != null
            ) {
                val comparisonCategories = budgetsRepository.getBudgetSummaryByPeriod(
                    startDate = compareStartDate,
                    endDate = compareEndDate,
                ).deduplicatedAndSorted()

                if (comparisonCategories.isEmpty()) {
                    null
                } else {
                    val comparisonShortLabel = formatBudgetShortMonthLabel(
                        rawStartDate = compareStartDate,
                        rawEndDate = compareEndDate,
                    )
                    buildComparison(
                        currentShortLabel = currentShortLabel,
                        currentCategories = currentCategories,
                        comparisonShortLabel = comparisonShortLabel,
                        comparisonCategories = comparisonCategories,
                        source = comparisonSource,
                    )
                }
            } else {
                null
            }

            BudgetHistoryCycle(
                periodLabel = formatBudgetPeriodLabel(
                    rawStartDate = startDate,
                    rawEndDate = endDate,
                ),
                shortMonthLabel = currentShortLabel,
                rawStartDate = startDate,
                rawEndDate = endDate,
                year = parseBudgetCycleYear(
                    rawStartDate = startDate,
                    rawEndDate = endDate,
                ),
                totalSpent = totalSpent,
                totalLimit = totalLimit,
                totalRemaining = totalRemaining,
                overlimitCount = overlimitCount,
                categories = currentCategories,
                comparison = comparison,
            )
        }
    }

    private fun buildComparison(
        currentShortLabel: String,
        currentCategories: List<BudgetSummaryCategory>,
        comparisonShortLabel: String,
        comparisonCategories: List<BudgetSummaryCategory>,
        source: BudgetComparisonSource,
    ): BudgetCycleComparison {
        return when (source) {
            BudgetComparisonSource.ACTIVE_CYCLE,
            BudgetComparisonSource.NEXT_CYCLE,
                -> {
                createComparison(
                    referenceShortLabel = comparisonShortLabel,
                    primaryShortLabel = comparisonShortLabel,
                    source = source,
                    primaryCategories = comparisonCategories,
                    baselineCategories = currentCategories,
                )
            }

            BudgetComparisonSource.PREVIOUS_CYCLE -> {
                createComparison(
                    referenceShortLabel = comparisonShortLabel,
                    primaryShortLabel = currentShortLabel,
                    source = source,
                    primaryCategories = currentCategories,
                    baselineCategories = comparisonCategories,
                )
            }
        }
    }

    private fun createComparison(
        referenceShortLabel: String,
        primaryShortLabel: String,
        source: BudgetComparisonSource,
        primaryCategories: List<BudgetSummaryCategory>,
        baselineCategories: List<BudgetSummaryCategory>,
    ): BudgetCycleComparison {
        val baselineByCategory = baselineCategories.associateBy { it.categoryId }

        val items = primaryCategories.mapNotNull { primaryCategory ->
            val baselineCategory = baselineByCategory[primaryCategory.categoryId]
                ?: return@mapNotNull null
            val deltaPercent = calculateDeltaPercent(
                primaryAmount = primaryCategory.spentAmount,
                baselineAmount = baselineCategory.spentAmount,
            )

            BudgetCategoryComparison(
                categoryId = primaryCategory.categoryId,
                name = primaryCategory.name,
                primarySpent = primaryCategory.spentAmount,
                baselineSpent = baselineCategory.spentAmount,
                deltaPercent = deltaPercent,
            )
        }.sortedWith(
            compareByDescending<BudgetCategoryComparison> { abs(it.deltaPercent) }
                .thenByDescending { it.primarySpent }
                .thenBy { it.name }
        )

        val primaryTotalSpent = primaryCategories.sumOf { it.spentAmount }
        val baselineTotalSpent = baselineCategories.sumOf { it.spentAmount }
        val overallDeltaPercent = calculateDeltaPercent(
            primaryAmount = primaryTotalSpent,
            baselineAmount = baselineTotalSpent,
        )

        return BudgetCycleComparison(
            referenceShortLabel = referenceShortLabel,
            primaryShortLabel = primaryShortLabel,
            source = source,
            overallDeltaPercent = overallDeltaPercent,
            items = items,
        )
    }

    private fun calculateDeltaPercent(
        primaryAmount: Double,
        baselineAmount: Double,
    ): Int {
        return when {
            baselineAmount > 0.0 -> {
                (((primaryAmount - baselineAmount) / baselineAmount) * 100.0).roundToInt()
            }

            primaryAmount > 0.0 -> 100
            else -> 0
        }
    }

    private fun List<BudgetSummaryCategory>.deduplicatedAndSorted(): List<BudgetSummaryCategory> {
        return groupBy { it.categoryId }
            .values
            .map { sameCategoryBudgets ->
                sameCategoryBudgets.maxBy { it.budgetId }
            }
            .sortedWith(
                compareByDescending<BudgetSummaryCategory> { it.spentAmount > it.budgetAmount }
                    .thenByDescending { it.spentAmount }
                    .thenBy { it.name }
            )
    }
}
