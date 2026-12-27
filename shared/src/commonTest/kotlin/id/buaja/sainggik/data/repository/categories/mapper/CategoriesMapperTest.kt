package id.buaja.sainggik.data.repository.categories.mapper

import id.buaja.sainggik.core.database.entity.CategoriesTypeEntity
import id.buaja.sainggik.data.SelectAllCategoriesWithTransactionCount
import id.buaja.sainggik.domain.model.category.CategoryParam
import id.buaja.sainggik.domain.model.category.CategoryUpdateParam
import id.buaja.sainggik.domain.model.category.TypeCategory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CategoriesMapperTest {

    @Test
    fun `asCategories preserves iconResourceName`() {
        val param = CategoryParam(
            name = "Kopi & Jajan",
            typeCategory = TypeCategory.EXPENSE,
            iconResourceName = "ic_cafe",
        )

        val entity = param.asCategories()

        assertEquals("Kopi & Jajan", entity.name)
        assertEquals(CategoriesTypeEntity.EXPENSE, entity.type)
        assertEquals("ic_cafe", entity.icon_resource_name)
    }

    @Test
    fun `asCategoriesUpdate preserves id and iconResourceName`() {
        val param = CategoryUpdateParam(
            id = 9L,
            name = "Kesehatan",
            typeCategory = TypeCategory.EXPENSE,
            iconResourceName = "ic_health",
        )

        val entity = param.asCategoriesUpdate()

        assertEquals(9L, entity.id)
        assertEquals("Kesehatan", entity.name)
        assertEquals(CategoriesTypeEntity.EXPENSE, entity.type)
        assertEquals("ic_health", entity.icon_resource_name)
    }

    @Test
    fun `asCategoryOverviewsDomainModel flags default ids 1 to 8`() {
        val rows = listOf(
            SelectAllCategoriesWithTransactionCount(
                id = 1L,
                name = "Makanan & Minuman",
                type = CategoriesTypeEntity.EXPENSE,
                icon_resource_name = "ic_food",
                created_at = "2026-12-01T00:00:00",
                transaction_count = 12L,
            ),
            SelectAllCategoriesWithTransactionCount(
                id = 8L,
                name = "Investasi",
                type = CategoriesTypeEntity.INCOME,
                icon_resource_name = "ic_investment",
                created_at = "2026-12-01T00:00:00",
                transaction_count = 3L,
            ),
            SelectAllCategoriesWithTransactionCount(
                id = 9L,
                name = "Kesehatan",
                type = CategoriesTypeEntity.EXPENSE,
                icon_resource_name = "ic_health",
                created_at = "2026-12-02T00:00:00",
                transaction_count = 0L,
            ),
        )

        val result = rows.asCategoryOverviewsDomainModel()

        assertEquals(3, result.size)
        assertTrue(result[0].isDefault)
        assertEquals(12L, result[0].transactionCount)
        assertTrue(result[1].isDefault)
        assertEquals(TypeCategory.INCOME, result[1].type)
        assertFalse(result[2].isDefault)
        assertEquals(0L, result[2].transactionCount)
    }
}
