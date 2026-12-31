package id.buaja.sainggik.domain.usecase.budgets

import dev.mokkery.answering.returns
import dev.mokkery.answering.sequentiallyReturns
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.repository.BudgetsRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class SetMultipleBudgetsUseCaseTest {
    private val budgetsRepository = mock<BudgetsRepository>()

    private val useCase by lazy {
        SetMultipleBudgetsUseCase(
            budgetsRepository = budgetsRepository,
        )
    }

    @Test
    fun `when params empty should return error without saving`() = runTest {
        val result = useCase(params = emptyList())

        assertIs<Result.Error>(result)
        verifySuspend(VerifyMode.not) {
            budgetsRepository.setBudget(param = any())
        }
    }

    @Test
    fun `when params contain duplicate category should return error without saving`() = runTest {
        val params = listOf(
            BudgetsParam(
                categoryId = 1L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 1_000_000.0,
                warningThreshold = 80,
            ),
            BudgetsParam(
                categoryId = 1L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 500_000.0,
                warningThreshold = 80,
            ),
        )

        val result = useCase(params = params)

        assertIs<Result.Error>(result)
        verifySuspend(VerifyMode.not) {
            budgetsRepository.setBudget(param = any())
        }
    }

    @Test
    fun `when any category already has overlapping budget should return error without saving`() = runTest {
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns setOf(2L)

        val params = listOf(
            BudgetsParam(
                categoryId = 1L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 1_000_000.0,
                warningThreshold = 80,
            ),
            BudgetsParam(
                categoryId = 2L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 500_000.0,
                warningThreshold = 80,
            ),
        )

        val result = useCase(params = params)

        assertIs<Result.Error>(result)
        verifySuspend(VerifyMode.not) {
            budgetsRepository.setBudget(param = any())
        }
    }

    @Test
    fun `when params valid should save all budgets and return inserted ids`() = runTest {
        everySuspend {
            budgetsRepository.getOverlappingBudgetCategoryIds(
                startDate = "2027-01-25",
                endDate = "2027-02-24",
            )
        } returns emptySet()
        everySuspend {
            budgetsRepository.setBudget(param = any())
        } sequentiallyReturns listOf(101L, 102L, 103L)

        val params = listOf(
            BudgetsParam(
                categoryId = 1L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 2_000_000.0,
                warningThreshold = 80,
            ),
            BudgetsParam(
                categoryId = 2L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 1_000_000.0,
                warningThreshold = 80,
            ),
            BudgetsParam(
                categoryId = 3L,
                startDate = "2027-01-25",
                endDate = "2027-02-24",
                amountLimit = 1_200_000.0,
                warningThreshold = 80,
            ),
        )

        val result = useCase(params = params)

        val ids = assertIs<Result.Success<List<Long>>>(result).data
        assertEquals(listOf(101L, 102L, 103L), ids)
        verifySuspend(VerifyMode.exactly(3)) {
            budgetsRepository.setBudget(param = any())
        }
    }
}
