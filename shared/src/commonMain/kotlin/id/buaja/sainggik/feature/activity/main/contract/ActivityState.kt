package id.buaja.sainggik.feature.activity.main.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.core.datetime.DateTimeHelper
import kotlinx.datetime.LocalDate

@Stable
data class ActivityState(
    val uiState: UiState = UiState.Loading,
    val referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    val periodFilter: PeriodFilter = PeriodFilter(),
    val currentMonthCount: Long = 0L,
    val previousMonthCount: Long = 0L,
) {
    @Stable
    sealed interface UiState {
        @Immutable
        data object Loading : UiState

        @Immutable
        data object Empty : UiState

        @Immutable
        data class Active(
            val totalIncome: Double = 0.0,
            val totalExpense: Double = 0.0,
            val searchQuery: String = "",
            val selectedFilter: Filter = Filter.ALL,
            val transactionGroups: List<TransactionGroup> = emptyList(),
        ) : UiState {
            val filteredGroups: List<TransactionGroup>
                get() {
                    val query = searchQuery.trim().lowercase()
                    return transactionGroups.mapNotNull { group ->
                        val matchingItems = group.items.filter { item ->
                            val matchesType = when (selectedFilter) {
                                Filter.ALL -> true
                                Filter.EXPENSE -> item.type == TransactionType.EXPENSE
                                Filter.INCOME -> item.type == TransactionType.INCOME
                            }
                            val matchesQuery = query.isEmpty() ||
                                item.title.lowercase().contains(query) ||
                                item.categoryName.lowercase().contains(query)
                            matchesType && matchesQuery
                        }
                        if (matchingItems.isEmpty()) {
                            null
                        } else {
                            val netAmount = matchingItems.sumOf { item ->
                                when (item.type) {
                                    TransactionType.INCOME -> item.amount
                                    TransactionType.EXPENSE -> -item.amount
                                }
                            }
                            group.copy(
                                netAmount = netAmount,
                                items = matchingItems,
                            )
                        }
                    }
                }

            enum class Filter {
                ALL,
                EXPENSE,
                INCOME,
            }

            enum class TransactionType {
                INCOME,
                EXPENSE,
            }

            @Immutable
            data class TransactionGroup(
                val id: String,
                val dateLabel: String,
                val netAmount: Double,
                val items: List<TransactionItem>,
            )

            @Immutable
            data class TransactionItem(
                val id: Long,
                val title: String,
                val categoryName: String,
                val timeOrDateLabel: String,
                val iconResourceName: String?,
                val amount: Double,
                val type: TransactionType,
            )
        }

        @Immutable
        data class Error(
            val message: String,
        ) : UiState
    }

    @Immutable
    data class PeriodFilter(
        val periodLabel: String = "",
        val selectedPeriodId: String = PERIOD_CURRENT_MONTH,
        val queryStartDateRaw: String = "",
        val queryEndDateRaw: String = "",
        val periodOptions: List<PeriodOption> = emptyList(),
        val customStartDateRaw: String = "",
        val customEndDateRaw: String = "",
        val customStartDateLabel: String = "",
        val customEndDateLabel: String = "",
    )

    @Immutable
    data class PeriodOption(
        val id: String,
        val title: String,
        val subtitle: String,
        val startDateRaw: String,
        val endDateRaw: String,
    )

    companion object {
        const val PERIOD_CURRENT_MONTH = "current-month"
        const val PERIOD_PREVIOUS_MONTH = "previous-month"
        const val PERIOD_LAST_7_DAYS = "last-7-days"
        const val PERIOD_LAST_30_DAYS = "last-30-days"
    }
}
