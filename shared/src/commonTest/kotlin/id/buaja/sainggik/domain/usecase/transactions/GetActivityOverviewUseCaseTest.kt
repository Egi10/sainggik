package id.buaja.sainggik.domain.usecase.transactions

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.ActivityOverview
import id.buaja.sainggik.domain.model.transactions.TransactionWithCategory
import id.buaja.sainggik.domain.repository.TransactionsRepository
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GetActivityOverviewUseCaseTest {
    private val transactionsRepository = mock<TransactionsRepository>()

    private val useCase by lazy {
        GetActivityOverviewUseCase(
            transactionsRepository = transactionsRepository,
        )
    }

    private val referenceDate = LocalDate(2026, 12, 18)

    @Test
    fun `when no transactions exist in database should return Empty overview`() = runTest {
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

        useCase(referenceDate = referenceDate).test {
            assertEquals(Result.Loading, awaitItem())
            val overview = assertIs<Result.Success<ActivityOverview>>(awaitItem()).data
            val empty = assertIs<ActivityOverview.Empty>(overview)
            assertEquals(referenceDate, empty.referenceDate)
            awaitComplete()
        }
    }

    @Test
    fun `when transactions exist should return Active overview with totals and month counts`() = runTest {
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
        } returns flowOf(7L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(2L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(5L)

        useCase(referenceDate = referenceDate).test {
            assertEquals(Result.Loading, awaitItem())
            val overview = assertIs<Result.Success<ActivityOverview>>(awaitItem()).data
            val active = assertIs<ActivityOverview.Active>(overview)
            assertEquals(referenceDate, active.referenceDate)
            assertEquals("2026-12-01", active.startDateRaw)
            assertEquals("2026-12-31", active.endDateRaw)
            assertEquals(12_500_000.0, active.totalIncome)
            assertEquals(28_000.0, active.totalExpense)
            assertEquals(2L, active.currentMonthCount)
            assertEquals(5L, active.previousMonthCount)
            assertEquals(sampleTransactions, active.transactions)
            awaitComplete()
        }
    }

    @Test
    fun `when selected range has no transactions but database has transactions should return Active overview`() = runTest {
        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-05", "2026-12-15")
        } returns flowOf(emptyList())
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(3L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(1L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(2L)

        useCase(
            startDate = "2026-12-05",
            endDate = "2026-12-15",
            referenceDate = referenceDate,
        ).test {
            assertEquals(Result.Loading, awaitItem())
            val overview = assertIs<Result.Success<ActivityOverview>>(awaitItem()).data
            val active = assertIs<ActivityOverview.Active>(overview)
            assertEquals(0, active.transactions.size)
            assertEquals(0.0, active.totalIncome)
            assertEquals(0.0, active.totalExpense)
            assertEquals(1L, active.currentMonthCount)
            assertEquals(2L, active.previousMonthCount)
            awaitComplete()
        }
    }

    @Test
    fun `when repository throws error should emit Error result`() = runTest {
        every {
            transactionsRepository.getTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flow { throw IllegalStateException("Query error") }
        every {
            transactionsRepository.countAllTransactions()
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-12-01", "2026-12-31")
        } returns flowOf(0L)
        every {
            transactionsRepository.countTransactionsByDateRange("2026-11-01", "2026-11-30")
        } returns flowOf(0L)

        useCase(referenceDate = referenceDate).test {
            assertEquals(Result.Loading, awaitItem())
            val error = assertIs<Result.Error>(awaitItem())
            assertEquals("Query error", error.exception.message)
            awaitComplete()
        }
    }
}
