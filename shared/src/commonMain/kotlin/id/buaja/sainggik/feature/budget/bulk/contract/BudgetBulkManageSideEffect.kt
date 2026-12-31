package id.buaja.sainggik.feature.budget.bulk.contract

import id.buaja.sainggik.core.ui.DateRangeField

sealed interface BudgetBulkManageSideEffect {
    data object NavigateBack : BudgetBulkManageSideEffect
    data object NavigateToAddCategory : BudgetBulkManageSideEffect
    data class NavigateToRecordIncome(val initialDateRaw: String) : BudgetBulkManageSideEffect
    data class ShowDateRangeBottomSheet(val initialField: DateRangeField) : BudgetBulkManageSideEffect
    data object ShowEmptyCategoryBottomSheet : BudgetBulkManageSideEffect
    data class ShowErrorBottomSheet(val type: ErrorType) : BudgetBulkManageSideEffect {
        enum class ErrorType {
            LOAD_CATEGORIES,
            LOAD_BUDGET,
            SAVE_BUDGETS,
        }
    }
}
