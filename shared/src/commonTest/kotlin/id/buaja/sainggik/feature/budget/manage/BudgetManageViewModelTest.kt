package id.buaja.sainggik.feature.budget.manage

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.domain.model.budgets.Budget
import id.buaja.sainggik.domain.model.budgets.BudgetCycleAllocation
import id.buaja.sainggik.domain.model.budgets.BudgetUpdateParam
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.model.category.Category
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionSummary
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.CategoriesRepository
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.budgets.DeleteBudgetUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetByIdUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetCycleCapacityUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetedCategoryIdsByPeriodUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetDefaultBudgetCycleUseCase
import id.buaja.sainggik.domain.usecase.budgets.SetBudgetsUseCase
import id.buaja.sainggik.domain.usecase.budgets.UpdateBudgetUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesByTypeUseCase
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageIntent
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageSideEffect
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState.IncomeCapacityStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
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
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class BudgetManageViewModelTest {
    private val testDispatcher = UnconfinedTestDispatcher()
    private val categoriesRepository = mock<CategoriesRepository>()
    private val configurationRepository = mock<ConfigurationRepository>()
    private val budgetsRepository = mock<BudgetsRepository>()
    private val transactionsRepository = mock<TransactionsRepository>()

    private val defaultPayday = 25
    private val defaultCycle = DateTimeHelper.getActiveCyclePeriod(payday = defaultPayday)
    private val defaultStartRaw = DateTimeHelper.formatDate(
        date = defaultCycle.startDate,
        outputFormat = DateTimeHelper.Formats.DATE,
    )
    private val defaultEndRaw = DateTimeHelper.formatDate(
        date = defaultCycle.endDate,
        outputFormat = DateTimeHelper.Formats.DATE,
    )

    private val sampleCategories = listOf(
        Category(
            id = 1L,
            name = "Makanan Sehari-hari",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_food",
        ),
        Category(
            id = 2L,
            name = "Bensin",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_transport",
        ),
        Category(
            id = 3L,
            name = "Belanja",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_shopping",
        ),
    )

    private val sampleAllocations = listOf(
        BudgetCycleAllocation(
            budgetId = 10L,
            categoryId = 1L,
            categoryName = "Makanan Sehari-hari",
            amountLimit = 2_900_000.0,
        ),
        BudgetCycleAllocation(
            budgetId = 11L,
            categoryId = 2L,
            categoryName = "Bensin",
            amountLimit = 2_000_000.0,
        ),
    )

    private fun createViewModel(): BudgetManageViewModel {
        return BudgetManageViewModel(
            getCategoriesByTypeUseCase = GetCategoriesByTypeUseCase(
                categoriesRepository = categoriesRepository,
            ),
            getDefaultBudgetCycleUseCase = GetDefaultBudgetCycleUseCase(
                configurationRepository = configurationRepository,
            ),
            getBudgetByIdUseCase = GetBudgetByIdUseCase(
                budgetsRepository = budgetsRepository,
            ),
            getBudgetedCategoryIdsByPeriodUseCase = GetBudgetedCategoryIdsByPeriodUseCase(
                budgetsRepository = budgetsRepository,
            ),
            getBudgetCycleCapacityUseCase = GetBudgetCycleCapacityUseCase(
                transactionsRepository = transactionsRepository,
                budgetsRepository = budgetsRepository,
            ),
            setBudgetsUseCase = SetBudgetsUseCase(
                budgetsRepository = budgetsRepository,
            ),
            updateBudgetUseCase = UpdateBudgetUseCase(
                budgetsRepository = budgetsRepository,
            ),
            deleteBudgetUseCase = DeleteBudgetUseCase(
                budgetsRepository = budgetsRepository,
            ),
        )
    }

    private fun stubDefaultAddMode(
        categories: List<Category> = sampleCategories,
        budgetedCategoryIds: Set<Long> = setOf(1L, 2L),
        totalIncome: Double = 5_000_000.0,
        allocations: List<BudgetCycleAllocation> = sampleAllocations,
    ) {
        everySuspend {
            categoriesRepository.getCategoriesByType(type = TypeCategory.EXPENSE)
        } returns categories
        everySuspend { configurationRepository.getPayday() } returns defaultPayday
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns budgetedCategoryIds
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns flowOf(
            TransactionSummary(
                totalIncome = totalIncome,
                totalExpense = 0.0,
                remainingBalance = totalIncome,
            ),
        )
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns flowOf(allocations)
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
    fun `init add mode loads cycle capacity marks budgeted categories and picks first available`() = runTest {
        stubDefaultAddMode()

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))

        val state = viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }
        assertFalse(state.isEditMode)
        assertEquals(defaultStartRaw, state.startDateRaw)
        assertEquals(defaultEndRaw, state.endDateRaw)
        assertTrue(state.shortRangeLabel.isNotBlank())
        assertTrue((state.cycleDurationDays ?: 0) > 0)
        assertEquals(3L, state.selectedCategoryId)
        assertTrue(state.categories.first { it.id == 1L }.isAlreadyBudgeted)
        assertTrue(state.categories.first { it.id == 2L }.isAlreadyBudgeted)
        assertFalse(state.categories.first { it.id == 3L }.isAlreadyBudgeted)
        assertEquals(5_000_000L, state.cycleIncome)
        assertEquals(4_900_000L, state.totalOtherAllocated)
        assertEquals(100_000L, state.remainingAvailableForBudget)
        assertEquals(IncomeCapacityStatus.AVAILABLE, state.capacityStatus)
        assertFalse(state.isSubmitEnabled)
        assertTrue(state.availableAmountPresets.isEmpty())
    }

    @Test
    fun `init add mode with empty categories emits empty category bottom sheet`() = runTest {
        stubDefaultAddMode(
            categories = emptyList(),
            budgetedCategoryIds = emptySet(),
            allocations = emptyList(),
        )

        val viewModel = createViewModel()
        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
            assertEquals(
                BudgetManageSideEffect.ShowEmptyCategoryBottomSheet,
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `input exceeding remaining blocks submit and use remaining action fixes limit`() = runTest {
        stubDefaultAddMode()

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("500000"))
        val exceededState = viewModel.container.stateFlow.first { it.amountInput == "500000" }
        assertEquals(IncomeCapacityStatus.EXCEEDS_REMAINING, exceededState.capacityStatus)
        assertEquals(400_000L, exceededState.amountShortfall)
        assertTrue(exceededState.isAmountLimitError)
        assertFalse(exceededState.isSubmitEnabled)

        viewModel.onIntent(BudgetManageIntent.OnSubmitClick)
        verifySuspend(mode = VerifyMode.exactly(0)) {
            budgetsRepository.setBudget(any())
        }

        viewModel.onIntent(BudgetManageIntent.OnUseRemainingAmountClick)
        val adjustedState = viewModel.container.stateFlow.first { it.amountInput == "100000" }
        assertEquals(IncomeCapacityStatus.AVAILABLE, adjustedState.capacityStatus)
        assertEquals(0L, adjustedState.remainingAfterInput)
        assertEquals(100, adjustedState.allocationProgressPercent)
        assertFalse(adjustedState.isAmountLimitError)
        assertTrue(adjustedState.isSubmitEnabled)
    }

    @Test
    fun `when income is exhausted submit is blocked and use remaining does nothing`() = runTest {
        stubDefaultAddMode(
            totalIncome = 5_000_000.0,
            allocations = listOf(
                BudgetCycleAllocation(
                    budgetId = 10L,
                    categoryId = 1L,
                    categoryName = "Makanan Sehari-hari",
                    amountLimit = 3_000_000.0,
                ),
                BudgetCycleAllocation(
                    budgetId = 11L,
                    categoryId = 2L,
                    categoryName = "Bensin",
                    amountLimit = 2_000_000.0,
                ),
            ),
        )

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("500000"))
        val exhaustedState = viewModel.container.stateFlow.first { it.amountInput == "500000" }
        assertEquals(IncomeCapacityStatus.EXHAUSTED, exhaustedState.capacityStatus)
        assertEquals(0L, exhaustedState.remainingAvailableForBudget)
        assertTrue(exhaustedState.isAmountLimitError)
        assertFalse(exhaustedState.isSubmitEnabled)
        assertTrue(exhaustedState.availableAmountPresets.isEmpty())

        viewModel.onIntent(BudgetManageIntent.OnUseRemainingAmountClick)
        assertEquals("500000", viewModel.container.stateFlow.value.amountInput)

        viewModel.onIntent(BudgetManageIntent.OnSubmitClick)
        verifySuspend(mode = VerifyMode.exactly(0)) {
            budgetsRepository.setBudget(any())
        }
    }

    @Test
    fun `when cycle has no income submit is blocked`() = runTest {
        stubDefaultAddMode(
            totalIncome = 0.0,
            budgetedCategoryIds = emptySet(),
            allocations = emptyList(),
        )

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("250000"))
        val noIncomeState = viewModel.container.stateFlow.first { it.amountInput == "250000" }
        assertEquals(IncomeCapacityStatus.NO_INCOME, noIncomeState.capacityStatus)
        assertEquals(0L, noIncomeState.remainingAvailableForBudget)
        assertTrue(noIncomeState.isAmountLimitError)
        assertFalse(noIncomeState.isSubmitEnabled)

        viewModel.onIntent(BudgetManageIntent.OnSubmitClick)
        verifySuspend(mode = VerifyMode.exactly(0)) {
            budgetsRepository.setBudget(any())
        }
    }

    @Test
    fun `valid input within remaining filters presets saves budget and navigates back`() = runTest {
        stubDefaultAddMode(
            totalIncome = 5_000_000.0,
            budgetedCategoryIds = setOf(1L),
            allocations = listOf(
                BudgetCycleAllocation(
                    budgetId = 10L,
                    categoryId = 1L,
                    categoryName = "Makanan Sehari-hari",
                    amountLimit = 3_500_000.0,
                ),
            ),
        )
        everySuspend { budgetsRepository.setBudget(any()) } returns 99L

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        val initialState = viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }
        assertEquals(
            listOf(500_000L, 1_000_000L, 1_500_000L),
            initialState.availableAmountPresets.map { it.amount },
        )

        viewModel.onIntent(BudgetManageIntent.OnAmountPresetSelected(1_500_000L))
        viewModel.onIntent(BudgetManageIntent.OnWarningThresholdSelected(90))
        val readyState = viewModel.container.stateFlow.first { it.amountInput == "1500000" }
        assertEquals(IncomeCapacityStatus.AVAILABLE, readyState.capacityStatus)
        assertTrue(readyState.isSubmitEnabled)

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.OnSubmitClick)
            assertEquals(BudgetManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend(mode = VerifyMode.exactly(1)) {
            budgetsRepository.setBudget(
                param = BudgetsParam(
                    categoryId = 2L,
                    startDate = defaultStartRaw,
                    endDate = defaultEndRaw,
                    amountLimit = 1_500_000.0,
                    warningThreshold = 90,
                ),
            )
        }
    }

    @Test
    fun `reactive income update unlocks submit when additional income is recorded`() = runTest {
        val summaryFlow = MutableStateFlow(
            TransactionSummary(
                totalIncome = 0.0,
                totalExpense = 0.0,
                remainingBalance = 0.0,
            ),
        )
        everySuspend {
            categoriesRepository.getCategoriesByType(type = TypeCategory.EXPENSE)
        } returns sampleCategories
        everySuspend { configurationRepository.getPayday() } returns defaultPayday
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns emptySet()
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns summaryFlow
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns flowOf(emptyList())

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("1000000"))

        val beforeIncome = viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }
        assertEquals(IncomeCapacityStatus.NO_INCOME, beforeIncome.capacityStatus)
        assertFalse(beforeIncome.isSubmitEnabled)

        summaryFlow.value = TransactionSummary(
            totalIncome = 3_000_000.0,
            totalExpense = 0.0,
            remainingBalance = 3_000_000.0,
        )

        val afterIncome = viewModel.container.stateFlow.first { it.cycleIncome == 3_000_000L }
        assertEquals(IncomeCapacityStatus.AVAILABLE, afterIncome.capacityStatus)
        assertEquals(3_000_000L, afterIncome.remainingAvailableForBudget)
        assertEquals(2_000_000L, afterIncome.remainingAfterInput)
        assertTrue(afterIncome.isSubmitEnabled)
    }

    @Test
    fun `applying new date range refreshes budgeted categories and income capacity`() = runTest {
        stubDefaultAddMode()

        val newStart = "2027-01-25"
        val newEnd = "2027-02-24"
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = newStart,
                endDate = newEnd,
            )
        } returns emptySet()
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = newStart,
                endDate = newEnd,
            )
        } returns flowOf(
            TransactionSummary(
                totalIncome = 7_500_000.0,
                totalExpense = 0.0,
                remainingBalance = 7_500_000.0,
            ),
        )
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(
                startDate = newStart,
                endDate = newEnd,
            )
        } returns flowOf(emptyList())

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.onIntent(
            BudgetManageIntent.OnDateRangeApplied(
                startDateRaw = newStart,
                endDateRaw = newEnd,
            ),
        )

        val updatedState = viewModel.container.stateFlow.first {
            it.startDateRaw == newStart && it.isIncomeCapacityLoaded
        }
        assertEquals(newEnd, updatedState.endDateRaw)
        assertEquals("25 Jan – 24 Feb", updatedState.shortRangeLabel)
        assertEquals(31, updatedState.cycleDurationDays)
        assertEquals(7_500_000L, updatedState.cycleIncome)
        assertEquals(7_500_000L, updatedState.remainingAvailableForBudget)
        assertTrue(updatedState.otherAllocations.isEmpty())
        assertTrue(updatedState.categories.none { it.isAlreadyBudgeted })
    }

    @Test
    fun `edit mode excludes current budget validates limit updates budget and ignores date changes`() = runTest {
        val editStart = "2027-01-25"
        val editEnd = "2027-02-24"
        everySuspend {
            categoriesRepository.getCategoriesByType(type = TypeCategory.EXPENSE)
        } returns sampleCategories
        everySuspend { budgetsRepository.getBudgetById(id = 10L) } returns Budget(
            id = 10L,
            categoryId = 1L,
            startDate = editStart,
            endDate = editEnd,
            amountLimit = 2_900_000.0,
            warningThreshold = 80,
            createdAt = "2027-01-25T08:00:00Z",
        )
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = editStart,
                endDate = editEnd,
            )
        } returns flowOf(
            TransactionSummary(
                totalIncome = 5_000_000.0,
                totalExpense = 0.0,
                remainingBalance = 5_000_000.0,
            ),
        )
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(
                startDate = editStart,
                endDate = editEnd,
            )
        } returns flowOf(sampleAllocations)
        everySuspend { budgetsRepository.editBudget(any()) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = 10L))

        val editState = viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }
        assertTrue(editState.isEditMode)
        assertEquals("2900000", editState.amountInput)
        assertEquals(1, editState.otherAllocations.size)
        assertEquals(11L, editState.otherAllocations.first().budgetId)
        assertEquals(2_000_000L, editState.totalOtherAllocated)
        assertEquals(3_000_000L, editState.remainingAvailableForBudget)
        assertEquals(IncomeCapacityStatus.AVAILABLE, editState.capacityStatus)

        viewModel.onIntent(BudgetManageIntent.OnDateRangeApplied("2027-03-01", "2027-03-31"))
        assertEquals(editStart, viewModel.container.stateFlow.value.startDateRaw)

        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("3100000"))
        val exceededEditState = viewModel.container.stateFlow.first { it.amountInput == "3100000" }
        assertEquals(IncomeCapacityStatus.EXCEEDS_REMAINING, exceededEditState.capacityStatus)
        assertFalse(exceededEditState.isSubmitEnabled)

        viewModel.onIntent(BudgetManageIntent.OnSubmitClick)
        verifySuspend(mode = VerifyMode.exactly(0)) {
            budgetsRepository.editBudget(any())
        }

        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("3000000"))
        viewModel.container.stateFlow.first { it.amountInput == "3000000" }
        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.OnSubmitClick)
            assertEquals(BudgetManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend(mode = VerifyMode.exactly(1)) {
            budgetsRepository.editBudget(
                param = BudgetUpdateParam(
                    id = 10L,
                    categoryId = 1L,
                    startDate = editStart,
                    endDate = editEnd,
                    amountLimit = 3_000_000.0,
                    warningThreshold = 80,
                ),
            )
        }
    }

    @Test
    fun `record income uses today when inside cycle and start date when outside cycle`() = runTest {
        stubDefaultAddMode()

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        val todayRaw = DateTimeHelper.formatDate(
            date = DateTimeHelper.getCurrentLocalDate(),
            outputFormat = DateTimeHelper.Formats.DATE,
        )

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.OnRecordIncomeClick)
            assertEquals(
                BudgetManageSideEffect.NavigateToRecordIncome(initialDateRaw = todayRaw),
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }

        val futureStart = "2028-01-25"
        val futureEnd = "2028-02-24"
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(futureStart, futureEnd)
        } returns emptySet()
        every {
            transactionsRepository.getSummaryTransactionByDateRange(futureStart, futureEnd)
        } returns flowOf(TransactionSummary(0.0, 0.0, 0.0))
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(futureStart, futureEnd)
        } returns flowOf(emptyList())

        viewModel.onIntent(BudgetManageIntent.OnDateRangeApplied(futureStart, futureEnd))
        viewModel.container.stateFlow.first { it.startDateRaw == futureStart && it.isIncomeCapacityLoaded }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.OnRecordIncomeClick)
            assertEquals(
                BudgetManageSideEffect.NavigateToRecordIncome(initialDateRaw = futureStart),
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `category guard sanitization date picker and navigation side effects work properly`() = runTest {
        stubDefaultAddMode()

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.onIntent(BudgetManageIntent.OnCategorySelected(1L))
        assertEquals(3L, viewModel.container.stateFlow.value.selectedCategoryId)

        viewModel.onIntent(BudgetManageIntent.OnAmountChanged("00ab123456789012345"))
        val sanitizedState = viewModel.container.stateFlow.first { it.amountInput == "123456789012" }
        assertEquals("123456789012", sanitizedState.amountInput)

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.OnStartDateClick)
            assertEquals(
                BudgetManageSideEffect.ShowDateRangeBottomSheet(DateRangeField.START),
                awaitItem(),
            )

            viewModel.onIntent(BudgetManageIntent.OnEndDateClick)
            assertEquals(
                BudgetManageSideEffect.ShowDateRangeBottomSheet(DateRangeField.END),
                awaitItem(),
            )

            viewModel.onIntent(BudgetManageIntent.OnAdjustOtherBudgetsClick)
            assertEquals(BudgetManageSideEffect.NavigateBack, awaitItem())

            viewModel.onIntent(BudgetManageIntent.OnAddCategoryClick)
            assertEquals(BudgetManageSideEffect.NavigateToAddCategory, awaitItem())

            viewModel.onIntent(BudgetManageIntent.OnBackClick)
            assertEquals(BudgetManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `delete confirmation and confirm delete remove budget and navigate back`() = runTest {
        val editStart = "2027-01-25"
        val editEnd = "2027-02-24"
        everySuspend {
            categoriesRepository.getCategoriesByType(type = TypeCategory.EXPENSE)
        } returns sampleCategories
        everySuspend { budgetsRepository.getBudgetById(id = 10L) } returns Budget(
            id = 10L,
            categoryId = 1L,
            startDate = editStart,
            endDate = editEnd,
            amountLimit = 2_000_000.0,
            warningThreshold = 80,
            createdAt = "2027-01-25T08:00:00Z",
        )
        every {
            transactionsRepository.getSummaryTransactionByDateRange(editStart, editEnd)
        } returns flowOf(TransactionSummary(5_000_000.0, 0.0, 5_000_000.0))
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(editStart, editEnd)
        } returns flowOf(emptyList())
        everySuspend { budgetsRepository.deleteBudget(id = 10L) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetManageIntent.Init(budgetId = 10L))
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetManageIntent.OnDeleteClick)
            assertEquals(
                BudgetManageSideEffect.ShowDeleteBudgetConfirmationBottomSheet(
                    categoryName = "Makanan Sehari-hari",
                    startDateLabel = "25 Jan 2027",
                    endDateLabel = "24 Feb 2027",
                ),
                awaitItem(),
            )

            viewModel.onIntent(BudgetManageIntent.OnConfirmDeleteBudget)
            assertEquals(BudgetManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend(mode = VerifyMode.exactly(1)) {
            budgetsRepository.deleteBudget(id = 10L)
        }
    }

    @Test
    fun `capacity flow error and save failure emit appropriate error bottom sheets`() = runTest {
        everySuspend {
            categoriesRepository.getCategoriesByType(type = TypeCategory.EXPENSE)
        } returns sampleCategories
        everySuspend { configurationRepository.getPayday() } returns defaultPayday
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(defaultStartRaw, defaultEndRaw)
        } returns emptySet()
        every {
            transactionsRepository.getSummaryTransactionByDateRange(defaultStartRaw, defaultEndRaw)
        } returns flow { throw IllegalStateException("DB error") }
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(defaultStartRaw, defaultEndRaw)
        } returns flowOf(emptyList())

        val errorViewModel = createViewModel()
        errorViewModel.container.sideEffectFlow.test {
            errorViewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
            assertEquals(
                BudgetManageSideEffect.ShowErrorBottomSheet(ErrorType.LOAD_BUDGET),
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }
        assertFalse(errorViewModel.container.stateFlow.value.isIncomeCapacityLoaded)
        assertFalse(errorViewModel.container.stateFlow.value.isSubmitEnabled)

        stubDefaultAddMode()
        everySuspend { budgetsRepository.setBudget(any()) } throws IllegalStateException("Save error")

        val saveErrorViewModel = createViewModel()
        saveErrorViewModel.onIntent(BudgetManageIntent.Init(budgetId = null))
        saveErrorViewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }
        saveErrorViewModel.onIntent(BudgetManageIntent.OnAmountChanged("100000"))
        saveErrorViewModel.container.stateFlow.first { it.isSubmitEnabled }

        saveErrorViewModel.container.sideEffectFlow.test {
            saveErrorViewModel.onIntent(BudgetManageIntent.OnSubmitClick)
            assertEquals(
                BudgetManageSideEffect.ShowErrorBottomSheet(ErrorType.SAVE_BUDGET),
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }
        assertFalse(saveErrorViewModel.container.stateFlow.value.isSubmitting)
    }
}
