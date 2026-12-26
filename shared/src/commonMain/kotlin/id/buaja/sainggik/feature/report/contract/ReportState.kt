package id.buaja.sainggik.feature.report.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.domain.model.report.ReportCategoryItem
import id.buaja.sainggik.domain.model.report.ReportCycleDetail
import id.buaja.sainggik.domain.model.report.ReportCycleOption
import id.buaja.sainggik.domain.model.report.ReportInsight
import id.buaja.sainggik.domain.model.report.ReportPeakDay
import id.buaja.sainggik.domain.model.report.ReportWeeklyTrend

@Stable
sealed interface ReportState {
    @Immutable
    data object Loading : ReportState

    @Immutable
    data object Empty : ReportState

    @Immutable
    data class Content(
        val cycles: List<CycleOption>,
        val selectedIndex: Int = 0,
        val detail: CycleDetail,
        val pickerYears: List<Int> = emptyList(),
        val selectedPickerYear: Int? = null,
        val pickerCycles: List<CycleOption> = cycles,
    ) : ReportState {
        val selectedCycleOption: CycleOption
            get() = cycles[selectedIndex.coerceIn(0, cycles.lastIndex)]

        @Immutable
        data class CycleOption(
            val periodLabel: String,
            val shortMonthLabel: String,
            val rawStartDate: String,
            val rawEndDate: String,
            val year: Int,
            val totalSpent: Double,
            val totalLimit: Double,
            val totalRemaining: Double,
            val isActive: Boolean,
        ) {
            val id: String
                get() = "${rawStartDate}_$rawEndDate"

            val isOverLimit: Boolean
                get() = totalRemaining < 0.0
        }

        @Immutable
        data class CycleDetail(
            val periodLabel: String,
            val rawStartDate: String,
            val rawEndDate: String,
            val year: Int,
            val isActive: Boolean,
            val totalSpent: Double,
            val totalLimit: Double,
            val totalRemaining: Double,
            val usedPercentage: Int,
            val totalIncome: Double,
            val previousCycleSpentDelta: Double?,
            val insights: List<Insight>,
            val categories: List<CategoryItem>,
            val weeklyTrends: List<WeeklyTrend>,
            val averageDailySpending: Double,
            val peakSpendingDay: PeakDay?,
        ) {
            val isOverLimit: Boolean
                get() = totalRemaining < 0.0

            val isSurplus: Boolean
                get() = totalIncome >= totalSpent
        }

        @Immutable
        sealed interface Insight {
            @Immutable
            data class OverBudget(
                val categoryName: String,
                val deltaPercent: Int?,
                val sharePercent: Int,
                val spentAmount: Double,
                val suggestedLimit: Double,
            ) : Insight

            @Immutable
            data class NearLimit(
                val categoryName: String,
                val progressPercent: Int,
                val spentAmount: Double,
                val limitAmount: Double,
            ) : Insight

            @Immutable
            data class SafeCategories(
                val safeCount: Int,
                val totalCount: Int,
                val categoryNames: List<String>,
                val cashflowSurplus: Double,
            ) : Insight
        }

        @Immutable
        data class CategoryItem(
            val budgetId: Long,
            val categoryId: Long,
            val name: String,
            val iconResourceName: String?,
            val budgetAmount: Double,
            val spentAmount: Double,
            val sharePercent: Int,
            val deltaPercent: Int?,
            val isOverLimit: Boolean,
        )

        @Immutable
        data class WeeklyTrend(
            val weekNumber: Int,
            val totalExpense: Double,
            val isPeak: Boolean,
            val isLowest: Boolean,
        )

        @Immutable
        data class PeakDay(
            val dayOfWeekIndex: Int,
            val weekNumber: Int,
            val totalExpense: Double,
        )
    }

    @Immutable
    data class Error(
        val message: String,
    ) : ReportState
}

internal fun ReportCycleOption.toUiCycleOption(): ReportState.Content.CycleOption {
    return ReportState.Content.CycleOption(
        periodLabel = periodLabel,
        shortMonthLabel = shortMonthLabel,
        rawStartDate = rawStartDate,
        rawEndDate = rawEndDate,
        year = year,
        totalSpent = totalSpent,
        totalLimit = totalLimit,
        totalRemaining = totalRemaining,
        isActive = isActive,
    )
}

internal fun ReportCycleDetail.toUiCycleDetail(): ReportState.Content.CycleDetail {
    return ReportState.Content.CycleDetail(
        periodLabel = periodLabel,
        rawStartDate = rawStartDate,
        rawEndDate = rawEndDate,
        year = year,
        isActive = isActive,
        totalSpent = totalSpent,
        totalLimit = totalLimit,
        totalRemaining = totalRemaining,
        usedPercentage = usedPercentage,
        totalIncome = totalIncome,
        previousCycleSpentDelta = previousCycleSpentDelta,
        insights = insights.map { it.toUiInsight() },
        categories = categories.map { it.toUiCategoryItem() },
        weeklyTrends = weeklyTrends.map { it.toUiWeeklyTrend() },
        averageDailySpending = averageDailySpending,
        peakSpendingDay = peakSpendingDay?.toUiPeakDay(),
    )
}

private fun ReportInsight.toUiInsight(): ReportState.Content.Insight {
    return when (this) {
        is ReportInsight.OverBudget -> ReportState.Content.Insight.OverBudget(
            categoryName = categoryName,
            deltaPercent = deltaPercent,
            sharePercent = sharePercent,
            spentAmount = spentAmount,
            suggestedLimit = suggestedLimit,
        )

        is ReportInsight.NearLimit -> ReportState.Content.Insight.NearLimit(
            categoryName = categoryName,
            progressPercent = progressPercent,
            spentAmount = spentAmount,
            limitAmount = limitAmount,
        )

        is ReportInsight.SafeCategories -> ReportState.Content.Insight.SafeCategories(
            safeCount = safeCount,
            totalCount = totalCount,
            categoryNames = categoryNames,
            cashflowSurplus = cashflowSurplus,
        )
    }
}

private fun ReportCategoryItem.toUiCategoryItem(): ReportState.Content.CategoryItem {
    return ReportState.Content.CategoryItem(
        budgetId = budgetId,
        categoryId = categoryId,
        name = name,
        iconResourceName = iconResourceName,
        budgetAmount = budgetAmount,
        spentAmount = spentAmount,
        sharePercent = sharePercent,
        deltaPercent = deltaPercent,
        isOverLimit = isOverLimit,
    )
}

private fun ReportWeeklyTrend.toUiWeeklyTrend(): ReportState.Content.WeeklyTrend {
    return ReportState.Content.WeeklyTrend(
        weekNumber = weekNumber,
        totalExpense = totalExpense,
        isPeak = isPeak,
        isLowest = isLowest,
    )
}

private fun ReportPeakDay.toUiPeakDay(): ReportState.Content.PeakDay {
    return ReportState.Content.PeakDay(
        dayOfWeekIndex = dayOfWeekIndex,
        weekNumber = weekNumber,
        totalExpense = totalExpense,
    )
}
