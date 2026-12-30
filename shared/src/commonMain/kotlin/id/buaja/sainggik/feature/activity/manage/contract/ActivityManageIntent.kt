package id.buaja.sainggik.feature.activity.manage.contract

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.domain.model.category.TypeCategory
import kotlinx.datetime.LocalDate

typealias OnActivityManageIntent = (ActivityManageIntent) -> Unit

sealed interface ActivityManageIntent {
    data class Init(
        val transactionId: Long? = null,
        val referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
        val initialType: TypeCategory? = null,
        val initialDateRaw: String? = null,
    ) : ActivityManageIntent

    data object OnBackClick : ActivityManageIntent
    data class OnTypeSelected(val type: TypeCategory) : ActivityManageIntent
    data class OnAmountChanged(val value: String) : ActivityManageIntent
    data class OnAmountPresetAdded(val delta: Long) : ActivityManageIntent
    data class OnCategorySelected(val categoryId: Long) : ActivityManageIntent
    data object OnAddCategoryClick : ActivityManageIntent
    data object OnDateClick : ActivityManageIntent
    data class OnDateSelected(val dateRaw: String) : ActivityManageIntent
    data class OnNoteChanged(val value: String) : ActivityManageIntent
    data object OnSubmitClick : ActivityManageIntent
    data object OnDeleteClick : ActivityManageIntent
    data object OnConfirmDeleteTransaction : ActivityManageIntent
}
