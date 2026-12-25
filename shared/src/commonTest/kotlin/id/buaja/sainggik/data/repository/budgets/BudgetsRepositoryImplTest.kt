package id.buaja.sainggik.data.repository.budgets

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.matches
import dev.mokkery.mock
import dev.mokkery.verify
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.data.repository.budgets.dummy.BudgetsRepositoryDummy
import id.buaja.sainggik.data.source.budgets.BudgetsLocalDataSource
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class BudgetsRepositoryImplTest {
    val budgetsLocalDataSource = mock<BudgetsLocalDataSource>()

    private val budgetsRepositoryImpl by lazy {
        BudgetsRepositoryImpl(
            budgetsLocalDataSource = budgetsLocalDataSource,
        )
    }

    @Test
    fun `when success set budget`() = runTest {
        val expected = BudgetsRepositoryDummy.dummyBudgets
        everySuspend {
            budgetsLocalDataSource.insertBudget(
                budgets = matches {
                    it.id == expected.id &&
                        it.category_id == expected.category_id &&
                        it.start_date == expected.start_date &&
                        it.end_date == expected.end_date &&
                        it.amount_limit == expected.amount_limit &&
                        it.warning_threshold == expected.warning_threshold
                },
            )
        } returns 1L

        val result = budgetsRepositoryImpl.setBudget(
            param = BudgetsRepositoryDummy.dummyBudgetsParam,
        )
        assertEquals(1L, result)

        verifySuspend(mode = VerifyMode.exactly(1)) {
            budgetsLocalDataSource.insertBudget(
                budgets = matches {
                    it.id == expected.id &&
                        it.category_id == expected.category_id &&
                        it.start_date == expected.start_date &&
                        it.end_date == expected.end_date &&
                        it.amount_limit == expected.amount_limit &&
                        it.warning_threshold == expected.warning_threshold
                },
            )
        }
    }

    @Test
    fun `when success get budgets`() = runTest {
        every {
            budgetsLocalDataSource.getAllBudgetsWithCategory()
        } returns flowOf(
            BudgetsRepositoryDummy.dummySelectAllBudgetsWithCategoryList,
        )

        budgetsRepositoryImpl.getAllBudgetsWithCategory().test {
            assertEquals(BudgetsRepositoryDummy.expectedBudgetGroups, awaitItem())
            awaitComplete()
        }

        verify(mode = VerifyMode.exactly(1)) {
            budgetsLocalDataSource.getAllBudgetsWithCategory()
        }
    }
}
