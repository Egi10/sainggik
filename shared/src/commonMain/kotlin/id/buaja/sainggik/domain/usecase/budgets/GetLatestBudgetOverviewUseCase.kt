package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.datetime.CyclePeriod
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResultStreamingFlow
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryGroup
import id.buaja.sainggik.domain.model.budgets.LatestBudgetOverview
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.plus
import kotlin.math.roundToInt

class GetLatestBudgetOverviewUseCase(
    private val budgetsRepository: BudgetsRepository,
    private val configurationRepository: ConfigurationRepository,
) {
    operator fun invoke(
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Flow<Result<LatestBudgetOverview>> {
        return executeWithResultStreamingFlow {
            flow {
                val payday = configurationRepository.getPayday()
                val activeCycle = DateTimeHelper.getActiveCyclePeriod(
                    payday = payday,
                    referenceDate = referenceDate,
                )

                emitAll(
                    budgetsRepository.getBudgetSummaries()
                        .map { groups ->
                            buildOverview(
                                groups = groups,
                                activeCycle = activeCycle,
                                referenceDate = referenceDate,
                            )
                        }
                )
            }
        }
    }

    private fun buildOverview(
        groups: List<BudgetSummaryGroup>,
        activeCycle: CyclePeriod,
        referenceDate: LocalDate,
    ): LatestBudgetOverview {
        if (groups.isEmpty()) {
            return LatestBudgetOverview.Empty(
                activeCycle = activeCycle,
            )
        }

        val sortedGroups = groups.sortedWith(
            compareByDescending<BudgetSummaryGroup> { it.rawEndDate }
                .thenByDescending { it.rawStartDate }
        )

        val activeStartStr = DateTimeHelper.formatDate(
            date = activeCycle.startDate,
            outputFormat = DateTimeHelper.Formats.DATE,
        )
        val activeEndStr = DateTimeHelper.formatDate(
            date = activeCycle.endDate,
            outputFormat = DateTimeHelper.Formats.DATE,
        )
        val referenceDateStr = DateTimeHelper.formatDate(
            date = referenceDate,
            outputFormat = DateTimeHelper.Formats.DATE,
        )

        val activeGroup = sortedGroups.firstOrNull { group ->
            group.rawStartDate == activeStartStr && group.rawEndDate == activeEndStr
        } ?: sortedGroups.firstOrNull { group ->
            group.rawEndDate.isNotEmpty() && group.rawEndDate >= referenceDateStr
        }

        if (activeGroup == null) {
            val previousGroup = sortedGroups.first()
            val previousCategories = previousGroup.deduplicatedCategories()
            val previousTotalLimit = previousCategories.sumOf { it.budgetAmount }
            val previousTotalSpent = previousCategories.sumOf { it.spentAmount }
            val previousTotalRemaining = previousTotalLimit - previousTotalSpent

            return LatestBudgetOverview.ExpiredCycle(
                activeCycle = activeCycle,
                referenceDate = referenceDate,
                previousPeriodLabel = "${previousGroup.startDate} – ${previousGroup.endDate}",
                previousTotalSpent = previousTotalSpent,
                previousTotalRemaining = previousTotalRemaining,
                previousCategories = previousCategories,
            )
        }

        val displayCycle = activeGroup.toCyclePeriodOrNull() ?: activeCycle
        val nextResetDate = displayCycle.endDate.plus(
            value = 1,
            unit = DateTimeUnit.DAY,
        )
        val categories = activeGroup.deduplicatedCategories()

        val totalLimit = categories.sumOf { it.budgetAmount }
        val totalSpent = categories.sumOf { it.spentAmount }
        val totalRemaining = totalLimit - totalSpent
        val usedPercentage = if (totalLimit > 0.0) {
            ((totalSpent / totalLimit) * 100.0).roundToInt()
        } else {
            0
        }
        val warningCategoryCount = categories.count {
            it.progress >= WARNING_THRESHOLD_PERCENT
        }

        return LatestBudgetOverview.Active(
            cyclePeriod = displayCycle,
            nextResetDate = nextResetDate,
            totalLimit = totalLimit,
            totalSpent = totalSpent,
            totalRemaining = totalRemaining,
            usedPercentage = usedPercentage,
            warningCategoryCount = warningCategoryCount,
            categories = categories,
        )
    }

    private fun BudgetSummaryGroup.deduplicatedCategories(): List<BudgetSummaryCategory> {
        return categories
            .groupBy { it.categoryId }
            .values
            .map { sameCategoryBudgets ->
                sameCategoryBudgets.maxBy { it.budgetId }
            }
            .sortedWith(
                compareByDescending<BudgetSummaryCategory> { it.progress }
                    .thenByDescending { it.spentAmount }
                    .thenBy { it.name }
            )
    }

    private fun BudgetSummaryGroup.toCyclePeriodOrNull(): CyclePeriod? {
        if (rawStartDate.isBlank() || rawEndDate.isBlank()) return null

        return runCatching {
            CyclePeriod(
                startDate = DateTimeHelper.parseToLocalDate(
                    date = rawStartDate,
                    format = DateTimeHelper.Formats.DATE,
                ),
                endDate = DateTimeHelper.parseToLocalDate(
                    date = rawEndDate,
                    format = DateTimeHelper.Formats.DATE,
                ),
            )
        }.getOrNull()
    }

    companion object {
        const val WARNING_THRESHOLD_PERCENT = 80
    }
}
