package id.buaja.sainggik.domain.usecase.transactions

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResultStreamingFlow
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryGroup
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionDetail
import id.buaja.sainggik.domain.model.transactions.TransactionWithCategory
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.TransactionsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetTransactionDetailUseCase(
    private val transactionsRepository: TransactionsRepository,
    private val budgetsRepository: BudgetsRepository,
) {
    operator fun invoke(
        transactionId: Long,
    ): Flow<Result<TransactionDetail?>> {
        return executeWithResultStreamingFlow {
            combine(
                transactionsRepository.getTransactionDetailById(id = transactionId),
                budgetsRepository.getBudgetSummaries(),
            ) { transaction, budgetGroups ->
                transaction?.let { item ->
                    TransactionDetail(
                        transaction = item,
                        budgetImpact = resolveBudgetImpact(
                            transaction = item,
                            budgetGroups = budgetGroups,
                        ),
                    )
                }
            }
        }
    }

    private fun resolveBudgetImpact(
        transaction: TransactionWithCategory,
        budgetGroups: List<BudgetSummaryGroup>,
    ): TransactionDetail.BudgetImpact? {
        if (transaction.categoryType != TypeCategory.EXPENSE) {
            return null
        }

        val transactionDate = transaction.transactionDate
        val matchedBudget = budgetGroups
            .filter { group ->
                group.rawStartDate.isNotEmpty() &&
                    group.rawEndDate.isNotEmpty() &&
                    transactionDate >= group.rawStartDate &&
                    transactionDate <= group.rawEndDate
            }
            .sortedWith(
                compareByDescending<BudgetSummaryGroup> { it.rawEndDate }
                    .thenByDescending { it.rawStartDate },
            )
            .firstNotNullOfOrNull { group ->
                group.categories.firstOrNull { category ->
                    category.categoryId == transaction.categoryId
                }
            } ?: return null

        return TransactionDetail.BudgetImpact(
            budgetId = matchedBudget.budgetId,
            categoryName = matchedBudget.name,
            budgetAmount = matchedBudget.budgetAmount,
            spentAmount = matchedBudget.spentAmount,
            remainingAmount = matchedBudget.remainingAmount,
            progress = matchedBudget.progress,
            warningThreshold = matchedBudget.warningThreshold,
        )
    }
}
