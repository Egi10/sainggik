package id.buaja.sainggik.feature.budget.bulk

import androidx.lifecycle.viewModelScope
import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.sequentiallyReturns
import dev.mokkery.answering.throws
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.domain.model.budgets.BudgetCycleAllocation
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.model.category.Category
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionSummary
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.CategoriesRepository
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetCycleCapacityUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetedCategoryIdsByPeriodUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetDefaultBudgetCycleUseCase
import id.buaja.sainggik.domain.usecase.budgets.SetMultipleBudgetsUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesByTypeUseCase
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageIntent
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageSideEffect
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.BulkMode
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.IncomeCapacityStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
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
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class BudgetBulkManageViewModelTest {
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
        Category(id = 1L, name = "Makanan Sehari-hari", type = TypeCategory.EXPENSE, iconResourceName = "ic_food"),
        Category(id = 2L, name = "Bensin & Transportasi", type = TypeCategory.EXPENSE, iconResourceName = "ic_transport"),
        Category(id = 3L, name = "Tagihan & Utilitas", type = TypeCategory.EXPENSE, iconResourceName = "ic_bills"),
        Category(id = 4L, name = "Belanja", type = TypeCategory.EXPENSE, iconResourceName = "ic_shopping"),
    )

    private var activeViewModel: BudgetBulkManageViewModel? = null

    private fun createViewModel(): BudgetBulkManageViewModel {
        return BudgetBulkManageViewModel(
            getCategoriesByTypeUseCase = GetCategoriesByTypeUseCase(categoriesRepository),
            getDefaultBudgetCycleUseCase = GetDefaultBudgetCycleUseCase(configurationRepository),
            getBudgetedCategoryIdsByPeriodUseCase = GetBudgetedCategoryIdsByPeriodUseCase(budgetsRepository),
            getBudgetCycleCapacityUseCase = GetBudgetCycleCapacityUseCase(
                transactionsRepository = transactionsRepository,
                budgetsRepository = budgetsRepository,
            ),
            setMultipleBudgetsUseCase = SetMultipleBudgetsUseCase(budgetsRepository),
        ).also { activeViewModel = it }
    }

    private fun stubDefaults(
        categories: List<Category> = sampleCategories,
        budgetedCategoryIds: Set<Long> = emptySet(),
        totalIncome: Double = 5_000_000.0,
        existingAllocations: List<BudgetCycleAllocation> = emptyList(),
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
        } returns flowOf(existingAllocations)
    }

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        activeViewModel?.viewModelScope?.cancel()
        activeViewModel = null
        Dispatchers.resetMain()
    }

    @Test
    fun `init loads categories cycle and income capacity`() = runTest {
        stubDefaults(budgetedCategoryIds = setOf(4L))
        val viewModel = createViewModel()

        viewModel.onIntent(BudgetBulkManageIntent.Init)

        val state = viewModel.container.stateFlow.first {
            it.isIncomeCapacityLoaded && it.items.isNotEmpty()
        }
        assertEquals(4, state.items.size)
        assertTrue(state.items.first { it.categoryId == 4L }.isAlreadyBudgeted)
        assertEquals(5_000_000L, state.cycleIncome)
        assertEquals(IncomeCapacityStatus.SUFFICIENT, state.capacityStatus)
        assertFalse(state.isSubmitEnabled)
    }

    @Test
    fun `empty categories emits ShowEmptyCategoryBottomSheet`() = runTest {
        stubDefaults(categories = emptyList())
        val viewModel = createViewModel()

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetBulkManageIntent.Init)
            assertEquals(BudgetBulkManageSideEffect.ShowEmptyCategoryBottomSheet, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `toggle select all only selects non budgeted categories and toggles back`() = runTest {
        stubDefaults(budgetedCategoryIds = setOf(4L))
        val viewModel = createViewModel()

        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnToggleSelectAll)
        val allSelected = viewModel.container.stateFlow.first { it.areAllSelectableSelected }
        assertEquals(3, allSelected.selectedCount)
        assertFalse(allSelected.items.first { it.categoryId == 4L }.isSelected)

        viewModel.onIntent(BudgetBulkManageIntent.OnToggleSelectAll)
        val cleared = viewModel.container.stateFlow.first { it.selectedCount == 0 }
        assertFalse(cleared.areAllSelectableSelected)
    }

    @Test
    fun `exceeding income marks overflow item with exact remaining limit and disables submit`() = runTest {
        stubDefaults(totalIncome = 5_000_000.0)
        val viewModel = createViewModel()

        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 1L, value = "2500000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 2L, value = "1200000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 3L, value = "1200000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 4L, value = "800000"))

        val state = viewModel.container.stateFlow.first {
            it.capacityStatus == IncomeCapacityStatus.EXCEEDS_AVAILABLE
        }
        assertEquals(5_700_000L, state.totalSelectedAmount)
        assertEquals(700_000L, state.amountShortfall)
        assertEquals(mapOf(4L to 100_000L), state.itemOverflowLimits)
        assertFalse(state.isSubmitEnabled)

        viewModel.onIntent(BudgetBulkManageIntent.OnSubmitClick)
        verifySuspend(VerifyMode.not) {
            budgetsRepository.setBudget(param = any())
        }
    }

    @Test
    fun `valid selection saves all selected budgets with shared cycle and threshold`() = runTest {
        stubDefaults(totalIncome = 5_000_000.0)
        everySuspend {
            budgetsRepository.setBudget(param = any())
        } sequentiallyReturns listOf(10L, 11L, 12L)

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 1L, value = "2000000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 2L, value = "1000000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 3L, value = "1200000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnWarningThresholdSelected(threshold = 90))

        val readyState = viewModel.container.stateFlow.first { it.isSubmitEnabled }
        assertEquals(4_200_000L, readyState.totalSelectedAmount)
        assertEquals(800_000L, readyState.remainingAfterSelection)
        assertEquals(84, readyState.allocationProgressPercent)

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetBulkManageIntent.OnSubmitClick)
            assertEquals(BudgetBulkManageSideEffect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        verifySuspend {
            budgetsRepository.setBudget(
                param = BudgetsParam(
                    categoryId = 1L,
                    startDate = defaultStartRaw,
                    endDate = defaultEndRaw,
                    amountLimit = 2_000_000.0,
                    warningThreshold = 90,
                ),
            )
            budgetsRepository.setBudget(
                param = BudgetsParam(
                    categoryId = 2L,
                    startDate = defaultStartRaw,
                    endDate = defaultEndRaw,
                    amountLimit = 1_000_000.0,
                    warningThreshold = 90,
                ),
            )
            budgetsRepository.setBudget(
                param = BudgetsParam(
                    categoryId = 3L,
                    startDate = defaultStartRaw,
                    endDate = defaultEndRaw,
                    amountLimit = 1_200_000.0,
                    warningThreshold = 90,
                ),
            )
        }
    }

    @Test
    fun `selected category with zero amount disables submit`() = runTest {
        stubDefaults(totalIncome = 5_000_000.0)
        val viewModel = createViewModel()

        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 1L, value = "1000000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnToggleCategory(categoryId = 2L))

        val state = viewModel.container.stateFlow.first { it.selectedCount == 2 }
        assertTrue(state.hasZeroAmountSelectedItem)
        assertFalse(state.isSubmitEnabled)
    }

    @Test
    fun `reactive income update unlocks previously exceeded selection`() = runTest {
        val incomeFlow = MutableStateFlow(
            TransactionSummary(
                totalIncome = 3_000_000.0,
                totalExpense = 0.0,
                remainingBalance = 3_000_000.0,
            ),
        )
        stubDefaults()
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = defaultStartRaw,
                endDate = defaultEndRaw,
            )
        } returns incomeFlow

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 1L, value = "2000000"))
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 2L, value = "2000000"))

        val exceeded = viewModel.container.stateFlow.first {
            it.capacityStatus == IncomeCapacityStatus.EXCEEDS_AVAILABLE
        }
        assertFalse(exceeded.isSubmitEnabled)

        incomeFlow.value = TransactionSummary(
            totalIncome = 5_000_000.0,
            totalExpense = 0.0,
            remainingBalance = 5_000_000.0,
        )

        val sufficient = viewModel.container.stateFlow.first {
            it.capacityStatus == IncomeCapacityStatus.SUFFICIENT
        }
        assertTrue(sufficient.isSubmitEnabled)
        assertEquals(1_000_000L, sufficient.remainingAfterSelection)
    }

    @Test
    fun `record income and date picker actions emit expected side effects`() = runTest {
        stubDefaults()
        val viewModel = createViewModel()
        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetBulkManageIntent.OnStartDateClick)
            assertEquals(
                BudgetBulkManageSideEffect.ShowDateRangeBottomSheet(DateRangeField.START),
                awaitItem(),
            )

            viewModel.onIntent(BudgetBulkManageIntent.OnRecordIncomeClick)
            val recordEffect = awaitItem()
            assertTrue(recordEffect is BudgetBulkManageSideEffect.NavigateToRecordIncome)
            assertTrue(recordEffect.initialDateRaw.isNotBlank())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `submit failure emits save error side effect`() = runTest {
        stubDefaults()
        everySuspend {
            budgetsRepository.setBudget(param = any())
        } throws RuntimeException("DB error")

        val viewModel = createViewModel()
        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }
        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 1L, value = "1000000"))

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(BudgetBulkManageIntent.OnSubmitClick)
            assertEquals(
                BudgetBulkManageSideEffect.ShowErrorBottomSheet(ErrorType.SAVE_BUDGETS),
                awaitItem(),
            )
            cancelAndIgnoreRemainingEvents()
        }
        assertFalse(viewModel.container.stateFlow.value.isSubmitting)
    }

    @Test
    fun `partial already budgeted exposes active limits and stacked allocation percent`() = runTest {
        stubDefaults(
            budgetedCategoryIds = setOf(1L, 2L),
            totalIncome = 5_000_000.0,
            existingAllocations = listOf(
                BudgetCycleAllocation(10L, 1L, "Makanan Sehari-hari", 1_500_000.0),
                BudgetCycleAllocation(11L, 2L, "Bensin & Transportasi", 1_000_000.0),
            ),
        )
        val viewModel = createViewModel()
        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 3L, value = "1200000"))

        val state = viewModel.container.stateFlow.first { it.selectedCount == 1 }
        assertTrue(state.hasAlreadyBudgetedCategories)
        assertFalse(state.isAllCategoriesBudgeted)
        assertEquals(2, state.alreadyBudgetedCount)
        assertEquals(1_500_000L, state.activeLimitForCategory(1L))
        assertEquals(1_000_000L, state.activeLimitForCategory(2L))
        assertEquals(50, state.existingAllocatedPercent)
        assertEquals(74, state.allocationProgressPercent)
        assertEquals(1_300_000L, state.remainingAfterSelection)
        assertTrue(state.isSubmitEnabled)
    }

    @Test
    fun `all categories already budgeted sets isAllCategoriesBudgeted and disables submit`() = runTest {
        stubDefaults(
            budgetedCategoryIds = setOf(1L, 2L, 3L, 4L),
            totalIncome = 5_000_000.0,
            existingAllocations = listOf(
                BudgetCycleAllocation(10L, 1L, "Makanan Sehari-hari", 1_500_000.0),
                BudgetCycleAllocation(11L, 2L, "Bensin & Transportasi", 1_000_000.0),
                BudgetCycleAllocation(12L, 3L, "Tagihan & Utilitas", 1_200_000.0),
                BudgetCycleAllocation(13L, 4L, "Belanja", 500_000.0),
            ),
        )
        val viewModel = createViewModel()
        viewModel.onIntent(BudgetBulkManageIntent.Init)

        val state = viewModel.container.stateFlow.first {
            it.isIncomeCapacityLoaded && it.items.isNotEmpty() && it.isAllCategoriesBudgeted
        }
        assertEquals(4, state.alreadyBudgetedCount)
        assertEquals(84, state.existingAllocatedPercent)
        assertEquals(800_000L, state.remainingAfterSelection)
        assertFalse(state.isSubmitEnabled)
        assertTrue(state.mode is BulkMode.AllBudgeted)
    }

    @Test
    fun `re-init after navigation preserves selected cycle and amounts and refreshes categories`() = runTest {
        stubDefaults(totalIncome = 5_000_000.0)
        val viewModel = createViewModel()

        viewModel.onIntent(BudgetBulkManageIntent.Init)
        viewModel.container.stateFlow.first { it.isIncomeCapacityLoaded && it.items.isNotEmpty() }

        viewModel.onIntent(BudgetBulkManageIntent.OnAmountChanged(categoryId = 1L, value = "1500000"))
        viewModel.container.stateFlow.first { it.selectedCount == 1 && it.totalSelectedAmount == 1_500_000L }

        val updatedCategories = sampleCategories + Category(
            id = 5L,
            name = "Hiburan",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_entertainment",
        )
        everySuspend {
            categoriesRepository.getCategoriesByType(type = TypeCategory.EXPENSE)
        } returns updatedCategories

        viewModel.onIntent(BudgetBulkManageIntent.Init)

        val state = viewModel.container.stateFlow.first { it.items.size == 5 }
        assertEquals(1_500_000L, state.totalSelectedAmount)
        assertEquals(1, state.selectedCount)
        assertTrue(state.items.any { it.categoryId == 5L && !it.isAlreadyBudgeted })
        verifySuspend(VerifyMode.exactly(1)) {
            configurationRepository.getPayday()
        }
    }
}
