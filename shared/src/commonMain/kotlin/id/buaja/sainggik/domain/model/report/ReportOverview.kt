package id.buaja.sainggik.domain.model.report

data class ReportArchive(
    val cycles: List<ReportCycleOption>,
)

data class ReportCycleOption(
    val periodLabel: String,
    val shortMonthLabel: String,
    val rawStartDate: String,
    val rawEndDate: String,
    val year: Int,
    val totalSpent: Double,
    val totalLimit: Double,
    val totalRemaining: Double,
    val isActive: Boolean,
)

data class ReportCycleDetail(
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
    val insights: List<ReportInsight>,
    val categories: List<ReportCategoryItem>,
    val weeklyTrends: List<ReportWeeklyTrend>,
    val averageDailySpending: Double,
    val peakSpendingDay: ReportPeakDay?,
)

sealed interface ReportInsight {
    data class OverBudget(
        val categoryName: String,
        val deltaPercent: Int?,
        val sharePercent: Int,
        val spentAmount: Double,
        val suggestedLimit: Double,
    ) : ReportInsight

    data class NearLimit(
        val categoryName: String,
        val progressPercent: Int,
        val spentAmount: Double,
        val limitAmount: Double,
    ) : ReportInsight

    data class SafeCategories(
        val safeCount: Int,
        val totalCount: Int,
        val categoryNames: List<String>,
        val cashflowSurplus: Double,
    ) : ReportInsight
}

data class ReportCategoryItem(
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

data class ReportWeeklyTrend(
    val weekNumber: Int,
    val totalExpense: Double,
    val isPeak: Boolean,
    val isLowest: Boolean,
)

data class ReportPeakDay(
    val dayOfWeekIndex: Int,
    val weekNumber: Int,
    val totalExpense: Double,
)
