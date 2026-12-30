package id.buaja.sainggik.domain.model.budgets

data class BudgetCycleCapacity(
    val totalIncome: Double,
    val otherAllocations: List<BudgetCycleAllocation>,
) {
    val totalOtherAllocated: Double
        get() = otherAllocations.sumOf { it.amountLimit }

    val remainingAvailable: Double
        get() = (totalIncome - totalOtherAllocated).coerceAtLeast(0.0)
}

data class BudgetCycleAllocation(
    val budgetId: Long,
    val categoryId: Long,
    val categoryName: String,
    val amountLimit: Double,
)
