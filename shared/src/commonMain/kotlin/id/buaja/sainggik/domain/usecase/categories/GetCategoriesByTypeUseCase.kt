package id.buaja.sainggik.domain.usecase.categories

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.category.Category
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.repository.CategoriesRepository

class GetCategoriesByTypeUseCase(
    private val categoriesRepository: CategoriesRepository,
) {
    suspend operator fun invoke(type: TypeCategory): Result<List<Category>> {
        return executeWithResult {
            categoriesRepository.getCategoriesByType(
                type = type,
            )
        }
    }
}
