package id.buaja.sainggik.feature.budget.main.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

@Stable
sealed interface BudgetState {
    @Immutable
    data object Loading : BudgetState

    @Immutable
    data object Empty : BudgetState

    @Immutable
    data class ExpiredCycle(
        val periodLabel: String,
        val previousPeriodLabel: String,
        val todayLabel: String,
        val previousTotalSpent: Double,
        val previousTotalRemaining: Double,
        val isCopying: Boolean = false,
    ) : BudgetState

    @Immutable
    data class Active(
        val periodLabel: String,
        val shortPeriodLabel: String,
        val nextResetDateLabel: String,
        val totalLimit: Double,
        val totalSpent: Double,
        val totalRemaining: Double,
        val usedPercentage: Int,
        val warningCategoryCount: Int,
        val isWarningDismissed: Boolean = false,
        val selectedFilter: Filter = Filter.ALL,
        val categories: List<Category> = emptyList(),
    ) : BudgetState {
        val filteredCategories: List<Category>
            get() = when (selectedFilter) {
                Filter.ALL -> categories
                Filter.NEAR_LIMIT -> categories.filter { item ->
                    (item.status == Category.Status.WARNING) || (item.status == Category.Status.EXCEEDED)
                }
                Filter.SAFE -> categories.filter { item ->
                    item.status == Category.Status.SAFE
                }
            }

        val shouldShowWarningBanner: Boolean
            get() = warningCategoryCount > 0 && !isWarningDismissed

        enum class Filter {
            ALL,
            NEAR_LIMIT,
            SAFE,
        }

        @Immutable
        data class Category(
            val budgetId: Long,
            val categoryId: Long,
            val name: String,
            val iconResourceName: String?,
            val budgetAmount: Double,
            val spentAmount: Double,
            val remainingAmount: Double,
            val progress: Int,
            val warningThreshold: Int = 80,
            val status: Status,
        ) {
            enum class Status {
                SAFE,
                WARNING,
                EXCEEDED,
            }
        }
    }

    @Immutable
    data class Error(
        val message: String,
    ) : BudgetState
}
