package id.buaja.sainggik.domain.usecase.categories

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.repository.CategoriesRepository
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GetCategoriesOverviewUseCaseTest {
    private val categoriesRepository = mock<CategoriesRepository>()
    private val useCase by lazy {
        GetCategoriesOverviewUseCase(
            categoriesRepository = categoriesRepository,
        )
    }

    @Test
    fun `when invoke succeeds should emit loading then category overviews`() = runTest {
        val expected = listOf(
            CategoryOverview(
                id = 1L,
                name = "Makanan & Minuman",
                type = TypeCategory.EXPENSE,
                iconResourceName = "ic_food",
                transactionCount = 12L,
                isDefault = true,
            ),
            CategoryOverview(
                id = 9L,
                name = "Kesehatan",
                type = TypeCategory.EXPENSE,
                iconResourceName = "ic_health",
                transactionCount = 0L,
                isDefault = false,
            ),
        )
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(expected)

        useCase.invoke().test {
            assertIs<Result.Loading>(awaitItem())
            val success = awaitItem()
            assertIs<Result.Success<List<CategoryOverview>>>(success)
            assertEquals(expected, success.data)
            awaitComplete()
        }
    }

    @Test
    fun `when repository throws should emit loading then error`() = runTest {
        val exception = RuntimeException("Database error")
        every { categoriesRepository.getCategoriesOverview() } returns flow { throw exception }

        useCase.invoke().test {
            assertIs<Result.Loading>(awaitItem())
            val error = awaitItem()
            assertIs<Result.Error>(error)
            assertEquals("Database error", error.exception.message)
            awaitComplete()
        }
    }
}
