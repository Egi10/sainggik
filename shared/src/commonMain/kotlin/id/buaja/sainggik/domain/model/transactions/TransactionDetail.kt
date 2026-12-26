package id.buaja.sainggik.domain.model.transactions

data class TransactionDetail(
    val transaction: TransactionWithCategory,
    val budgetImpact: BudgetImpact? = null,
) {
    data class BudgetImpact(
        val budgetId: Long,
        val categoryName: String,
        val budgetAmount: Double,
        val spentAmount: Double,
        val remainingAmount: Double,
        val progress: Int,
        val warningThreshold: Int,
    )
}
