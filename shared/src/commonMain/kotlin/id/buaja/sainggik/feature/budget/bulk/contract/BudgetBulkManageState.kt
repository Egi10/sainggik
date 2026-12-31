package id.buaja.sainggik.feature.budget.bulk.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import kotlin.math.roundToInt

@Stable
data class BudgetBulkManageState(
    val isSubmitting: Boolean = false,
    val items: List<CategoryBudgetItem> = emptyList(),
    val budgetedCategoryIds: Set<Long> = emptySet(),
    val startDateRaw: String = "",
    val startDateLabel: String = "",
    val endDateRaw: String = "",
    val endDateLabel: String = "",
    val shortRangeLabel: String = "",
    val cycleDurationDays: Int? = null,
    val warningThreshold: Int = DEFAULT_WARNING_THRESHOLD,
    val warningThresholdOptions: List<Int> = DefaultWarningThresholds,
    val isIncomeCapacityLoaded: Boolean = false,
    val cycleIncome: Long = 0L,
    val existingAllocations: List<AllocatedBudget> = emptyList(),
) {
    val selectableItems: List<CategoryBudgetItem>
        get() = items.filter { !it.isAlreadyBudgeted }

    val selectedItems: List<CategoryBudgetItem>
        get() = items.filter { !it.isAlreadyBudgeted && it.isSelected }

    val selectedCount: Int
        get() = selectedItems.size

    val areAllSelectableSelected: Boolean
        get() = selectableItems.isNotEmpty() && selectableItems.all { it.isSelected }

    val totalExistingAllocated: Long
        get() = existingAllocations.sumOf { it.amountLimit }

    val availableForSelection: Long
        get() = (cycleIncome - totalExistingAllocated).coerceAtLeast(0L)

    val totalSelectedAmount: Long
        get() = selectedItems.sumOf { it.parsedAmount }

    val remainingAfterSelection: Long
        get() = (availableForSelection - totalSelectedAmount).coerceAtLeast(0L)

    val amountShortfall: Long
        get() = (totalSelectedAmount - availableForSelection).coerceAtLeast(0L)

    val hasZeroAmountSelectedItem: Boolean
        get() = selectedItems.any { it.parsedAmount <= 0L }

    val alreadyBudgetedCount: Int
        get() = items.count { it.isAlreadyBudgeted }

    val hasAlreadyBudgetedCategories: Boolean
        get() = items.any { it.isAlreadyBudgeted }

    val isAllCategoriesBudgeted: Boolean
        get() = items.isNotEmpty() && selectableItems.isEmpty()

    val existingAllocatedPercent: Int
        get() = when {
            cycleIncome <= 0L -> 0
            else -> (
                (totalExistingAllocated.toDouble() / cycleIncome.toDouble()) * 100.0
                )
                .roundToInt()
                .coerceIn(0, 100)
        }

    val allocationProgressPercent: Int
        get() = when {
            cycleIncome <= 0L -> if (totalSelectedAmount > 0L) 100 else 0
            else -> (
                ((totalExistingAllocated + totalSelectedAmount).toDouble() / cycleIncome.toDouble()) * 100.0
                )
                .roundToInt()
                .coerceIn(0, 100)
        }

    val mode: BulkMode
        get() = when {
            !isIncomeCapacityLoaded -> BulkMode.Loading
            isAllCategoriesBudgeted -> BulkMode.AllBudgeted(
                totalCategories = items.size,
                budgetedCount = alreadyBudgetedCount,
                hasNoIncome = cycleIncome <= 0L,
            )

            else -> BulkMode.Editable(
                hasAlreadyBudgeted = hasAlreadyBudgetedCategories,
                capacityStatus = capacityStatus,
            )
        }

    val capacityStatus: IncomeCapacityStatus
        get() = when {
            cycleIncome <= 0L -> IncomeCapacityStatus.NO_INCOME
            availableForSelection <= 0L -> IncomeCapacityStatus.EXHAUSTED
            totalSelectedAmount > availableForSelection -> IncomeCapacityStatus.EXCEEDS_AVAILABLE
            else -> IncomeCapacityStatus.SUFFICIENT
        }

    fun activeLimitForCategory(categoryId: Long): Long? {
        return existingAllocations.firstOrNull { it.categoryId == categoryId }?.amountLimit
    }

    /**
     * Maps categoryId -> maximum allowed amount for each selected item that pushes the
     * cumulative selection above [availableForSelection].
     */
    val itemOverflowLimits: Map<Long, Long>
        get() {
            if (!isIncomeCapacityLoaded || totalSelectedAmount <= availableForSelection) {
                return emptyMap()
            }
            var running = 0L
            val limits = mutableMapOf<Long, Long>()
            selectedItems.forEach { item ->
                val maxForThisItem = (availableForSelection - running).coerceAtLeast(0L)
                if (item.parsedAmount > maxForThisItem) {
                    limits[item.categoryId] = maxForThisItem
                }
                running += item.parsedAmount
            }
            return limits
        }

    val isSubmitEnabled: Boolean
        get() = !isSubmitting &&
            isIncomeCapacityLoaded &&
            !isAllCategoriesBudgeted &&
            selectedItems.isNotEmpty() &&
            !hasZeroAmountSelectedItem &&
            capacityStatus == IncomeCapacityStatus.SUFFICIENT &&
            startDateRaw.isNotEmpty() &&
            endDateRaw.isNotEmpty()

    @Immutable
    sealed interface BulkMode {
        @Immutable
        data object Loading : BulkMode

        @Immutable
        data class AllBudgeted(
            val totalCategories: Int,
            val budgetedCount: Int,
            val hasNoIncome: Boolean,
        ) : BulkMode

        @Immutable
        data class Editable(
            val hasAlreadyBudgeted: Boolean,
            val capacityStatus: IncomeCapacityStatus,
        ) : BulkMode
    }

    enum class IncomeCapacityStatus {
        NO_INCOME,
        EXHAUSTED,
        EXCEEDS_AVAILABLE,
        SUFFICIENT,
    }

    data class AllocatedBudget(
        val budgetId: Long,
        val categoryId: Long,
        val categoryName: String,
        val amountLimit: Long,
    )

    data class CategoryBudgetItem(
        val categoryId: Long,
        val name: String,
        val iconResourceName: String? = null,
        val isAlreadyBudgeted: Boolean = false,
        val isSelected: Boolean = false,
        val amountInput: String = "",
    ) {
        val parsedAmount: Long
            get() = amountInput.toLongOrNull() ?: 0L
    }

    companion object {
        const val DEFAULT_WARNING_THRESHOLD = 80
        val DefaultWarningThresholds: List<Int> = listOf(75, 80, 90)
    }
}
