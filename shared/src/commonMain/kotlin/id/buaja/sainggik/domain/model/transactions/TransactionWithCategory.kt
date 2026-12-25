package id.buaja.sainggik.domain.model.transactions

import id.buaja.sainggik.domain.model.category.TypeCategory

data class TransactionWithCategory(
    val id: Long,
    val amount: Double,
    val note: String,
    val transactionDate: String,
    val createdAt: String,
    val categoryId: Long,
    val categoryName: String,
    val categoryType: TypeCategory,
    val categoryIconResourceName: String?,
)
