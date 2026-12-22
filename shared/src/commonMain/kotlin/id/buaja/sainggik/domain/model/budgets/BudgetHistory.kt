package id.buaja.sainggik.domain.model.budgets

data class BudgetPeriodRange(
    val startDate: String,
    val endDate: String,
)

data class ArchivedBudgetCycle(
    val rawStartDate: String,
    val rawEndDate: String,
    val totalLimit: Double,
    val totalSpent: Double,
)

data class BudgetHistoryArchive(
    val activePeriod: BudgetPeriodRange?,
    val cycles: List<BudgetHistoryCycleOption>,
)

data class BudgetHistoryCycleOption(
    val periodLabel: String,
    val shortMonthLabel: String,
    val rawStartDate: String,
    val rawEndDate: String,
    val year: Int,
    val totalSpent: Double,
    val totalLimit: Double,
    val totalRemaining: Double,
)

data class BudgetHistoryCycle(
    val periodLabel: String,
    val shortMonthLabel: String,
    val rawStartDate: String,
    val rawEndDate: String,
    val year: Int,
    val totalSpent: Double,
    val totalLimit: Double,
    val totalRemaining: Double,
    val overlimitCount: Int,
    val categories: List<BudgetSummaryCategory>,
    val comparison: BudgetCycleComparison?,
)

enum class BudgetComparisonSource {
    ACTIVE_CYCLE,
    PREVIOUS_CYCLE,
    NEXT_CYCLE,
}

data class BudgetCycleComparison(
    val referenceShortLabel: String,
    val primaryShortLabel: String,
    val source: BudgetComparisonSource,
    val overallDeltaPercent: Int,
    val items: List<BudgetCategoryComparison>,
)

data class BudgetCategoryComparison(
    val categoryId: Long,
    val name: String,
    val primarySpent: Double,
    val baselineSpent: Double,
    val deltaPercent: Int,
)
