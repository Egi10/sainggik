package id.buaja.sainggik.feature.budget.manage.contract

import androidx.compose.runtime.Stable
import kotlin.math.roundToInt

@Stable
data class BudgetManageState(
    val budgetId: Long? = null,
    val isSubmitting: Boolean = false,
    val categories: List<Category> = emptyList(),
    val budgetedCategoryIds: Set<Long> = emptySet(),
    val selectedCategoryId: Long? = null,
    val amountInput: String = "",
    val amountPresets: List<AmountPreset> = DefaultAmountPresets,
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
    val otherAllocations: List<AllocatedBudget> = emptyList(),
) {
    val isEditMode: Boolean
        get() = budgetId != null

    val selectedCategory: Category?
        get() = categories.firstOrNull { it.id == selectedCategoryId }

    val parsedAmountInput: Long
        get() = amountInput.toLongOrNull() ?: 0L

    val totalOtherAllocated: Long
        get() = otherAllocations.sumOf { it.amountLimit }

    val remainingAvailableForBudget: Long
        get() = (cycleIncome - totalOtherAllocated).coerceAtLeast(0L)

    val remainingAfterInput: Long
        get() = (remainingAvailableForBudget - parsedAmountInput).coerceAtLeast(0L)

    val amountShortfall: Long
        get() = (parsedAmountInput - remainingAvailableForBudget).coerceAtLeast(0L)

    val allocationProgressPercent: Int
        get() = when {
            cycleIncome <= 0L -> if (parsedAmountInput > 0L) 100 else 0
            else -> (
                ((totalOtherAllocated + parsedAmountInput).toDouble() / cycleIncome.toDouble()) * 100.0
                )
                .roundToInt()
                .coerceIn(0, 100)
        }

    val otherAllocatedPercent: Int
        get() = when {
            cycleIncome <= 0L -> 0
            else -> (
                (totalOtherAllocated.toDouble() / cycleIncome.toDouble()) * 100.0
                )
                .roundToInt()
                .coerceIn(0, 100)
        }

    val capacityStatus: IncomeCapacityStatus
        get() = when {
            !isIncomeCapacityLoaded -> IncomeCapacityStatus.LOADING
            cycleIncome <= 0L -> IncomeCapacityStatus.NO_INCOME
            remainingAvailableForBudget <= 0L -> IncomeCapacityStatus.EXHAUSTED
            parsedAmountInput > remainingAvailableForBudget -> IncomeCapacityStatus.EXCEEDS_REMAINING
            else -> IncomeCapacityStatus.AVAILABLE
        }

    val isAmountLimitError: Boolean
        get() = capacityStatus == IncomeCapacityStatus.EXCEEDS_REMAINING ||
            (
                (capacityStatus == IncomeCapacityStatus.EXHAUSTED ||
                    capacityStatus == IncomeCapacityStatus.NO_INCOME) &&
                    parsedAmountInput > 0L
                )

    val availableAmountPresets: List<AmountPreset>
        get() = if (!isIncomeCapacityLoaded) {
            emptyList()
        } else {
            amountPresets.filter { it.amount <= remainingAvailableForBudget }
        }

    val isSubmitEnabled: Boolean
        get() = !isSubmitting &&
            isIncomeCapacityLoaded &&
            selectedCategoryId != null &&
            (isEditMode || selectedCategory?.isAlreadyBudgeted != true) &&
            parsedAmountInput > 0L &&
            capacityStatus == IncomeCapacityStatus.AVAILABLE &&
            startDateRaw.isNotEmpty() &&
            endDateRaw.isNotEmpty()

    enum class IncomeCapacityStatus {
        LOADING,
        NO_INCOME,
        EXHAUSTED,
        EXCEEDS_REMAINING,
        AVAILABLE,
    }

    data class AllocatedBudget(
        val budgetId: Long,
        val categoryId: Long,
        val categoryName: String,
        val amountLimit: Long,
    )

    data class Category(
        val id: Long,
        val name: String,
        val iconResourceName: String? = null,
        val isAlreadyBudgeted: Boolean = false,
    )

    data class AmountPreset(
        val label: String,
        val amount: Long,
    )

    companion object {
        const val DEFAULT_WARNING_THRESHOLD = 80

        val DefaultWarningThresholds: List<Int> = listOf(75, 80, 90)

        val DefaultAmountPresets: List<AmountPreset> = listOf(
            AmountPreset(label = "500 rb", amount = 500_000L),
            AmountPreset(label = "1 jt", amount = 1_000_000L),
            AmountPreset(label = "1,5 jt", amount = 1_500_000L),
            AmountPreset(label = "2 jt", amount = 2_000_000L),
        )
    }
}
