package id.buaja.sainggik.feature.home.contract

typealias OnHomeIntent = (HomeIntent) -> Unit

sealed interface HomeIntent {
    data object Init : HomeIntent
    data object OnRetryClick : HomeIntent
    data object OnToggleBalanceVisibility : HomeIntent
    data object OnAddTransactionClick : HomeIntent
    data object OnSettingsClick : HomeIntent
    data object OnDailySpendingDetailClick : HomeIntent
    data object OnDismissBudgetAlert : HomeIntent
    data object OnBudgetDetailClick : HomeIntent
    data object OnSetupBudgetClick : HomeIntent
    data object OnAllTransactionsClick : HomeIntent
    data class OnTransactionFilterSelected(val filter: HomeState.TransactionFilter) : HomeIntent
    data class OnTransactionClick(val transactionId: Long) : HomeIntent
    data object OnCopyPreviousBudgetClick : HomeIntent
    data object OnResetBudgetClick : HomeIntent
    data object OnDismissExpiredBudgetSheet : HomeIntent
}
