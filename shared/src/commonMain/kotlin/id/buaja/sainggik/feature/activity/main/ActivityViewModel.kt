package id.buaja.sainggik.feature.activity.main

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.ActivityOverview
import id.buaja.sainggik.domain.model.transactions.TransactionWithCategory
import id.buaja.sainggik.domain.usecase.transactions.GetActivityOverviewUseCase
import id.buaja.sainggik.feature.activity.main.contract.ActivityIntent
import id.buaja.sainggik.feature.activity.main.contract.ActivitySideEffect
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus

class ActivityViewModel(
    private val getActivityOverviewUseCase: GetActivityOverviewUseCase,
) : BaseViewModel<ActivityState, ActivitySideEffect>(
    initialState = ActivityState(),
) {
    private var observeJob: Job? = null

    fun onIntent(intent: ActivityIntent) {
        when (intent) {
            is ActivityIntent.Init -> {
                initialize(
                    referenceDate = intent.referenceDate
                )
            }

            is ActivityIntent.OnSearchQueryChange -> {
                updateSearchQuery(
                    query = intent.query
                )
            }

            is ActivityIntent.OnFilterSelected -> {
                selectFilter(
                    filter = intent.filter
                )
            }

            ActivityIntent.OnResetSearchAndFilter -> {
                resetSearchAndFilter()
            }

            ActivityIntent.OnPeriodFilterClick -> {
                openPeriodFilterSheet()
            }

            is ActivityIntent.OnSelectPeriodOption -> {
                selectPeriodOption(
                    periodId = intent.periodId
                )
            }

            is ActivityIntent.OnCustomDateRangeSelected -> {
                updateCustomDateRangeDraft(
                    startDateRaw = intent.startDateRaw,
                    endDateRaw = intent.endDateRaw,
                )
            }

            ActivityIntent.OnApplyCustomDateRange -> {
                applyCustomDateRange()
            }

            ActivityIntent.OnAddTransactionClick -> {
                sideEffect {
                    ActivitySideEffect.NavigateToAddTransaction
                }
            }

            is ActivityIntent.OnTransactionItemClick -> {
                sideEffect {
                    ActivitySideEffect.NavigateToTransactionDetail(
                        transactionId = intent.transactionId,
                    )
                }
            }

            ActivityIntent.OnRetryClick -> {
                retryObserveActivity()
            }
        }
    }

    private fun initialize(
        referenceDate: LocalDate
    ) = intent {
        val currentMonthRange = DateTimeHelper.getMonthRange(referenceDate = referenceDate)
        val periodFilter = if (state.periodFilter.queryStartDateRaw.isBlank()) {
            createDefaultPeriodFilter(currentMonthRange = currentMonthRange)
        } else {
            state.periodFilter
        }

        reduce {
            state.copy(
                referenceDate = referenceDate,
                periodFilter = periodFilter,
            )
        }

        observeActivity(
            startDateRaw = periodFilter.queryStartDateRaw,
            endDateRaw = periodFilter.queryEndDateRaw,
            referenceDate = referenceDate,
        )
    }

    private fun retryObserveActivity() = intent {
        val currentMonthRange = DateTimeHelper.getMonthRange(referenceDate = state.referenceDate)
        val startDateRaw = state.periodFilter.queryStartDateRaw.ifBlank {
            currentMonthRange.startRaw
        }
        val endDateRaw = state.periodFilter.queryEndDateRaw.ifBlank {
            currentMonthRange.endRaw
        }

        observeActivity(
            startDateRaw = startDateRaw,
            endDateRaw = endDateRaw,
            referenceDate = state.referenceDate,
        )
    }

    private fun observeActivity(
        startDateRaw: String,
        endDateRaw: String,
        referenceDate: LocalDate,
    ) {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            getActivityOverviewUseCase(
                startDate = startDateRaw,
                endDate = endDateRaw,
                referenceDate = referenceDate,
            ).collectLatest { result ->
                when (result) {
                    Result.Loading -> {
                        updateState {
                            if ((uiState is ActivityState.UiState.Loading) ||
                                (uiState is ActivityState.UiState.Error)
                            ) {
                                copy(uiState = ActivityState.UiState.Loading)
                            } else {
                                this
                            }
                        }
                    }

                    is Result.Success -> {
                        val overview = result.data
                        updateState {
                            mapOverviewToState(
                                overview = overview,
                                previousState = this,
                            )
                        }
                    }

                    is Result.Error -> {
                        updateState {
                            copy(
                                uiState = ActivityState.UiState.Error(
                                    message = result.exception.message.orEmpty(),
                                ),
                            )
                        }
                    }
                }
            }
        }
    }

    private fun updateSearchQuery(query: String) {
        updateState {
            val active = uiState as? ActivityState.UiState.Active ?: return@updateState this
            copy(
                uiState = active.copy(searchQuery = query)
            )
        }
    }

    private fun selectFilter(filter: ActivityState.UiState.Active.Filter) {
        updateState {
            val active = uiState as? ActivityState.UiState.Active ?: return@updateState this
            copy(
                uiState = active.copy(selectedFilter = filter)
            )
        }
    }

    private fun resetSearchAndFilter() = intent {
        val active = state.uiState as? ActivityState.UiState.Active ?: return@intent
        val hasQueryOrTypeFilter = active.searchQuery.isNotBlank() ||
                (active.selectedFilter != ActivityState.UiState.Active.Filter.ALL)

        if (hasQueryOrTypeFilter) {
            reduce {
                state.copy(
                    uiState = active.copy(
                        searchQuery = "",
                        selectedFilter = ActivityState.UiState.Active.Filter.ALL,
                    ),
                )
            }
        } else if (state.periodFilter.selectedPeriodId != ActivityState.PERIOD_CURRENT_MONTH) {
            selectPeriodOption(periodId = ActivityState.PERIOD_CURRENT_MONTH)
        }
    }

    private fun openPeriodFilterSheet() = intent {
        val currentFilter = state.periodFilter
        if (currentFilter.queryStartDateRaw.isNotBlank() &&
            currentFilter.queryEndDateRaw.isNotBlank()
        ) {
            reduce {
                state.copy(
                    periodFilter = currentFilter.copy(
                        customStartDateRaw = currentFilter.queryStartDateRaw,
                        customEndDateRaw = currentFilter.queryEndDateRaw,
                        customStartDateLabel = formatShortDate(currentFilter.queryStartDateRaw),
                        customEndDateLabel = formatShortDate(currentFilter.queryEndDateRaw),
                    ),
                )
            }
        }

        postSideEffect(ActivitySideEffect.ShowPeriodFilterSheet)
    }

    private fun selectPeriodOption(periodId: String) = intent {
        val referenceDate = state.referenceDate
        val options = state.periodFilter.periodOptions.ifEmpty {
            buildPeriodOptions(
                today = referenceDate,
                currentMonthCount = state.currentMonthCount,
                previousMonthCount = state.previousMonthCount,
            )
        }

        val selectedOption = options.find { it.id == periodId } ?: return@intent
        val updatedFilter = state.periodFilter.copy(
            selectedPeriodId = selectedOption.id,
            periodLabel = selectedOption.title,
            queryStartDateRaw = selectedOption.startDateRaw,
            queryEndDateRaw = selectedOption.endDateRaw,
            periodOptions = options,
            customStartDateRaw = selectedOption.startDateRaw,
            customEndDateRaw = selectedOption.endDateRaw,
            customStartDateLabel = formatShortDate(selectedOption.startDateRaw),
            customEndDateLabel = formatShortDate(selectedOption.endDateRaw),
        )

        reduce {
            state.copy(periodFilter = updatedFilter)
        }

        observeActivity(
            startDateRaw = updatedFilter.queryStartDateRaw,
            endDateRaw = updatedFilter.queryEndDateRaw,
            referenceDate = referenceDate,
        )
    }

    private fun updateCustomDateRangeDraft(
        startDateRaw: String,
        endDateRaw: String,
    ) {
        updateState {
            copy(
                periodFilter = periodFilter.copy(
                    customStartDateRaw = startDateRaw,
                    customEndDateRaw = endDateRaw,
                    customStartDateLabel = formatShortDate(startDateRaw),
                    customEndDateLabel = formatShortDate(endDateRaw),
                ),
            )
        }
    }

    private fun applyCustomDateRange() = intent {
        val startRaw = state.periodFilter.customStartDateRaw
        val endRaw = state.periodFilter.customEndDateRaw
        if (startRaw.isBlank() || endRaw.isBlank()) {
            return@intent
        }

        val updatedFilter = state.periodFilter.copy(
            selectedPeriodId = "",
            periodLabel = formatPeriodRangeLabel(
                startDateRaw = startRaw,
                endDateRaw = endRaw,
            ),
            queryStartDateRaw = startRaw,
            queryEndDateRaw = endRaw,
        )

        reduce {
            state.copy(
                periodFilter = updatedFilter
            )
        }

        observeActivity(
            startDateRaw = startRaw,
            endDateRaw = endRaw,
            referenceDate = state.referenceDate,
        )
    }

    private fun mapOverviewToState(
        overview: ActivityOverview,
        previousState: ActivityState,
    ): ActivityState {
        return when (overview) {
            is ActivityOverview.Empty -> {
                previousState.copy(
                    uiState = ActivityState.UiState.Empty,
                    referenceDate = overview.referenceDate,
                    currentMonthCount = 0L,
                    previousMonthCount = 0L,
                )
            }

            is ActivityOverview.Active -> {
                val previousActive = previousState.uiState as? ActivityState.UiState.Active
                val updatedPeriodFilter = previousState.periodFilter.copy(
                    periodOptions = buildPeriodOptions(
                        today = overview.referenceDate,
                        currentMonthCount = overview.currentMonthCount,
                        previousMonthCount = overview.previousMonthCount,
                    ),
                    customStartDateLabel = formatShortDate(previousState.periodFilter.customStartDateRaw),
                    customEndDateLabel = formatShortDate(previousState.periodFilter.customEndDateRaw),
                )

                val groups = overview.transactions
                    .groupBy { it.transactionDate }
                    .entries
                    .sortedByDescending { [rawDate, _] -> rawDate }
                    .map { [rawDate, items] ->
                        val uiItems = items.map { item ->
                            item.toUiTransactionItem()
                        }
                        val netAmount = uiItems.sumOf { uiItem ->
                            when (uiItem.type) {
                                ActivityState.UiState.Active.TransactionType.INCOME -> uiItem.amount
                                ActivityState.UiState.Active.TransactionType.EXPENSE -> -uiItem.amount
                            }
                        }
                        ActivityState.UiState.Active.TransactionGroup(
                            id = rawDate,
                            dateLabel = formatGroupDateLabel(
                                rawDate = rawDate,
                                today = overview.referenceDate,
                            ),
                            netAmount = netAmount,
                            items = uiItems,
                        )
                    }

                previousState.copy(
                    uiState = ActivityState.UiState.Active(
                        totalIncome = overview.totalIncome,
                        totalExpense = overview.totalExpense,
                        searchQuery = previousActive?.searchQuery.orEmpty(),
                        selectedFilter = previousActive?.selectedFilter
                            ?: ActivityState.UiState.Active.Filter.ALL,
                        transactionGroups = groups,
                    ),
                    referenceDate = overview.referenceDate,
                    periodFilter = updatedPeriodFilter,
                    currentMonthCount = overview.currentMonthCount,
                    previousMonthCount = overview.previousMonthCount,
                )
            }
        }
    }

    private fun TransactionWithCategory.toUiTransactionItem(): ActivityState.UiState.Active.TransactionItem {
        val transactionType = when (categoryType) {
            TypeCategory.INCOME -> ActivityState.UiState.Active.TransactionType.INCOME
            TypeCategory.EXPENSE -> ActivityState.UiState.Active.TransactionType.EXPENSE
        }

        return ActivityState.UiState.Active.TransactionItem(
            id = id,
            title = note.ifBlank { categoryName },
            categoryName = categoryName,
            timeOrDateLabel = extractTimeOrDateLabel(
                createdAt = createdAt,
                transactionDate = transactionDate,
            ),
            iconResourceName = categoryIconResourceName,
            amount = amount,
            type = transactionType,
        )
    }

    private fun createDefaultPeriodFilter(
        currentMonthRange: DateTimeHelper.DateRange,
    ): ActivityState.PeriodFilter {
        return ActivityState.PeriodFilter(
            periodLabel = DateTimeHelper.formatDate(
                date = currentMonthRange.startDate,
                outputFormat = DateTimeHelper.Formats.MONTH_YEAR,
            ),
            selectedPeriodId = ActivityState.PERIOD_CURRENT_MONTH,
            queryStartDateRaw = currentMonthRange.startRaw,
            queryEndDateRaw = currentMonthRange.endRaw,
            customStartDateRaw = currentMonthRange.startRaw,
            customEndDateRaw = currentMonthRange.endRaw,
            customStartDateLabel = formatShortDate(currentMonthRange.startRaw),
            customEndDateLabel = formatShortDate(currentMonthRange.endRaw),
        )
    }

    private fun buildPeriodOptions(
        today: LocalDate,
        currentMonthCount: Long,
        previousMonthCount: Long,
    ): List<ActivityState.PeriodOption> {
        val currentMonthRange = DateTimeHelper.getMonthRange(referenceDate = today)
        val previousMonthRange = DateTimeHelper.getMonthRange(
            referenceDate = currentMonthRange.startDate.minus(
                value = 1,
                unit = DateTimeUnit.MONTH,
            ),
        )
        val last7DaysStart = today.minus(value = 6, unit = DateTimeUnit.DAY)
        val last30DaysStart = today.minus(value = 29, unit = DateTimeUnit.DAY)
        val todayRaw = DateTimeHelper.formatDate(
            date = today,
            outputFormat = DateTimeHelper.Formats.DATE,
        )

        return listOf(
            ActivityState.PeriodOption(
                id = ActivityState.PERIOD_CURRENT_MONTH,
                title = DateTimeHelper.formatDate(
                    date = currentMonthRange.startDate,
                    outputFormat = DateTimeHelper.Formats.MONTH_YEAR,
                ),
                subtitle = "Bulan berjalan · $currentMonthCount transaksi",
                startDateRaw = currentMonthRange.startRaw,
                endDateRaw = currentMonthRange.endRaw,
            ),
            ActivityState.PeriodOption(
                id = ActivityState.PERIOD_PREVIOUS_MONTH,
                title = DateTimeHelper.formatDate(
                    date = previousMonthRange.startDate,
                    outputFormat = DateTimeHelper.Formats.MONTH_YEAR,
                ),
                subtitle = "Bulan lalu · $previousMonthCount transaksi",
                startDateRaw = previousMonthRange.startRaw,
                endDateRaw = previousMonthRange.endRaw,
            ),
            ActivityState.PeriodOption(
                id = ActivityState.PERIOD_LAST_7_DAYS,
                title = "7 Hari Terakhir",
                subtitle = formatRangeSubtitle(
                    startDate = last7DaysStart,
                    endDate = today,
                ),
                startDateRaw = DateTimeHelper.formatDate(
                    date = last7DaysStart,
                    outputFormat = DateTimeHelper.Formats.DATE,
                ),
                endDateRaw = todayRaw,
            ),
            ActivityState.PeriodOption(
                id = ActivityState.PERIOD_LAST_30_DAYS,
                title = "30 Hari Terakhir",
                subtitle = formatRangeSubtitle(
                    startDate = last30DaysStart,
                    endDate = today,
                ),
                startDateRaw = DateTimeHelper.formatDate(
                    date = last30DaysStart,
                    outputFormat = DateTimeHelper.Formats.DATE,
                ),
                endDateRaw = todayRaw,
            ),
        )
    }

    private fun formatGroupDateLabel(
        rawDate: String,
        today: LocalDate,
    ): String {
        val parsedDate = DateTimeHelper.parseToLocalDateOrNull(
            date = rawDate,
            format = DateTimeHelper.Formats.DATE,
        ) ?: return rawDate

        val shortDate = DateTimeHelper.formatDate(
            date = parsedDate,
            outputFormat = DateTimeHelper.Formats.DATE_SHORT,
        )
        val yesterday = today.minus(value = 1, unit = DateTimeUnit.DAY)

        return when (parsedDate) {
            today -> "Hari ini · $shortDate"
            yesterday -> "Kemarin · $shortDate"
            else -> shortDate
        }
    }

    private fun extractTimeOrDateLabel(
        createdAt: String,
        transactionDate: String,
    ): String {
        val tIndex = createdAt.indexOf('T')
        if ((tIndex >= 0) && (createdAt.length >= tIndex + 6)) {
            val hhmm = createdAt.substring(tIndex + 1, tIndex + 6)
            if (hhmm[2] == ':' &&
                hhmm[0].isDigit() &&
                hhmm[1].isDigit() &&
                hhmm[3].isDigit() &&
                hhmm[4].isDigit()
            ) {
                return hhmm
            }
        }
        return formatShortDate(transactionDate)
    }

    private fun formatShortDate(rawDate: String): String {
        val parsed = DateTimeHelper.parseToLocalDateOrNull(
            date = rawDate,
            format = DateTimeHelper.Formats.DATE,
        ) ?: return rawDate

        return DateTimeHelper.formatDate(
            date = parsed,
            outputFormat = DateTimeHelper.Formats.DATE_SHORT,
        )
    }

    private fun formatRangeSubtitle(
        startDate: LocalDate,
        endDate: LocalDate,
    ): String {
        return when {
            (startDate.year == endDate.year) && (startDate.month == endDate.month) -> {
                val startDay = startDate.day.toString().padStart(2, '0')
                val endFormatted = DateTimeHelper.formatDate(
                    date = endDate,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                )
                "$startDay – $endFormatted"
            }

            startDate.year == endDate.year -> {
                val startFormatted = DateTimeHelper.formatDate(
                    date = startDate,
                    outputFormat = DateTimeHelper.Formats.DAY_MONT,
                )
                val endFormatted = DateTimeHelper.formatDate(
                    date = endDate,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                )
                "$startFormatted – $endFormatted"
            }

            else -> {
                val startFormatted = DateTimeHelper.formatDate(
                    date = startDate,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                )
                val endFormatted = DateTimeHelper.formatDate(
                    date = endDate,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                )
                "$startFormatted – $endFormatted"
            }
        }
    }

    private fun formatPeriodRangeLabel(
        startDateRaw: String,
        endDateRaw: String,
    ): String {
        val startDate = DateTimeHelper.parseToLocalDateOrNull(
            date = startDateRaw,
            format = DateTimeHelper.Formats.DATE,
        )
        val endDate = DateTimeHelper.parseToLocalDateOrNull(
            date = endDateRaw,
            format = DateTimeHelper.Formats.DATE,
        )

        if ((startDate == null) || (endDate == null)) {
            return "${formatShortDate(startDateRaw)} – ${formatShortDate(endDateRaw)}"
        }

        return formatRangeSubtitle(
            startDate = startDate,
            endDate = endDate,
        )
    }
}
