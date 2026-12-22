package id.buaja.sainggik.domain.model.category

data class Category(
    val id: Long,
    val name: String,
    val type: TypeCategory,
    val iconResourceName: String? = null,
)
