package id.buaja.sainggik.feature.activity.main

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionWithCategory
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.transactions.GetActivityOverviewUseCase
import id.buaja.sainggik.feature.activity.main.contract.ActivityIntent
import id.buaja.sainggik.feature.activity.main.contract.ActivitySideEffect
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.datetime.LocalDate
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class ActivityViewModelTest {
    private val testDispatcher = UnconfinedTestDispatcher()
    private val transactionsRepository = mock<TransactionsRepository>()

    private val fixedToday = LocalDate(2026, 12, 18)

    private fun createViewModel(): ActivityViewModel {
        return ActivityViewModel(
            getActivityOverviewUseCase = GetActivityOverviewUseCase(
                transactionsRepository = transactionsRepository,
            ),
        )
    }

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when no transactions exist in database should emit Empty state`() = runTest {
        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(emptyList())
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(0L)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityIntent.Init(referenceDate = fixedToday))

        val state = viewModel.container.stateFlow.first {
            it.uiState is ActivityState.UiState.Empty
        }
        assertEquals(ActivityState.UiState.Empty, state.uiState)
        assertEquals(fixedToday, state.referenceDate)
    }

    @Test
    fun `when transactions exist should emit Active state with totals and grouped dates`() = runTest {
        val sampleTransactions = listOf(
            TransactionWithCategory(
                id = 1L,
                amount = 28_000.0,
                note = "Kopi Kenangan",
                transactionDate = "2026-12-18",
                createdAt = "2026-12-18T09:42:00Z",
                categoryId = 1L,
                categoryName = "Makanan & Minuman",
                categoryType = TypeCategory.EXPENSE,
                categoryIconResourceName = "ic_food",
            ),
            TransactionWithCategory(
                id = 2L,
                amount = 24_500.0,
                note = "",
                transactionDate = "2026-12-17",
                createdAt = "2026-12-17T08:15:00Z",
                categoryId = 2L,
                categoryName = "Transportasi",
                categoryType = TypeCategory.EXPENSE,
                categoryIconResourceName = "ic_transport",
            ),
            TransactionWithCategory(
                id = 3L,
                amount = 12_500_000.0,
                note = "Gaji Bulanan",
                transactionDate = "2026-12-15",
                createdAt = "2026-12-15T08:00:00Z",
                categoryId = 6L,
                categoryName = "Gaji",
                categoryType = TypeCategory.INCOME,
                categoryIconResourceName = "ic_salary",
            ),
        )

        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(sampleTransactions)
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(8L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(3L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(5L)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityIntent.Init(referenceDate = fixedToday))

        val state = viewModel.container.stateFlow.first {
            it.uiState is ActivityState.UiState.Active
        }
        val activeUiState = assertIs<ActivityState.UiState.Active>(state.uiState)

        assertEquals("Desember 2026", state.periodFilter.periodLabel)
        assertEquals("Bulan berjalan · 3 transaksi", state.periodFilter.periodOptions[0].subtitle)
        assertEquals("Bulan lalu · 5 transaksi", state.periodFilter.periodOptions[1].subtitle)
        assertEquals("12 – 18 Des 2026", state.periodFilter.periodOptions[2].subtitle)
        assertEquals("19 Nov – 18 Des 2026", state.periodFilter.periodOptions[3].subtitle)
        assertEquals(3L, state.currentMonthCount)
        assertEquals(5L, state.previousMonthCount)
        assertEquals(12_500_000.0, activeUiState.totalIncome)
        assertEquals(52_500.0, activeUiState.totalExpense)
        assertEquals(3, activeUiState.transactionGroups.size)

        assertEquals("Hari ini · 18 Des 2026", activeUiState.transactionGroups[0].dateLabel)
        assertEquals(-28_000.0, activeUiState.transactionGroups[0].netAmount)
        assertEquals("09:42", activeUiState.transactionGroups[0].items[0].timeOrDateLabel)

        assertEquals("Kemarin · 17 Des 2026", activeUiState.transactionGroups[1].dateLabel)
        assertEquals("Transportasi", activeUiState.transactionGroups[1].items[0].title)

        assertEquals("15 Des 2026", activeUiState.transactionGroups[2].dateLabel)
        assertEquals(12_500_000.0, activeUiState.transactionGroups[2].netAmount)
    }

    @Test
    fun `search filter reset period switch and custom date range update state properly`() = runTest {
        val decTransactions = listOf(
            TransactionWithCategory(
                id = 1L,
                amount = 28_000.0,
                note = "Kopi Kenangan",
                transactionDate = "2026-12-18",
                createdAt = "2026-12-18T09:42:00Z",
                categoryId = 1L,
                categoryName = "Makanan & Minuman",
                categoryType = TypeCategory.EXPENSE,
                categoryIconResourceName = "ic_food",
            ),
        )
        val novTransactions = listOf(
            TransactionWithCategory(
                id = 10L,
                amount = 500_000.0,
                note = "Bonus Proyek",
                transactionDate = "2026-11-25",
                createdAt = "2026-11-25T10:00:00Z",
                categoryId = 7L,
                categoryName = "Bonus",
                categoryType = TypeCategory.INCOME,
                categoryIconResourceName = "ic_bonus",
            ),
        )

        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(decTransactions)
        every {
            transactionsRepository.getTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(novTransactions)
        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-05", "2026-12-15")
        } returns flowOf(emptyList())
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(2L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(1L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(1L)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityIntent.Init(referenceDate = fixedToday))
        viewModel.container.stateFlow.first { it.uiState is ActivityState.UiState.Active }

        viewModel.onIntent(ActivityIntent.OnSearchQueryChange("Tiket"))
        viewModel.onIntent(ActivityIntent.OnFilterSelected(ActivityState.UiState.Active.Filter.EXPENSE))

        val filteredState = viewModel.container.stateFlow.first { state ->
            val active = state.uiState as? ActivityState.UiState.Active
            active != null &&
                active.searchQuery == "Tiket" &&
                active.selectedFilter == ActivityState.UiState.Active.Filter.EXPENSE
        }
        assertEquals(0, (filteredState.uiState as ActivityState.UiState.Active).filteredGroups.size)

        viewModel.onIntent(ActivityIntent.OnResetSearchAndFilter)
        val resetState = viewModel.container.stateFlow.first { state ->
            val active = state.uiState as? ActivityState.UiState.Active
            active != null &&
                active.searchQuery.isEmpty() &&
                active.selectedFilter == ActivityState.UiState.Active.Filter.ALL
        }
        assertEquals(1, (resetState.uiState as ActivityState.UiState.Active).filteredGroups.size)

        viewModel.onIntent(ActivityIntent.OnSelectPeriodOption(ActivityState.PERIOD_PREVIOUS_MONTH))
        val novState = viewModel.container.stateFlow.first { state ->
            val active = state.uiState as? ActivityState.UiState.Active
            active != null &&
                state.periodFilter.periodLabel == "November 2026" &&
                active.totalIncome == 500_000.0
        }
        assertEquals(500_000.0, (novState.uiState as ActivityState.UiState.Active).totalIncome)

        viewModel.onIntent(
            ActivityIntent.OnCustomDateRangeSelected(
                startDateRaw = "2026-12-05",
                endDateRaw = "2026-12-15",
            ),
        )
        viewModel.onIntent(ActivityIntent.OnApplyCustomDateRange)

        val customEmptyPeriodState = viewModel.container.stateFlow.first { state ->
            val active = state.uiState as? ActivityState.UiState.Active
            active != null &&
                state.periodFilter.periodLabel == "05 – 15 Des 2026" &&
                active.transactionGroups.isEmpty()
        }
        assertEquals("", customEmptyPeriodState.periodFilter.selectedPeriodId)
        assertEquals(0, (customEmptyPeriodState.uiState as ActivityState.UiState.Active).filteredGroups.size)

        viewModel.onIntent(ActivityIntent.OnResetSearchAndFilter)
        val restoredCurrentMonth = viewModel.container.stateFlow.first { state ->
            val active = state.uiState as? ActivityState.UiState.Active
            active != null &&
                state.periodFilter.selectedPeriodId == ActivityState.PERIOD_CURRENT_MONTH &&
                active.transactionGroups.size == 1
        }
        assertEquals("Desember 2026", restoredCurrentMonth.periodFilter.periodLabel)
    }

    @Test
    fun `when repository throws error should emit Error state`() = runTest {
        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flow { throw IllegalStateException("Database failure") }
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(0L)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityIntent.Init(referenceDate = fixedToday))

        val errorState = viewModel.container.stateFlow.first {
            it.uiState is ActivityState.UiState.Error
        }
        assertEquals("Database failure", (errorState.uiState as ActivityState.UiState.Error).message)
    }

    @Test
    fun `navigation and period sheet intents emit expected side effects`() = runTest {
        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(emptyList())
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(0L)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityIntent.Init(referenceDate = fixedToday))
        viewModel.container.stateFlow.first { it.uiState is ActivityState.UiState.Empty }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(ActivityIntent.OnAddTransactionClick)
            assertEquals(ActivitySideEffect.NavigateToAddTransaction, awaitItem())

            viewModel.onIntent(ActivityIntent.OnTransactionItemClick(42L))
            assertEquals(ActivitySideEffect.NavigateToTransactionDetail(42L), awaitItem())

            viewModel.onIntent(ActivityIntent.OnPeriodFilterClick)
            assertEquals(ActivitySideEffect.ShowPeriodFilterSheet, awaitItem())

            cancelAndIgnoreRemainingEvents()
        }
    }
}
