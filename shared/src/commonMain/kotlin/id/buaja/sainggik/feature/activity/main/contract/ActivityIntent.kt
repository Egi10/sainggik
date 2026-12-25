package id.buaja.sainggik.feature.activity.main.contract

import id.buaja.sainggik.core.datetime.DateTimeHelper
import kotlinx.datetime.LocalDate

typealias OnActivityIntent = (ActivityIntent) -> Unit

sealed interface ActivityIntent {
    data class Init(
        val referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ) : ActivityIntent

    data class OnSearchQueryChange(val query: String) : ActivityIntent
    data class OnFilterSelected(val filter: ActivityState.UiState.Active.Filter) : ActivityIntent
    data object OnResetSearchAndFilter : ActivityIntent
    data object OnPeriodFilterClick : ActivityIntent
    data class OnSelectPeriodOption(val periodId: String) : ActivityIntent
    data class OnCustomDateRangeSelected(
        val startDateRaw: String,
        val endDateRaw: String,
    ) : ActivityIntent

    data object OnApplyCustomDateRange : ActivityIntent
    data object OnAddTransactionClick : ActivityIntent
    data class OnTransactionItemClick(val transactionId: Long) : ActivityIntent
    data object OnRetryClick : ActivityIntent
}
