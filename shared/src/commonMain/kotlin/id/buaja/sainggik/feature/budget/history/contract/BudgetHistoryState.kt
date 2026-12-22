package id.buaja.sainggik.feature.budget.history.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.domain.model.budgets.BudgetCycleComparison
import id.buaja.sainggik.domain.model.budgets.BudgetHistoryCycle
import id.buaja.sainggik.domain.model.budgets.BudgetHistoryCycleOption

@Stable
sealed interface BudgetHistoryState {
    @Immutable
    data object Loading : BudgetHistoryState

    @Immutable
    data object Empty : BudgetHistoryState

    @Immutable
    data class Content(
        val cycles: List<CycleOption>,
        val selectedIndex: Int = 0,
        val selectedCycle: Cycle,
        val activePeriod: PeriodRange? = null,
        val pickerYears: List<Int> = emptyList(),
        val selectedPickerYear: Int? = null,
        val pickerCycles: List<CycleOption> = cycles,
    ) : BudgetHistoryState {
        val selectedCycleOption: CycleOption
            get() = cycles[selectedIndex.coerceIn(0, cycles.lastIndex)]

        val canGoPrevious: Boolean
            get() = selectedIndex < cycles.lastIndex

        val canGoNext: Boolean
            get() = selectedIndex > 0

        @Immutable
        data class PeriodRange(
            val startDate: String,
            val endDate: String,
        )

        @Immutable
        data class CycleOption(
            val periodLabel: String,
            val rawStartDate: String,
            val rawEndDate: String,
            val year: Int = 0,
            val totalSpent: Double,
            val totalLimit: Double,
            val totalRemaining: Double,
        ) {
            val id: String
                get() = "${rawStartDate}_$rawEndDate"

            val isOverLimit: Boolean
                get() = totalRemaining < 0.0
        }

        @Immutable
        data class Cycle(
            val periodLabel: String,
            val shortMonthLabel: String,
            val rawStartDate: String,
            val rawEndDate: String,
            val year: Int = 0,
            val totalSpent: Double,
            val totalLimit: Double,
            val totalRemaining: Double,
            val overlimitCount: Int,
            val categories: List<Category>,
            val comparison: Comparison?,
        ) {
            val id: String
                get() = "${rawStartDate}_$rawEndDate"

            val isOverLimit: Boolean
                get() = totalRemaining < 0.0
        }

        @Immutable
        data class Comparison(
            val referenceShortLabel: String,
            val primaryShortLabel: String,
            val source: BudgetComparisonSource,
            val overallDeltaPercent: Int,
            val items: List<ComparisonItem>,
        ) {
            val isIncreased: Boolean
                get() = overallDeltaPercent > 0
        }

        @Immutable
        data class ComparisonItem(
            val categoryId: Long,
            val name: String,
            val primarySpent: Double,
            val baselineSpent: Double,
            val deltaPercent: Int,
        ) {
            val isIncreased: Boolean
                get() = deltaPercent > 0
        }

        @Immutable
        data class Category(
            val budgetId: Long,
            val categoryId: Long,
            val name: String,
            val iconResourceName: String?,
            val budgetAmount: Double,
            val spentAmount: Double,
            val progress: Int,
        ) {
            val isOverLimit: Boolean
                get() = spentAmount > budgetAmount

            val overLimitPercent: Int
                get() = (progress - 100).coerceAtLeast(1)
        }
    }

    @Immutable
    data class Error(
        val message: String,
    ) : BudgetHistoryState
}

internal fun BudgetHistoryCycleOption.toUiCycleOption(): BudgetHistoryState.Content.CycleOption {
    return BudgetHistoryState.Content.CycleOption(
        periodLabel = periodLabel,
        rawStartDate = rawStartDate,
        rawEndDate = rawEndDate,
        year = year,
        totalSpent = totalSpent,
        totalLimit = totalLimit,
        totalRemaining = totalRemaining,
    )
}

internal fun BudgetHistoryCycle.toUiCycle(): BudgetHistoryState.Content.Cycle {
    return BudgetHistoryState.Content.Cycle(
        periodLabel = periodLabel,
        shortMonthLabel = shortMonthLabel,
        rawStartDate = rawStartDate,
        rawEndDate = rawEndDate,
        year = year,
        totalSpent = totalSpent,
        totalLimit = totalLimit,
        totalRemaining = totalRemaining,
        overlimitCount = overlimitCount,
        categories = categories.map { category ->
            BudgetHistoryState.Content.Category(
                budgetId = category.budgetId,
                categoryId = category.categoryId,
                name = category.name,
                iconResourceName = category.iconResourceName,
                budgetAmount = category.budgetAmount,
                spentAmount = category.spentAmount,
                progress = category.progress,
            )
        },
        comparison = comparison?.toUiComparison(),
    )
}

private fun BudgetCycleComparison.toUiComparison(): BudgetHistoryState.Content.Comparison {
    return BudgetHistoryState.Content.Comparison(
        referenceShortLabel = referenceShortLabel,
        primaryShortLabel = primaryShortLabel,
        source = source,
        overallDeltaPercent = overallDeltaPercent,
        items = items.map { item ->
            BudgetHistoryState.Content.ComparisonItem(
                categoryId = item.categoryId,
                name = item.name,
                primarySpent = item.primarySpent,
                baselineSpent = item.baselineSpent,
                deltaPercent = item.deltaPercent,
            )
        },
    )
}
