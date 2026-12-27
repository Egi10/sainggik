package id.buaja.sainggik.feature.home

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.budgets.LatestBudgetOverview
import id.buaja.sainggik.domain.model.transactions.TransactionDailySpending
import id.buaja.sainggik.domain.model.transactions.TransactionSummary
import id.buaja.sainggik.domain.model.transactions.TransactionWithCategory
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.budgets.CopyBudgetsToCycleUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetArchivedBudgetCyclesUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetHistoryUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetLatestBudgetOverviewUseCase
import id.buaja.sainggik.feature.home.contract.HomeIntent
import id.buaja.sainggik.feature.home.contract.HomeSideEffect
import id.buaja.sainggik.feature.home.contract.HomeState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus

class HomeViewModel(
    private val transactionsRepository: TransactionsRepository,
    private val configurationRepository: ConfigurationRepository,
    private val getLatestBudgetOverviewUseCase: GetLatestBudgetOverviewUseCase,
    private val getArchivedBudgetCyclesUseCase: GetArchivedBudgetCyclesUseCase,
    private val getBudgetHistoryUseCase: GetBudgetHistoryUseCase,
    private val copyBudgetsToCycleUseCase: CopyBudgetsToCycleUseCase,
) : BaseViewModel<HomeState, HomeSideEffect>(
    initialState = HomeState.Loading,
) {
    private var observeJob: Job? = null
    private var isBalanceHidden: Boolean = false
    private var isBudgetAlertDismissed: Boolean = false
    private var isExpiredBudgetPromptDismissed: Boolean = false
    private var selectedFilter: HomeState.TransactionFilter = HomeState.TransactionFilter.ALL

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.Init -> {
                observeHomeData()
            }

            HomeIntent.OnRetryClick -> {
                observeHomeData()
            }

            HomeIntent.OnToggleBalanceVisibility -> {
                toggleBalanceVisibility()
            }

            HomeIntent.OnAddTransactionClick -> {
                sideEffect { HomeSideEffect.NavigateToAddTransaction }
            }

            HomeIntent.OnSettingsClick -> {
                sideEffect { HomeSideEffect.NavigateToSettings }
            }

            HomeIntent.OnDailySpendingDetailClick -> {
                sideEffect { HomeSideEffect.NavigateToReport }
            }

            HomeIntent.OnDismissBudgetAlert -> {
                dismissBudgetAlert()
            }

            HomeIntent.OnBudgetDetailClick -> {
                val active = container.stateFlow.value as? HomeState.Active
                if (active?.budgetSection is HomeState.BudgetSection.Comparison) {
                    sideEffect { HomeSideEffect.NavigateToBudgetHistory }
                } else {
                    sideEffect { HomeSideEffect.NavigateToBudget }
                }
            }

            HomeIntent.OnSetupBudgetClick -> {
                sideEffect { HomeSideEffect.NavigateToBudget }
            }

            HomeIntent.OnAllTransactionsClick -> {
                sideEffect { HomeSideEffect.NavigateToActivity }
            }

            is HomeIntent.OnTransactionFilterSelected -> {
                selectTransactionFilter(filter = intent.filter)
            }

            is HomeIntent.OnTransactionClick -> {
                sideEffect {
                    HomeSideEffect.NavigateToTransactionDetail(transactionId = intent.transactionId)
                }
            }

            HomeIntent.OnCopyPreviousBudgetClick -> {
                copyPreviousBudget()
            }

            HomeIntent.OnResetBudgetClick -> {
                dismissExpiredBudgetSheet()
                sideEffect { HomeSideEffect.NavigateToBudget }
            }

            HomeIntent.OnDismissExpiredBudgetSheet -> {
                dismissExpiredBudgetSheet()
            }
        }
    }

    private fun observeHomeData() {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            isBalanceHidden = configurationRepository.isBalanceHidden()
            val today = DateTimeHelper.getCurrentLocalDate()
            val monthYearLabel = DateTimeHelper.formatDate(
                date = today,
                outputFormat = DateTimeHelper.Formats.MONTH_YEAR,
            )
            val monthRange = DateTimeHelper.getMonthRange(referenceDate = today)
            val sevenDaysStart = today.minus(value = 6, unit = DateTimeUnit.DAY)
            val sevenDaysStartRaw = DateTimeHelper.formatDate(
                date = sevenDaysStart,
                outputFormat = DateTimeHelper.Formats.DATE,
            )
            val todayRaw = DateTimeHelper.formatDate(
                date = today,
                outputFormat = DateTimeHelper.Formats.DATE,
            )

            combine(
                transactionsRepository.countAllTransactions(),
                transactionsRepository.getSummaryTransactionByDateRange(
                    startDate = monthRange.startRaw,
                    endDate = monthRange.endRaw,
                ),
                transactionsRepository.getDailyTransactionSpendingByDateRange(
                    startDate = sevenDaysStartRaw,
                    endDate = todayRaw,
                ),
                transactionsRepository.getTransactionsByDateRange(
                    startDate = monthRange.startRaw,
                    endDate = monthRange.endRaw,
                ),
                getLatestBudgetOverviewUseCase.invoke(referenceDate = today),
            ) { totalCount, summary, dailySpending, monthTransactions, budgetResult ->
                HomeSnapshot(
                    totalTransactionCount = totalCount,
                    summary = summary,
                    dailySpending = dailySpending,
                    monthTransactions = monthTransactions,
                    budgetResult = budgetResult,
                )
            }
                .catch { error ->
                    updateState {
                        HomeState.Error(
                            monthYearLabel = monthYearLabel,
                            message = error.message ?: "",
                        )
                    }
                }
                .collectLatest { snapshot ->
                    if (snapshot.totalTransactionCount == 0L) {
                        updateState {
                            HomeState.Empty(monthYearLabel = monthYearLabel)
                        }
                        return@collectLatest
                    }

                    val budgetOverview = (snapshot.budgetResult as? Result.Success)?.data
                    val budgetData = resolveBudgetPresentation(
                        budgetOverview = budgetOverview,
                        referenceDate = today,
                    )
                    val dailySummary = buildDailySpendingSummary(
                        today = today,
                        rawDailySpending = snapshot.dailySpending,
                    )
                    val recentTransactions = buildRecentTransactions(
                        today = today,
                        transactions = snapshot.monthTransactions,
                    )
                    val balanceStatus = resolveBalanceStatus(
                        totalIncome = snapshot.summary.totalIncome,
                        totalExpense = snapshot.summary.totalExpense,
                    )

                    updateState {
                        HomeState.Active(
                            monthYearLabel = monthYearLabel,
                            remainingBalance = snapshot.summary.remainingBalance,
                            totalIncome = snapshot.summary.totalIncome,
                            totalExpense = snapshot.summary.totalExpense,
                            balanceStatus = balanceStatus,
                            isBalanceHidden = isBalanceHidden,
                            dailySpending = dailySummary,
                            budgetAlert = budgetData.alert,
                            isBudgetAlertDismissed = isBudgetAlertDismissed && budgetData.alert != null,
                            budgetSection = budgetData.section,
                            transactionFilter = selectedFilter,
                            allRecentTransactions = recentTransactions,
                            expiredBudgetPrompt = budgetData.expiredPrompt,
                            isExpiredBudgetPromptDismissed = isExpiredBudgetPromptDismissed,
                        )
                    }
                }
        }
    }

    private suspend fun resolveBudgetPresentation(
        budgetOverview: LatestBudgetOverview?,
        referenceDate: LocalDate,
    ): BudgetPresentation {
        return when (budgetOverview) {
            null, is LatestBudgetOverview.Empty -> {
                BudgetPresentation(
                    section = HomeState.BudgetSection.None,
                    alert = null,
                    expiredPrompt = null,
                )
            }

            is LatestBudgetOverview.ExpiredCycle -> {
                val prevCategories = budgetOverview.previousCategories
                BudgetPresentation(
                    section = HomeState.BudgetSection.None,
                    alert = null,
                    expiredPrompt = HomeState.ExpiredBudgetPrompt(
                        previousPeriodLabel = budgetOverview.previousPeriodLabel,
                        activePeriodLabel = budgetOverview.activeCycle.formatLabel(),
                        previousTotalSpent = budgetOverview.previousTotalSpent,
                        previousTotalLimit = prevCategories.sumOf { it.budgetAmount },
                        previousCategoryCount = prevCategories.size,
                    ),
                )
            }

            is LatestBudgetOverview.Active -> {
                val topWarning = budgetOverview.categories
                    .filter { it.progress >= it.warningThreshold }
                    .maxByOrNull { it.progress }
                    ?.let { category ->
                        HomeState.BudgetAlert(
                            categoryName = category.name,
                            usedPercentage = category.progress,
                        )
                    }

                val comparisonSection = tryBuildComparisonSection(
                    activeOverview = budgetOverview,
                    referenceDate = referenceDate,
                )

                val section = comparisonSection ?: buildFirstCycleSection(
                    activeOverview = budgetOverview,
                )

                BudgetPresentation(
                    section = section,
                    alert = topWarning,
                    expiredPrompt = null,
                )
            }
        }
    }

    private suspend fun tryBuildComparisonSection(
        activeOverview: LatestBudgetOverview.Active,
        referenceDate: LocalDate,
    ): HomeState.BudgetSection.Comparison? {
        val archivedResult = getArchivedBudgetCyclesUseCase.invoke(
            referenceDate = referenceDate,
        )
        val latestArchived = (archivedResult as? Result.Success)?.data?.cycles?.firstOrNull()
            ?: return null

        val activeStartRaw = DateTimeHelper.formatDate(
            date = activeOverview.cyclePeriod.startDate,
            outputFormat = DateTimeHelper.Formats.DATE,
        )
        val activeEndRaw = DateTimeHelper.formatDate(
            date = activeOverview.cyclePeriod.endDate,
            outputFormat = DateTimeHelper.Formats.DATE,
        )

        val historyResult = getBudgetHistoryUseCase.invoke(
            startDate = activeStartRaw,
            endDate = activeEndRaw,
            compareStartDate = latestArchived.rawStartDate,
            compareEndDate = latestArchived.rawEndDate,
            comparisonSource = BudgetComparisonSource.PREVIOUS_CYCLE,
        )
        val comparison = (historyResult as? Result.Success)?.data?.comparison
            ?: return null

        val iconByCategoryId = activeOverview.categories.associate { it.categoryId to it.iconResourceName }
        val topItems = comparison.items
            .sortedByDescending { it.primarySpent }
            .take(MAX_COMPARISON_CATEGORIES)
            .map { item ->
                HomeState.ComparisonItem(
                    categoryId = item.categoryId,
                    name = item.name,
                    iconResourceName = iconByCategoryId[item.categoryId],
                    primarySpent = item.primarySpent,
                    baselineSpent = item.baselineSpent,
                    deltaPercent = item.deltaPercent,
                )
            }

        val primaryTotalSpent = activeOverview.totalSpent
        val baselineTotalSpent = latestArchived.totalSpent

        return HomeState.BudgetSection.Comparison(
            primaryShortLabel = comparison.primaryShortLabel,
            referenceShortLabel = comparison.referenceShortLabel,
            primaryTotalSpent = primaryTotalSpent,
            baselineTotalSpent = baselineTotalSpent,
            overallDeltaPercent = comparison.overallDeltaPercent,
            items = topItems,
        )
    }

    private fun buildFirstCycleSection(
        activeOverview: LatestBudgetOverview.Active,
    ): HomeState.BudgetSection.FirstCycle {
        val topCategory = activeOverview.categories
            .maxByOrNull { it.spentAmount }
            ?.let { category: BudgetSummaryCategory ->
                HomeState.FirstCycleCategory(
                    name = category.name,
                    iconResourceName = category.iconResourceName,
                    spentAmount = category.spentAmount,
                    budgetAmount = category.budgetAmount,
                    remainingAmount = category.remainingAmount,
                    progress = category.progress,
                )
            }

        return HomeState.BudgetSection.FirstCycle(
            periodLabel = activeOverview.cyclePeriod.formatLabel(),
            totalSpent = activeOverview.totalSpent,
            totalLimit = activeOverview.totalLimit,
            usedPercentage = activeOverview.usedPercentage,
            topCategory = topCategory,
        )
    }

    private fun buildDailySpendingSummary(
        today: LocalDate,
        rawDailySpending: List<TransactionDailySpending>,
    ): HomeState.DailySpendingSummary {
        val spendingByDate = rawDailySpending.associate { it.date to it.totalExpanses }
        val yesterday = today.minus(value = 1, unit = DateTimeUnit.DAY)

        val days = (6 downTo 0).map { daysAgo ->
            val date = today.minus(value = daysAgo, unit = DateTimeUnit.DAY)
            val dateIso = DateTimeHelper.formatDate(
                date = date,
                outputFormat = DateTimeHelper.Formats.DATE,
            )
            HomeState.DailyBarEntry(
                dateIso = dateIso,
                dayOfWeekIndex = date.dayOfWeek.ordinal,
                amount = spendingByDate[dateIso] ?: 0.0,
                isYesterday = date == yesterday,
                isToday = date == today,
            )
        }

        val totalLast7Days = days.sumOf { it.amount }
        val yesterdaySpending = days.firstOrNull { it.isYesterday }?.amount ?: 0.0
        val todaySpending = days.firstOrNull { it.isToday }?.amount ?: 0.0

        return HomeState.DailySpendingSummary(
            totalLast7Days = totalLast7Days,
            averageDaily = totalLast7Days / DAYS_IN_WEEK,
            yesterdaySpending = yesterdaySpending,
            todaySpending = todaySpending,
            days = days,
        )
    }

    private fun buildRecentTransactions(
        today: LocalDate,
        transactions: List<TransactionWithCategory>,
    ): List<HomeState.RecentTransactionItem> {
        val yesterday = today.minus(value = 1, unit = DateTimeUnit.DAY)
        val todayIso = DateTimeHelper.formatDate(
            date = today,
            outputFormat = DateTimeHelper.Formats.DATE,
        )
        val yesterdayIso = DateTimeHelper.formatDate(
            date = yesterday,
            outputFormat = DateTimeHelper.Formats.DATE,
        )

        return transactions.map { transaction ->
            val title = transaction.note
                .takeIf { it.isNotBlank() }
                ?: transaction.categoryName

            HomeState.RecentTransactionItem(
                id = transaction.id,
                title = title,
                categoryName = transaction.categoryName,
                iconResourceName = transaction.categoryIconResourceName,
                type = transaction.categoryType,
                amount = transaction.amount,
                dateIso = transaction.transactionDate,
                formattedDate = DateTimeHelper.formatDateOrRaw(
                    date = transaction.transactionDate,
                    outputFormat = DateTimeHelper.Formats.DATE_SHORT,
                ),
                isToday = transaction.transactionDate == todayIso,
                isYesterday = transaction.transactionDate == yesterdayIso,
            )
        }
    }

    private fun resolveBalanceStatus(
        totalIncome: Double,
        totalExpense: Double,
    ): HomeState.BalanceStatus {
        val remaining = totalIncome - totalExpense
        return when {
            remaining < 0.0 -> HomeState.BalanceStatus.DEFICIT
            totalIncome > 0.0 && (totalExpense / totalIncome) > WARNING_EXPENSE_RATIO -> {
                HomeState.BalanceStatus.WARNING
            }

            else -> HomeState.BalanceStatus.SAFE
        }
    }

    private fun toggleBalanceVisibility() = intent {
        isBalanceHidden = !isBalanceHidden
        configurationRepository.setBalanceHidden(hidden = isBalanceHidden)
        reduce {
            (state as? HomeState.Active)?.copy(
                isBalanceHidden = isBalanceHidden,
            ) ?: state
        }
    }

    private fun dismissBudgetAlert() {
        isBudgetAlertDismissed = true
        updateState {
            (this as? HomeState.Active)?.copy(
                isBudgetAlertDismissed = true,
            ) ?: this
        }
    }

    private fun dismissExpiredBudgetSheet() {
        isExpiredBudgetPromptDismissed = true
        updateState {
            (this as? HomeState.Active)?.copy(
                isExpiredBudgetPromptDismissed = true,
            ) ?: this
        }
    }

    private fun selectTransactionFilter(filter: HomeState.TransactionFilter) {
        selectedFilter = filter
        updateState {
            (this as? HomeState.Active)?.copy(
                transactionFilter = filter,
            ) ?: this
        }
    }

    private fun copyPreviousBudget() = intent {
        val active = state as? HomeState.Active ?: return@intent
        if (active.isCopyingPreviousBudget) return@intent

        reduce {
            active.copy(isCopyingPreviousBudget = true)
        }

        copyBudgetsToCycleUseCase.invoke()
            .onError {
                reduce {
                    active.copy(isCopyingPreviousBudget = false)
                }
            }
    }

    private data class HomeSnapshot(
        val totalTransactionCount: Long,
        val summary: TransactionSummary,
        val dailySpending: List<TransactionDailySpending>,
        val monthTransactions: List<TransactionWithCategory>,
        val budgetResult: Result<LatestBudgetOverview>,
    )

    private data class BudgetPresentation(
        val section: HomeState.BudgetSection,
        val alert: HomeState.BudgetAlert?,
        val expiredPrompt: HomeState.ExpiredBudgetPrompt?,
    )

    private companion object {
        const val DAYS_IN_WEEK = 7.0
        const val MAX_COMPARISON_CATEGORIES = 3
        const val WARNING_EXPENSE_RATIO = 0.7
    }
}
