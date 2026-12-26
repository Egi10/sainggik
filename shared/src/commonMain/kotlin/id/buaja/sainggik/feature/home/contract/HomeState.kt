package id.buaja.sainggik.feature.home.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.domain.model.category.TypeCategory

@Stable
sealed interface HomeState {
    @Immutable
    data object Loading : HomeState

    @Immutable
    data class Empty(
        val monthYearLabel: String,
    ) : HomeState

    @Immutable
    data class Active(
        val monthYearLabel: String,
        val remainingBalance: Double,
        val totalIncome: Double,
        val totalExpense: Double,
        val balanceStatus: BalanceStatus,
        val isBalanceHidden: Boolean = false,
        val dailySpending: DailySpendingSummary,
        val budgetAlert: BudgetAlert? = null,
        val isBudgetAlertDismissed: Boolean = false,
        val budgetSection: BudgetSection,
        val transactionFilter: TransactionFilter = TransactionFilter.ALL,
        val allRecentTransactions: List<RecentTransactionItem> = emptyList(),
        val expiredBudgetPrompt: ExpiredBudgetPrompt? = null,
        val isExpiredBudgetPromptDismissed: Boolean = false,
        val isCopyingPreviousBudget: Boolean = false,
    ) : HomeState {
        val filteredTransactions: List<RecentTransactionItem>
            get() = when (transactionFilter) {
                TransactionFilter.ALL -> allRecentTransactions
                TransactionFilter.EXPENSE -> allRecentTransactions.filter { it.type == TypeCategory.EXPENSE }
                TransactionFilter.INCOME -> allRecentTransactions.filter { it.type == TypeCategory.INCOME }
            }.take(MAX_RECENT_TRANSACTIONS)

        val shouldShowBudgetAlert: Boolean
            get() = budgetAlert != null && !isBudgetAlertDismissed

        val shouldShowExpiredBudgetSheet: Boolean
            get() = expiredBudgetPrompt != null && !isExpiredBudgetPromptDismissed

        private companion object {
            const val MAX_RECENT_TRANSACTIONS = 5
        }
    }

    @Immutable
    data class Error(
        val monthYearLabel: String,
        val message: String,
    ) : HomeState

    enum class BalanceStatus {
        SAFE,
        WARNING,
        DEFICIT,
    }

    enum class TransactionFilter {
        ALL,
        EXPENSE,
        INCOME,
    }

    @Immutable
    data class DailySpendingSummary(
        val totalLast7Days: Double,
        val averageDaily: Double,
        val yesterdaySpending: Double,
        val todaySpending: Double,
        val days: List<DailyBarEntry>,
    ) {
        val todayDelta: Double
            get() = todaySpending - yesterdaySpending

        val isTodayHigher: Boolean
            get() = todaySpending > yesterdaySpending

        val todayMultiplier: Int?
            get() = if (yesterdaySpending > 0.0 && todaySpending > yesterdaySpending) {
                val ratio = todaySpending / yesterdaySpending
                if (ratio >= 1.95) ratio.toInt().coerceAtLeast(2) else null
            } else {
                null
            }

        val todayIncreasePercent: Int?
            get() = if (yesterdaySpending > 0.0 && todaySpending > yesterdaySpending) {
                (((todaySpending - yesterdaySpending) / yesterdaySpending) * 100.0).toInt()
            } else {
                null
            }
    }

    @Immutable
    data class DailyBarEntry(
        val dateIso: String,
        val dayOfWeekIndex: Int,
        val amount: Double,
        val isYesterday: Boolean,
        val isToday: Boolean,
    )

    @Immutable
    data class BudgetAlert(
        val categoryName: String,
        val usedPercentage: Int,
    )

    @Immutable
    sealed interface BudgetSection {
        @Immutable
        data object None : BudgetSection

        @Immutable
        data class Comparison(
            val primaryShortLabel: String,
            val referenceShortLabel: String,
            val primaryTotalSpent: Double,
            val baselineTotalSpent: Double,
            val overallDeltaPercent: Int,
            val items: List<ComparisonItem>,
        ) : BudgetSection {
            val isIncreased: Boolean
                get() = overallDeltaPercent > 0
        }

        @Immutable
        data class FirstCycle(
            val periodLabel: String,
            val totalSpent: Double,
            val totalLimit: Double,
            val usedPercentage: Int,
            val topCategory: FirstCycleCategory?,
        ) : BudgetSection
    }

    @Immutable
    data class ComparisonItem(
        val categoryId: Long,
        val name: String,
        val iconResourceName: String?,
        val primarySpent: Double,
        val baselineSpent: Double,
        val deltaPercent: Int,
    ) {
        val isIncreased: Boolean
            get() = deltaPercent > 0
    }

    @Immutable
    data class FirstCycleCategory(
        val name: String,
        val iconResourceName: String?,
        val spentAmount: Double,
        val budgetAmount: Double,
        val remainingAmount: Double,
        val progress: Int,
    ) {
        val isExceeded: Boolean
            get() = spentAmount > budgetAmount
    }

    @Immutable
    data class ExpiredBudgetPrompt(
        val previousPeriodLabel: String,
        val activePeriodLabel: String,
        val previousTotalSpent: Double,
        val previousTotalLimit: Double,
        val previousCategoryCount: Int,
    )

    @Immutable
    data class RecentTransactionItem(
        val id: Long,
        val title: String,
        val categoryName: String,
        val iconResourceName: String?,
        val type: TypeCategory,
        val amount: Double,
        val dateIso: String,
        val formattedDate: String,
        val isToday: Boolean,
        val isYesterday: Boolean,
    )
}
