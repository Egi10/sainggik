package id.buaja.sainggik.feature.activity.manage.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.core.ui.AmountPreset
import id.buaja.sainggik.domain.model.category.TypeCategory

@Stable
data class ActivityManageState(
    val transactionId: Long? = null,
    val isSubmitting: Boolean = false,
    val selectedType: TypeCategory = TypeCategory.EXPENSE,
    val categories: List<Category> = emptyList(),
    val selectedCategoryId: Long? = null,
    val amountInput: String = "",
    val dateRaw: String = "",
    val dateLabel: String = "",
    val note: String = "",
) {
    val isEditMode: Boolean
        get() = transactionId != null

    val isIncome: Boolean
        get() = selectedType == TypeCategory.INCOME

    val filteredCategories: List<Category>
        get() = categories.filter { it.type == selectedType }

    val selectedCategory: Category?
        get() = categories.firstOrNull { it.id == selectedCategoryId }

    val amountPresets: List<AmountPreset>
        get() = when (selectedType) {
            TypeCategory.EXPENSE -> ExpenseAmountPresets
            TypeCategory.INCOME -> IncomeAmountPresets
        }

    val isSubmitEnabled: Boolean
        get() = !isSubmitting &&
            selectedCategoryId != null &&
            filteredCategories.any { it.id == selectedCategoryId } &&
            (amountInput.toLongOrNull() ?: 0L) > 0L &&
            dateRaw.isNotEmpty()

    @Immutable
    data class Category(
        val id: Long,
        val name: String,
        val type: TypeCategory,
        val iconResourceName: String? = null,
    )

    companion object {
        val ExpenseAmountPresets: List<AmountPreset> = listOf(
            AmountPreset(label = "+10 rb", amount = 10_000L),
            AmountPreset(label = "+50 rb", amount = 50_000L),
            AmountPreset(label = "+100 rb", amount = 100_000L),
        )

        val IncomeAmountPresets: List<AmountPreset> = listOf(
            AmountPreset(label = "+100 rb", amount = 100_000L),
            AmountPreset(label = "+500 rb", amount = 500_000L),
            AmountPreset(label = "+1 jt", amount = 1_000_000L),
        )
    }
}
