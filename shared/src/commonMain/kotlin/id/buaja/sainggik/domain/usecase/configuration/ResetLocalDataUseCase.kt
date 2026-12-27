package id.buaja.sainggik.domain.usecase.configuration

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository

class ResetLocalDataUseCase(
    private val transactionsRepository: TransactionsRepository,
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(): Result<Unit> {
        return executeWithResult {
            transactionsRepository.deleteAllTransactions()
            budgetsRepository.deleteAllBudgets()
        }
    }
}
