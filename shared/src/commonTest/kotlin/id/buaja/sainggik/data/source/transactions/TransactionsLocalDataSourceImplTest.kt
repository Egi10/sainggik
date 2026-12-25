package id.buaja.sainggik.data.source.transactions

import app.cash.turbine.test
import id.buaja.sainggik.base.BaseDatabaseTest
import id.buaja.sainggik.base.TestDispatcherProvider
import id.buaja.sainggik.core.database.entity.CategoriesTypeEntity
import id.buaja.sainggik.data.Transactions
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class TransactionsLocalDataSourceImplTest : BaseDatabaseTest() {
    private val transactionsQueries by lazy {
        database.transactionsQueries
    }

    private val localDataSource by lazy {
        TransactionsLocalDataSourceImpl(
            transactionsQueries = transactionsQueries,
            dispatcherProvider = TestDispatcherProvider(),
        )
    }

    @Test
    fun `getTransactionsByDateRange returns joined transactions sorted descending within range`() = runTest {
        localDataSource.insertTransactions(
            Transactions(
                id = 0,
                amount = 28_000.0,
                category_id = 1,
                note = "Kopi Kenangan",
                transaction_date = "2026-12-18",
                created_at = "2026-12-18T09:42:00Z",
                updated_at = "2026-12-18T09:42:00Z",
            ),
        )
        localDataSource.insertTransactions(
            Transactions(
                id = 0,
                amount = 12_500_000.0,
                category_id = 6,
                note = "Gaji Bulanan",
                transaction_date = "2026-12-15",
                created_at = "2026-12-15T08:00:00Z",
                updated_at = "2026-12-15T08:00:00Z",
            ),
        )
        localDataSource.insertTransactions(
            Transactions(
                id = 0,
                amount = 50_000.0,
                category_id = 1,
                note = "Makan Bulan Lalu",
                transaction_date = "2026-11-20",
                created_at = "2026-11-20T12:00:00Z",
                updated_at = "2026-11-20T12:00:00Z",
            ),
        )

        localDataSource.getTransactionsByDateRange(
            startDate = "2026-12-01",
            endDate = "2026-12-31",
        ).test {
            val result = awaitItem()
            assertEquals(2, result.size)

            assertEquals("Kopi Kenangan", result[0].note)
            assertEquals("Makanan & Minuman", result[0].category_name)
            assertEquals(CategoriesTypeEntity.EXPENSE, result[0].category_type)
            assertEquals("ic_food", result[0].category_icon_resource_name)

            assertEquals("Gaji Bulanan", result[1].note)
            assertEquals("Gaji", result[1].category_name)
            assertEquals(CategoriesTypeEntity.INCOME, result[1].category_type)
            assertEquals("ic_salary", result[1].category_icon_resource_name)

            cancelAndIgnoreRemainingEvents()
        }

        localDataSource.countTransactionsByDateRange(
            startDate = "2026-12-01",
            endDate = "2026-12-31",
        ).test {
            assertEquals(2L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        localDataSource.countTransactionsByDateRange(
            startDate = "2026-11-01",
            endDate = "2026-11-30",
        ).test {
            assertEquals(1L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        localDataSource.countAllTransactions().test {
            assertEquals(3L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
