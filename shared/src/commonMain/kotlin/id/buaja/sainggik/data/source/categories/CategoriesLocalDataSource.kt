package id.buaja.sainggik.data.source.categories

import id.buaja.sainggik.core.database.entity.CategoriesTypeEntity
import id.buaja.sainggik.data.Categories
import id.buaja.sainggik.data.SelectAllCategories
import id.buaja.sainggik.data.SelectAllCategoriesWithTransactionCount
import id.buaja.sainggik.data.SelectCategoriesByType
import kotlinx.coroutines.flow.Flow

interface CategoriesLocalDataSource {
    suspend fun insertCategories(categories: Categories): Long
    fun getAllCategories(): Flow<List<SelectAllCategories>>
    fun getAllCategoriesWithTransactionCount(): Flow<List<SelectAllCategoriesWithTransactionCount>>
    suspend fun getCategoriesByType(type: CategoriesTypeEntity): List<SelectCategoriesByType>
    suspend fun deleteCategories(id: Long): Long
    suspend fun updateCategories(categories: Categories): Long
}