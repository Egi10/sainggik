package id.buaja.sainggik.domain.usecase.configuration

import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertIs

class ResetLocalDataUseCaseTest {
    private val transactionsRepository = mock<TransactionsRepository>()
    private val budgetsRepository = mock<BudgetsRepository>()

    private val useCase by lazy {
        ResetLocalDataUseCase(
            transactionsRepository = transactionsRepository,
            budgetsRepository = budgetsRepository,
        )
    }

    @Test
    fun `when invoke succeeds should delete all transactions and budgets`() = runTest {
        everySuspend { transactionsRepository.deleteAllTransactions() } returns Unit
        everySuspend { budgetsRepository.deleteAllBudgets() } returns Unit

        val result = useCase.invoke()

        assertIs<Result.Success<Unit>>(result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            transactionsRepository.deleteAllTransactions()
            budgetsRepository.deleteAllBudgets()
        }
    }

    @Test
    fun `when repository throws should return error result`() = runTest {
        everySuspend {
            transactionsRepository.deleteAllTransactions()
        } throws IllegalStateException("delete failed")

        val result = useCase.invoke()

        assertIs<Result.Error>(result)
    }
}
