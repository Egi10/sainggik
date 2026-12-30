package id.buaja.sainggik.feature.budget.manage.contract

import id.buaja.sainggik.core.ui.DateRangeField

sealed interface BudgetManageSideEffect {
    data object NavigateBack : BudgetManageSideEffect
    data object NavigateToAddCategory : BudgetManageSideEffect
    data class NavigateToRecordIncome(
        val initialDateRaw: String,
    ) : BudgetManageSideEffect
    data class ShowDateRangeBottomSheet(
        val initialField: DateRangeField,
    ) : BudgetManageSideEffect
    data object ShowEmptyCategoryBottomSheet : BudgetManageSideEffect
    data class ShowDeleteBudgetConfirmationBottomSheet(
        val categoryName: String,
        val startDateLabel: String,
        val endDateLabel: String,
    ) : BudgetManageSideEffect
    data class ShowErrorBottomSheet(
        val type: ErrorType,
    ) : BudgetManageSideEffect {
        enum class ErrorType {
            LOAD_CATEGORIES,
            LOAD_BUDGET,
            SAVE_BUDGET,
            UPDATE_BUDGET,
            DELETE_BUDGET,
        }
    }
}
