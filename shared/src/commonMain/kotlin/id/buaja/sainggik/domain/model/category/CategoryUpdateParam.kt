package id.buaja.sainggik.domain.model.category

data class CategoryUpdateParam(
    val id: Long,
    val name: String,
    val typeCategory: TypeCategory,
    val iconResourceName: String? = null,
)
