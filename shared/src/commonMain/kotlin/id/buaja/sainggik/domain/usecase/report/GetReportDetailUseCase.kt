package id.buaja.sainggik.domain.usecase.report

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.report.ReportCategoryItem
import id.buaja.sainggik.domain.model.report.ReportCycleDetail
import id.buaja.sainggik.domain.model.report.ReportInsight
import id.buaja.sainggik.domain.model.report.ReportPeakDay
import id.buaja.sainggik.domain.model.report.ReportWeeklyTrend
import id.buaja.sainggik.domain.model.transactions.TransactionDailySpending
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.budgets.formatBudgetPeriodLabel
import id.buaja.sainggik.domain.usecase.budgets.parseBudgetCycleYear
import kotlinx.coroutines.flow.first
import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil
import kotlin.math.ceil
import kotlin.math.roundToInt

class GetReportDetailUseCase(
    private val budgetsRepository: BudgetsRepository,
    private val transactionsRepository: TransactionsRepository,
) {
    suspend operator fun invoke(
        startDate: String,
        endDate: String,
        isActive: Boolean,
        compareStartDate: String? = null,
        compareEndDate: String? = null,
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Result<ReportCycleDetail> {
        return executeWithResult {
            val currentCategories = budgetsRepository.getBudgetSummaryByPeriod(
                startDate = startDate,
                endDate = endDate,
            ).deduplicated()

            val previousCategories = if (compareStartDate != null && compareEndDate != null) {
                budgetsRepository.getBudgetSummaryByPeriod(
                    startDate = compareStartDate,
                    endDate = compareEndDate,
                ).deduplicated()
            } else {
                emptyList()
            }

            val transactionSummary = transactionsRepository.getSummaryTransactionByDateRange(
                startDate = startDate,
                endDate = endDate,
            ).first()

            val dailySpending = transactionsRepository.getDailyTransactionSpendingByDateRange(
                startDate = startDate,
                endDate = endDate,
            ).first()

            val totalLimit = currentCategories.sumOf { it.budgetAmount }
            val totalSpent = currentCategories.sumOf { it.spentAmount }
            val totalRemaining = totalLimit - totalSpent
            val usedPercentage = if (totalLimit > 0.0) {
                ((totalSpent / totalLimit) * 100.0).roundToInt()
            } else {
                0
            }

            val previousTotalSpent = if (previousCategories.isNotEmpty()) {
                previousCategories.sumOf { it.spentAmount }
            } else {
                null
            }
            val previousCycleSpentDelta = previousTotalSpent?.let { totalSpent - it }

            val previousByCategory = previousCategories.associateBy { it.categoryId }

            val sortedCategories = currentCategories.sortedWith(
                compareByDescending<BudgetSummaryCategory> { it.spentAmount }
                    .thenByDescending { it.budgetAmount }
                    .thenBy { it.name }
            )

            val categoryItems = sortedCategories.map { category ->
                val sharePercent = if (totalSpent > 0.0) {
                    ((category.spentAmount / totalSpent) * 100.0).roundToInt()
                } else {
                    0
                }
                val previousCategory = previousByCategory[category.categoryId]
                val deltaPercent = previousCategory?.let {
                    calculateDeltaPercent(
                        currentAmount = category.spentAmount,
                        previousAmount = it.spentAmount,
                    )
                }

                ReportCategoryItem(
                    budgetId = category.budgetId,
                    categoryId = category.categoryId,
                    name = category.name,
                    iconResourceName = category.iconResourceName,
                    budgetAmount = category.budgetAmount,
                    spentAmount = category.spentAmount,
                    sharePercent = sharePercent,
                    deltaPercent = deltaPercent,
                    isOverLimit = category.spentAmount > category.budgetAmount,
                )
            }

            val cashflowSurplus = transactionSummary.totalIncome - totalSpent
            val insights = buildInsights(
                categories = sortedCategories,
                categoryItems = categoryItems,
                cashflowSurplus = cashflowSurplus,
            )

            val startLocalDate = DateTimeHelper.parseToLocalDateOrNull(
                date = startDate,
                format = DateTimeHelper.Formats.DATE,
            )
            val endLocalDate = DateTimeHelper.parseToLocalDateOrNull(
                date = endDate,
                format = DateTimeHelper.Formats.DATE,
            )

            val weeklyTrends = buildWeeklyTrends(
                startLocalDate = startLocalDate,
                dailySpending = dailySpending,
            )

            val peakSpendingDay = findPeakSpendingDay(
                startLocalDate = startLocalDate,
                dailySpending = dailySpending,
            )

            val averageDailySpending = calculateAverageDailySpending(
                startLocalDate = startLocalDate,
                endLocalDate = endLocalDate,
                isActive = isActive,
                referenceDate = referenceDate,
                totalExpense = dailySpending.sumOf { it.totalExpanses },
            )

            ReportCycleDetail(
                periodLabel = formatBudgetPeriodLabel(
                    rawStartDate = startDate,
                    rawEndDate = endDate,
                ),
                rawStartDate = startDate,
                rawEndDate = endDate,
                year = parseBudgetCycleYear(
                    rawStartDate = startDate,
                    rawEndDate = endDate,
                ),
                isActive = isActive,
                totalSpent = totalSpent,
                totalLimit = totalLimit,
                totalRemaining = totalRemaining,
                usedPercentage = usedPercentage,
                totalIncome = transactionSummary.totalIncome,
                previousCycleSpentDelta = previousCycleSpentDelta,
                insights = insights,
                categories = categoryItems,
                weeklyTrends = weeklyTrends,
                averageDailySpending = averageDailySpending,
                peakSpendingDay = peakSpendingDay,
            )
        }
    }

    private fun buildInsights(
        categories: List<BudgetSummaryCategory>,
        categoryItems: List<ReportCategoryItem>,
        cashflowSurplus: Double,
    ): List<ReportInsight> {
        if (categories.isEmpty()) return emptyList()

        val result = mutableListOf<ReportInsight>()
        val categoryItemById = categoryItems.associateBy { it.categoryId }

        val overBudgetCategories = categories
            .filter { it.spentAmount > it.budgetAmount }
            .sortedByDescending { it.spentAmount - it.budgetAmount }

        if (overBudgetCategories.isNotEmpty()) {
            val topOver = overBudgetCategories.first()
            val item = categoryItemById[topOver.categoryId]
            val suggestedLimit = roundUpToNearestHundredThousand(topOver.spentAmount)
            result += ReportInsight.OverBudget(
                categoryName = topOver.name,
                deltaPercent = item?.deltaPercent?.takeIf { it > 0 },
                sharePercent = item?.sharePercent ?: 0,
                spentAmount = topOver.spentAmount,
                suggestedLimit = suggestedLimit,
            )
        } else {
            val nearLimitCategories = categories
                .filter { it.progress >= it.warningThreshold }
                .sortedByDescending { it.progress }

            nearLimitCategories.firstOrNull()?.let { nearLimit ->
                result += ReportInsight.NearLimit(
                    categoryName = nearLimit.name,
                    progressPercent = nearLimit.progress,
                    spentAmount = nearLimit.spentAmount,
                    limitAmount = nearLimit.budgetAmount,
                )
            }
        }

        val safeCategories = categories.filter { it.spentAmount <= it.budgetAmount }
        if (safeCategories.isNotEmpty()) {
            result += ReportInsight.SafeCategories(
                safeCount = safeCategories.size,
                totalCount = categories.size,
                categoryNames = safeCategories.map { it.name },
                cashflowSurplus = cashflowSurplus,
            )
        }

        return result
    }

    private fun buildWeeklyTrends(
        startLocalDate: LocalDate?,
        dailySpending: List<TransactionDailySpending>,
    ): List<ReportWeeklyTrend> {
        val totals = DoubleArray(WEEK_COUNT)

        if (startLocalDate != null) {
            dailySpending.forEach { entry ->
                val entryDate = DateTimeHelper.parseToLocalDateOrNull(
                    date = entry.date,
                    format = DateTimeHelper.Formats.DATE,
                ) ?: return@forEach

                val dayOffset = startLocalDate.daysUntil(entryDate).coerceAtLeast(0)
                val weekIndex = (dayOffset / DAYS_PER_WEEK).coerceIn(0, WEEK_COUNT - 1)
                totals[weekIndex] += entry.totalExpanses
            }
        }

        val maxExpense = totals.maxOrNull() ?: 0.0
        val minPositive = totals.filter { it > 0.0 }.minOrNull()
        val peakIndex = if (maxExpense > 0.0) totals.indexOfFirst { it == maxExpense } else -1
        val lowestIndex = if (minPositive != null) {
            totals.indexOfLast { it == minPositive }
        } else {
            -1
        }

        return totals.mapIndexed { index, expense ->
            ReportWeeklyTrend(
                weekNumber = index + 1,
                totalExpense = expense,
                isPeak = index == peakIndex,
                isLowest = index == lowestIndex && index != peakIndex,
            )
        }
    }

    private fun findPeakSpendingDay(
        startLocalDate: LocalDate?,
        dailySpending: List<TransactionDailySpending>,
    ): ReportPeakDay? {
        val peakEntry = dailySpending
            .filter { it.totalExpanses > 0.0 }
            .maxByOrNull { it.totalExpanses }
            ?: return null

        val peakDate = DateTimeHelper.parseToLocalDateOrNull(
            date = peakEntry.date,
            format = DateTimeHelper.Formats.DATE,
        ) ?: return null

        val dayOffset = if (startLocalDate != null) {
            startLocalDate.daysUntil(peakDate).coerceAtLeast(0)
        } else {
            0
        }
        val weekNumber = (dayOffset / DAYS_PER_WEEK).coerceIn(0, WEEK_COUNT - 1) + 1

        return ReportPeakDay(
            dayOfWeekIndex = peakDate.dayOfWeek.ordinal,
            weekNumber = weekNumber,
            totalExpense = peakEntry.totalExpanses,
        )
    }

    private fun calculateAverageDailySpending(
        startLocalDate: LocalDate?,
        endLocalDate: LocalDate?,
        isActive: Boolean,
        referenceDate: LocalDate,
        totalExpense: Double,
    ): Double {
        if (totalExpense <= 0.0) return 0.0
        if (startLocalDate == null || endLocalDate == null) return totalExpense

        val effectiveEndDate = if (isActive && referenceDate < endLocalDate) {
            referenceDate
        } else {
            endLocalDate
        }
        val elapsedDays = (startLocalDate.daysUntil(effectiveEndDate) + 1).coerceAtLeast(1)
        return totalExpense / elapsedDays.toDouble()
    }

    private fun calculateDeltaPercent(
        currentAmount: Double,
        previousAmount: Double,
    ): Int {
        return when {
            previousAmount > 0.0 -> {
                (((currentAmount - previousAmount) / previousAmount) * 100.0).roundToInt()
            }

            currentAmount > 0.0 -> 100
            else -> 0
        }
    }

    private fun roundUpToNearestHundredThousand(amount: Double): Double {
        val step = 100_000.0
        return ceil(amount / step) * step
    }

    private fun List<BudgetSummaryCategory>.deduplicated(): List<BudgetSummaryCategory> {
        return groupBy { it.categoryId }
            .values
            .map { sameCategory -> sameCategory.maxBy { it.budgetId } }
    }

    private companion object {
        const val WEEK_COUNT = 4
        const val DAYS_PER_WEEK = 7
    }
}
