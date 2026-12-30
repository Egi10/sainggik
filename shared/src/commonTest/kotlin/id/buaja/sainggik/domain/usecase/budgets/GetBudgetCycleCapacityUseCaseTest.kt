package id.buaja.sainggik.domain.usecase.budgets

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.budgets.BudgetCycleAllocation
import id.buaja.sainggik.domain.model.budgets.BudgetCycleCapacity
import id.buaja.sainggik.domain.model.transactions.TransactionSummary
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GetBudgetCycleCapacityUseCaseTest {
    private val transactionsRepository = mock<TransactionsRepository>()
    private val budgetsRepository = mock<BudgetsRepository>()

    private val useCase by lazy {
        GetBudgetCycleCapacityUseCase(
            transactionsRepository = transactionsRepository,
            budgetsRepository = budgetsRepository,
        )
    }

    @Test
    fun `when adding budget should include all overlapping budgets in allocation`() = runTest {
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns flowOf(
            TransactionSummary(
                totalIncome = 5_000_000.0,
                totalExpense = 1_000_000.0,
                remainingBalance = 4_000_000.0,
            ),
        )
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns flowOf(
            listOf(
                BudgetCycleAllocation(
                    budgetId = 1L,
                    categoryId = 10L,
                    categoryName = "Makanan Sehari-hari",
                    amountLimit = 2_900_000.0,
                ),
                BudgetCycleAllocation(
                    budgetId = 2L,
                    categoryId = 11L,
                    categoryName = "Bensin",
                    amountLimit = 2_000_000.0,
                ),
            ),
        )

        useCase(
            startDate = "2027-01-25",
            endDate = "2027-02-24",
            excludeBudgetId = null,
        ).test {
            assertEquals(Result.Loading, awaitItem())
            val capacity = assertIs<Result.Success<BudgetCycleCapacity>>(awaitItem()).data
            assertEquals(5_000_000.0, capacity.totalIncome)
            assertEquals(2, capacity.otherAllocations.size)
            assertEquals(4_900_000.0, capacity.totalOtherAllocated)
            assertEquals(100_000.0, capacity.remainingAvailable)
            awaitComplete()
        }
    }

    @Test
    fun `when editing budget should exclude current budget from other allocations`() = runTest {
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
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
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns flowOf(
            listOf(
                BudgetCycleAllocation(
                    budgetId = 1L,
                    categoryId = 10L,
                    categoryName = "Makanan Sehari-hari",
                    amountLimit = 2_900_000.0,
                ),
                BudgetCycleAllocation(
                    budgetId = 2L,
                    categoryId = 11L,
                    categoryName = "Bensin",
                    amountLimit = 2_000_000.0,
                ),
            ),
        )

        useCase(
            startDate = "2027-01-25",
            endDate = "2027-02-24",
            excludeBudgetId = 1L,
        ).test {
            assertEquals(Result.Loading, awaitItem())
            val capacity = assertIs<Result.Success<BudgetCycleCapacity>>(awaitItem()).data
            assertEquals(5_000_000.0, capacity.totalIncome)
            assertEquals(1, capacity.otherAllocations.size)
            assertEquals(2L, capacity.otherAllocations.first().budgetId)
            assertEquals(2_000_000.0, capacity.totalOtherAllocated)
            assertEquals(3_000_000.0, capacity.remainingAvailable)
            awaitComplete()
        }
    }

    @Test
    fun `when allocations exceed income remainingAvailable should clamp to zero`() = runTest {
        every {
            transactionsRepository.getSummaryTransactionByDateRange(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns flowOf(
            TransactionSummary(
                totalIncome = 3_000_000.0,
                totalExpense = 0.0,
                remainingBalance = 3_000_000.0,
            ),
        )
        every {
            budgetsRepository.getOverlappingBudgetsByPeriod(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns flowOf(
            listOf(
                BudgetCycleAllocation(
                    budgetId = 1L,
                    categoryId = 10L,
                    categoryName = "Makanan Sehari-hari",
                    amountLimit = 3_500_000.0,
                ),
            ),
        )

        useCase(
            startDate = "2027-01-25",
            endDate = "2027-02-24",
        ).test {
            assertEquals(Result.Loading, awaitItem())
            val capacity = assertIs<Result.Success<BudgetCycleCapacity>>(awaitItem()).data
            assertEquals(0.0, capacity.remainingAvailable)
            awaitComplete()
        }
    }
}
