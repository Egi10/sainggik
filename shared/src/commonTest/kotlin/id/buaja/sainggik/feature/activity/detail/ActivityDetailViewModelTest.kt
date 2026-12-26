package id.buaja.sainggik.feature.activity.detail

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryGroup
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionWithCategory
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.transactions.DeleteTransactionsByIdUseCase
import id.buaja.sainggik.domain.usecase.transactions.GetTransactionDetailUseCase
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailSideEffect
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ActivityDetailViewModelTest {
    private val testDispatcher = UnconfinedTestDispatcher()
    private val transactionsRepository = mock<TransactionsRepository>()
    private val budgetsRepository = mock<BudgetsRepository>()

    private val sampleExpenseTransaction = TransactionWithCategory(
        id = 10L,
        amount = 28_000.0,
        note = "Kopi Kenangan",
        transactionDate = "2026-12-18",
        createdAt = "2026-12-18T09:42:00Z",
        categoryId = 1L,
        categoryName = "Makanan & Minuman",
        categoryType = TypeCategory.EXPENSE,
        categoryIconResourceName = "ic_food",
    )

    private val sampleIncomeTransaction = TransactionWithCategory(
        id = 11L,
        amount = 8_500_000.0,
        note = "",
        transactionDate = "2026-12-15",
        createdAt = "2026-12-15T08:00:00Z",
        categoryId = 6L,
        categoryName = "Gaji",
        categoryType = TypeCategory.INCOME,
        categoryIconResourceName = "ic_salary",
    )

    private val sampleBudgetGroups = listOf(
        BudgetSummaryGroup(
            startDate = "01 Des 2026",
            endDate = "31 Des 2026",
            rawStartDate = "2026-12-01",
            rawEndDate = "2026-12-31",
            categories = listOf(
                BudgetSummaryCategory(
                    budgetId = 5L,
                    categoryId = 1L,
                    name = "Makanan & Minuman",
                    iconResourceName = "ic_food",
                    budgetAmount = 1_500_000.0,
                    remainingAmount = 225_000.0,
                    spentAmount = 1_275_000.0,
                    progress = 85,
                    warningThreshold = 80,
                ),
            ),
        ),
    )

    private fun createViewModel(): ActivityDetailViewModel {
        return ActivityDetailViewModel(
            getTransactionDetailUseCase = GetTransactionDetailUseCase(
                transactionsRepository = transactionsRepository,
                budgetsRepository = budgetsRepository,
            ),
            deleteTransactionsByIdUseCase = DeleteTransactionsByIdUseCase(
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
    fun init_loadsExpenseTransactionWithMatchingBudgetImpact() = runTest {
        every {
            transactionsRepository.getTransactionDetailById(10L)
        } returns flowOf(sampleExpenseTransaction)
        every {
            budgetsRepository.getBudgetSummaries()
        } returns flowOf(sampleBudgetGroups)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityDetailIntent.Init(transactionId = 10L))

        val state = viewModel.container.stateFlow.first {
            it.uiState is ActivityDetailState.UiState.Loaded
        }
        val loaded = assertIs<ActivityDetailState.UiState.Loaded>(state.uiState)

        assertEquals(10L, loaded.id)
        assertEquals(TypeCategory.EXPENSE, loaded.type)
        assertFalse(loaded.isIncome)
        assertEquals(28_000.0, loaded.amount)
        assertEquals("Kopi Kenangan", loaded.title)
        assertEquals("18 Des 2026 · 09:42", loaded.dateTimeLabel)
        assertEquals("18 Des 2026", loaded.transactionDateLabel)
        assertEquals("Makanan & Minuman", loaded.categoryName)

        val impact = assertNotNull(loaded.budgetImpact)
        assertEquals(5L, impact.budgetId)
        assertEquals(85, impact.progress)
        assertEquals(1_275_000.0, impact.spentAmount)
        assertEquals(1_500_000.0, impact.budgetAmount)
        assertEquals(ActivityDetailState.BudgetImpact.Status.WARNING, impact.status)
    }

    @Test
    fun init_loadsIncomeTransactionWithoutBudgetImpactAndFallsBackTitleToCategory() = runTest {
        every {
            transactionsRepository.getTransactionDetailById(11L)
        } returns flowOf(sampleIncomeTransaction)
        every {
            budgetsRepository.getBudgetSummaries()
        } returns flowOf(sampleBudgetGroups)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityDetailIntent.Init(transactionId = 11L))

        val state = viewModel.container.stateFlow.first {
            it.uiState is ActivityDetailState.UiState.Loaded
        }
        val loaded = assertIs<ActivityDetailState.UiState.Loaded>(state.uiState)

        assertTrue(loaded.isIncome)
        assertEquals("Gaji", loaded.title)
        assertNull(loaded.budgetImpact)
    }

    @Test
    fun init_missingTransactionTransitionsToErrorState() = runTest {
        every {
            transactionsRepository.getTransactionDetailById(999L)
        } returns flowOf(null)
        every {
            budgetsRepository.getBudgetSummaries()
        } returns flowOf(emptyList())

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityDetailIntent.Init(transactionId = 999L))

        val state = viewModel.container.stateFlow.first {
            it.uiState is ActivityDetailState.UiState.Error
        }
        assertIs<ActivityDetailState.UiState.Error>(state.uiState)
    }

    @Test
    fun actions_emitBackShareEditAndDeleteConfirmationSideEffects() = runTest {
        every {
            transactionsRepository.getTransactionDetailById(10L)
        } returns flowOf(sampleExpenseTransaction)
        every {
            budgetsRepository.getBudgetSummaries()
        } returns flowOf(sampleBudgetGroups)
        everySuspend {
            transactionsRepository.deleteTransaction(10L)
        } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityDetailIntent.Init(transactionId = 10L))
        viewModel.container.stateFlow.first { it.uiState is ActivityDetailState.UiState.Loaded }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(ActivityDetailIntent.OnBackClick)
            assertEquals(ActivityDetailSideEffect.NavigateBack, awaitItem())

            viewModel.onIntent(ActivityDetailIntent.OnEditClick)
            assertEquals(ActivityDetailSideEffect.NavigateToEditTransaction(10L), awaitItem())

            viewModel.onIntent(ActivityDetailIntent.OnShareClick)
            val shareEffect = assertIs<ActivityDetailSideEffect.ShareTransaction>(awaitItem())
            assertTrue(shareEffect.shareText.contains("Kopi Kenangan"))
            assertTrue(shareEffect.shareText.contains("Makanan & Minuman"))
            assertTrue(shareEffect.shareText.contains("28.000"))

            viewModel.onIntent(ActivityDetailIntent.OnDeleteClick)
            val confirmEffect = assertIs<ActivityDetailSideEffect.ShowDeleteConfirmationBottomSheet>(
                awaitItem(),
            )
            assertEquals("Kopi Kenangan", confirmEffect.title)
            assertTrue(confirmEffect.amountFormatted.contains("28.000"))

            viewModel.onIntent(ActivityDetailIntent.OnConfirmDelete)
            assertEquals(ActivityDetailSideEffect.NavigateBack, awaitItem())

            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend {
            transactionsRepository.deleteTransaction(id = 10L)
        }
    }

    @Test
    fun confirmDeleteFailure_emitsDeleteErrorSideEffect() = runTest {
        every {
            transactionsRepository.getTransactionDetailById(10L)
        } returns flowOf(sampleExpenseTransaction)
        every {
            budgetsRepository.getBudgetSummaries()
        } returns flowOf(emptyList())
        everySuspend {
            transactionsRepository.deleteTransaction(10L)
        } throws IllegalStateException("delete failed")

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityDetailIntent.Init(transactionId = 10L))
        viewModel.container.stateFlow.first { it.uiState is ActivityDetailState.UiState.Loaded }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(ActivityDetailIntent.OnConfirmDelete)
            assertEquals(ActivityDetailSideEffect.ShowDeleteErrorBottomSheet, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        assertFalse(viewModel.container.stateFlow.value.isDeleting)
    }

    @Test
    fun externalDeletion_navigatesBackAutomatically() = runTest {
        val transactionFlow = MutableStateFlow<TransactionWithCategory?>(sampleExpenseTransaction)
        every {
            transactionsRepository.getTransactionDetailById(10L)
        } returns transactionFlow
        every {
            budgetsRepository.getBudgetSummaries()
        } returns flowOf(emptyList())

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityDetailIntent.Init(transactionId = 10L))
        viewModel.container.stateFlow.first { it.uiState is ActivityDetailState.UiState.Loaded }

        viewModel.container.sideEffectFlow.test {
            transactionFlow.value = null
            assertEquals(ActivityDetailSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
