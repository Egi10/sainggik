package id.buaja.sainggik.feature.activity.manage

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import id.buaja.sainggik.domain.model.category.Category
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.Transaction
import id.buaja.sainggik.domain.model.transactions.TransactionsParam
import id.buaja.sainggik.domain.model.transactions.TransactionsUpdateParam
import id.buaja.sainggik.domain.repository.CategoriesRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesUseCase
import id.buaja.sainggik.domain.usecase.transactions.DeleteTransactionsByIdUseCase
import id.buaja.sainggik.domain.usecase.transactions.GetTransactionsByIdUseCase
import id.buaja.sainggik.domain.usecase.transactions.SetTransactionsUseCase
import id.buaja.sainggik.domain.usecase.transactions.UpdateTransactionsUseCase
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageSideEffect
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageSideEffect.ShowErrorBottomSheet.ErrorType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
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
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ActivityManageViewModelTest {
    private val testDispatcher = UnconfinedTestDispatcher()
    private val categoriesRepository = mock<CategoriesRepository>()
    private val transactionsRepository = mock<TransactionsRepository>()

    private val fixedToday = LocalDate(2026, 12, 18)

    private val sampleCategories = listOf(
        Category(
            id = 1L,
            name = "Makanan & Minuman",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_food",
        ),
        Category(
            id = 2L,
            name = "Transportasi",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_transport",
        ),
        Category(
            id = 6L,
            name = "Gaji",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_salary",
        ),
        Category(
            id = 7L,
            name = "Bonus",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_bonus",
        ),
    )

    private fun createViewModel(): ActivityManageViewModel {
        return ActivityManageViewModel(
            getCategoriesUseCase = GetCategoriesUseCase(
                categoriesRepository = categoriesRepository,
            ),
            getTransactionsByIdUseCase = GetTransactionsByIdUseCase(
                transactionsRepository = transactionsRepository,
            ),
            setTransactionsUseCase = SetTransactionsUseCase(
                transactionsRepository = transactionsRepository,
            ),
            updateTransactionsUseCase = UpdateTransactionsUseCase(
                transactionsRepository = transactionsRepository,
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
    fun `init add mode loads categories sets default date and selects first expense category`() = runTest {
        every { categoriesRepository.getAllCategory() } returns flowOf(sampleCategories)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityManageIntent.Init(referenceDate = fixedToday))

        val state = viewModel.container.stateFlow.first { it.categories.isNotEmpty() }
        assertFalse(state.isEditMode)
        assertEquals(TypeCategory.EXPENSE, state.selectedType)
        assertEquals(1L, state.selectedCategoryId)
        assertEquals(2, state.filteredCategories.size)
        assertEquals("2026-12-18", state.dateRaw)
        assertEquals("18 Des 2026", state.dateLabel)
        assertFalse(state.isSubmitEnabled)
    }

    @Test
    fun `switching type to income updates categories presets and additive nominal chips`() = runTest {
        every { categoriesRepository.getAllCategory() } returns flowOf(sampleCategories)

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityManageIntent.Init(referenceDate = fixedToday))
        viewModel.container.stateFlow.first { it.categories.isNotEmpty() }

        viewModel.onIntent(ActivityManageIntent.OnAmountChanged("0045000"))
        val afterAmount = viewModel.container.stateFlow.first { it.amountInput == "45000" }
        assertTrue(afterAmount.isSubmitEnabled)

        viewModel.onIntent(ActivityManageIntent.OnAmountPresetAdded(10_000L))
        val afterPresetAdd = viewModel.container.stateFlow.first { it.amountInput == "55000" }
        assertEquals("55000", afterPresetAdd.amountInput)

        viewModel.onIntent(ActivityManageIntent.OnTypeSelected(TypeCategory.INCOME))
        val incomeState = viewModel.container.stateFlow.first { it.selectedType == TypeCategory.INCOME }
        assertEquals(6L, incomeState.selectedCategoryId)
        assertEquals(2, incomeState.filteredCategories.size)
        assertEquals(listOf("+100 rb", "+500 rb", "+1 jt"), incomeState.amountPresets.map { it.label })
    }

    @Test
    fun `submitting new transaction saves to repository and navigates back`() = runTest {
        every { categoriesRepository.getAllCategory() } returns flowOf(sampleCategories)
        everySuspend { transactionsRepository.setTransactions(any()) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityManageIntent.Init(referenceDate = fixedToday))
        viewModel.container.stateFlow.first { it.categories.isNotEmpty() }

        viewModel.onIntent(ActivityManageIntent.OnAmountChanged("45000"))
        viewModel.onIntent(ActivityManageIntent.OnCategorySelected(2L))
        viewModel.onIntent(ActivityManageIntent.OnDateSelected("2026-12-20"))
        viewModel.onIntent(ActivityManageIntent.OnNoteChanged("  Makan siang  "))

        viewModel.container.stateFlow.first {
            it.amountInput == "45000" &&
                it.selectedCategoryId == 2L &&
                it.dateRaw == "2026-12-20" &&
                it.note == "  Makan siang  "
        }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(ActivityManageIntent.OnSubmitClick)
            assertEquals(ActivityManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend {
            transactionsRepository.setTransactions(
                param = TransactionsParam(
                    amount = 45_000.0,
                    categoryId = 2L,
                    note = "Makan siang",
                    transactionDate = "2026-12-20",
                ),
            )
        }
    }

    @Test
    fun `edit mode loads transaction derives income type updates and supports delete`() = runTest {
        every { categoriesRepository.getAllCategory() } returns flowOf(sampleCategories)
        everySuspend { transactionsRepository.getTransactionsById(99L) } returns Transaction(
            id = 99L,
            amount = 8_500_000.0,
            categoryId = 6L,
            note = "Gaji bulan Desember",
            transactionDate = "2026-12-15",
        )
        everySuspend { transactionsRepository.updateTransaction(any()) } returns Unit
        everySuspend { transactionsRepository.deleteTransaction(99L) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(
            ActivityManageIntent.Init(
                transactionId = 99L,
                referenceDate = fixedToday,
            ),
        )

        val loaded = viewModel.container.stateFlow.first {
            it.isEditMode &&
                it.selectedType == TypeCategory.INCOME &&
                it.selectedCategoryId == 6L &&
                it.amountInput == "8500000"
        }
        assertEquals("15 Des 2026", loaded.dateLabel)
        assertEquals("Gaji bulan Desember", loaded.note)

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(ActivityManageIntent.OnSubmitClick)
            assertEquals(ActivityManageSideEffect.NavigateBack, awaitItem())

            viewModel.onIntent(ActivityManageIntent.OnDeleteClick)
            assertEquals(
                ActivityManageSideEffect.ShowDeleteConfirmationBottomSheet(
                    categoryName = "Gaji",
                    dateLabel = "15 Des 2026",
                ),
                awaitItem(),
            )

            viewModel.onIntent(ActivityManageIntent.OnConfirmDeleteTransaction)
            assertEquals(ActivityManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend {
            transactionsRepository.updateTransaction(
                param = TransactionsUpdateParam(
                    id = 99L,
                    amount = 8_500_000.0,
                    categoryId = 6L,
                    note = "Gaji bulan Desember",
                    transactionDate = "2026-12-15",
                ),
            )
            transactionsRepository.deleteTransaction(id = 99L)
        }
    }

    @Test
    fun `save failure emits save error bottom sheet side effect`() = runTest {
        every { categoriesRepository.getAllCategory() } returns flowOf(sampleCategories)
        everySuspend {
            transactionsRepository.setTransactions(any())
        } throws IllegalStateException("Insert failed")

        val viewModel = createViewModel()
        viewModel.onIntent(ActivityManageIntent.Init(referenceDate = fixedToday))
        viewModel.container.stateFlow.first { it.categories.isNotEmpty() }

        viewModel.onIntent(ActivityManageIntent.OnAmountChanged("20000"))
        viewModel.container.stateFlow.first { it.amountInput == "20000" }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(ActivityManageIntent.OnSubmitClick)
            assertEquals(
                ActivityManageSideEffect.ShowErrorBottomSheet(
                    type = ErrorType.SAVE_TRANSACTION,
                ),
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `init with initialType income and initialDateRaw preselects income category and date`() = runTest {
        every { categoriesRepository.getAllCategory() } returns flowOf(sampleCategories)

        val viewModel = createViewModel()
        viewModel.onIntent(
            ActivityManageIntent.Init(
                referenceDate = fixedToday,
                initialType = TypeCategory.INCOME,
                initialDateRaw = "2027-01-25",
            ),
        )

        val state = viewModel.container.stateFlow.first { it.categories.isNotEmpty() }
        assertEquals(TypeCategory.INCOME, state.selectedType)
        assertEquals(6L, state.selectedCategoryId)
        assertEquals("2027-01-25", state.dateRaw)
        assertEquals("25 Jan 2027", state.dateLabel)
    }
}
