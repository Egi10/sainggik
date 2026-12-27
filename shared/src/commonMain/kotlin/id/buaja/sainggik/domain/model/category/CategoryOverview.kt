package id.buaja.sainggik.domain.model.category

data class CategoryOverview(
    val id: Long,
    val name: String,
    val type: TypeCategory,
    val iconResourceName: String?,
    val transactionCount: Long,
    val isDefault: Boolean,
)
