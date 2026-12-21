package id.buaja.sainggik.domain.model.budgets

import id.buaja.sainggik.core.datetime.CyclePeriod
import kotlinx.datetime.LocalDate

sealed interface LatestBudgetOverview {
    data class Empty(
        val activeCycle: CyclePeriod,
    ) : LatestBudgetOverview

    data class ExpiredCycle(
        val activeCycle: CyclePeriod,
        val referenceDate: LocalDate,
        val previousPeriodLabel: String,
        val previousTotalSpent: Double,
        val previousTotalRemaining: Double,
        val previousCategories: List<BudgetSummaryCategory>,
    ) : LatestBudgetOverview

    data class Active(
        val cyclePeriod: CyclePeriod,
        val nextResetDate: LocalDate,
        val totalLimit: Double,
        val totalSpent: Double,
        val totalRemaining: Double,
        val usedPercentage: Int,
        val warningCategoryCount: Int,
        val categories: List<BudgetSummaryCategory>,
    ) : LatestBudgetOverview
}
