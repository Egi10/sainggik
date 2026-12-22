package id.buaja.sainggik.feature.budget.manage.contract

import androidx.compose.runtime.Stable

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
    val warningThreshold: Int = DEFAULT_WARNING_THRESHOLD,
    val warningThresholdOptions: List<Int> = DefaultWarningThresholds,
) {
    val isEditMode: Boolean
        get() = budgetId != null

    val selectedCategory: Category?
        get() = categories.firstOrNull { it.id == selectedCategoryId }

    val isSubmitEnabled: Boolean
        get() = !isSubmitting &&
            selectedCategoryId != null &&
            (isEditMode || selectedCategory?.isAlreadyBudgeted != true) &&
            (amountInput.toLongOrNull() ?: 0L) > 0L &&
            startDateRaw.isNotEmpty() &&
            endDateRaw.isNotEmpty()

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
