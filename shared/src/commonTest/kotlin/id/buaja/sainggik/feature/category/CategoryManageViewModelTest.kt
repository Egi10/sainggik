package id.buaja.sainggik.feature.category

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.CategoryParam
import id.buaja.sainggik.domain.model.category.CategoryUpdateParam
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.repository.CategoriesRepository
import id.buaja.sainggik.domain.usecase.categories.DeleteCategoriesUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesOverviewUseCase
import id.buaja.sainggik.domain.usecase.categories.SetCategoriesUseCase
import id.buaja.sainggik.domain.usecase.categories.UpdateCategoriesUseCase
import id.buaja.sainggik.feature.category.contract.CategoryIntent
import id.buaja.sainggik.feature.category.contract.CategorySideEffect
import id.buaja.sainggik.feature.category.contract.CategoryState.CategoryContentState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class CategoryManageViewModelTest {
    private val testDispatcher = UnconfinedTestDispatcher()
    private val categoriesRepository = mock<CategoriesRepository>()

    private val sampleCategories = listOf(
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
        CategoryOverview(
            id = 6L,
            name = "Gaji",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_salary",
            transactionCount = 2L,
            isDefault = true,
        ),
    )

    private fun createViewModel(): CategoryManageViewModel {
        return CategoryManageViewModel(
            getCategoriesOverviewUseCase = GetCategoriesOverviewUseCase(categoriesRepository),
            setCategoriesUseCase = SetCategoriesUseCase(categoriesRepository),
            updateCategoriesUseCase = UpdateCategoriesUseCase(categoriesRepository),
            deleteCategoriesUseCase = DeleteCategoriesUseCase(categoriesRepository),
        )
    }

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init loads categories into state and filters by selected type`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(sampleCategories)

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)

        val expenseState = viewModel.container.stateFlow.first {
            it.hasLoadedOnce && it.contentState is CategoryContentState.Content
        }
        assertEquals(sampleCategories, expenseState.cachedCategories)
        assertTrue(expenseState.hasLoadedOnce)
        val expenseContent = assertIs<CategoryContentState.Content>(expenseState.contentState)
        assertEquals(2, expenseContent.categories.size)
        assertEquals(TypeCategory.EXPENSE, expenseState.selectedType)

        viewModel.onIntent(CategoryIntent.OnTypeSelected(TypeCategory.INCOME))
        val incomeState = viewModel.container.stateFlow.first {
            it.selectedType == TypeCategory.INCOME
        }
        val incomeContent = assertIs<CategoryContentState.Content>(incomeState.contentState)
        assertEquals(1, incomeContent.categories.size)
        assertEquals("Gaji", incomeContent.categories.first().name)
    }

    @Test
    fun `init emits Empty when selected type has no categories`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(
            listOf(sampleCategories.last()),
        )

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)

        val state = viewModel.container.stateFlow.first {
            it.contentState is CategoryContentState.Empty
        }
        assertIs<CategoryContentState.Empty>(state.contentState)
    }

    @Test
    fun `init emits Error when repository throws`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flow {
            throw RuntimeException("DB fail")
        }

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)

        val state = viewModel.container.stateFlow.first {
            it.contentState is CategoryContentState.Error
        }
        val error = assertIs<CategoryContentState.Error>(state.contentState)
        assertEquals("DB fail", error.message)
    }

    @Test
    fun `add category click emits ShowFormBottomSheet and blank name shows validation error`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(sampleCategories)

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)
        viewModel.container.stateFlow.first { it.hasLoadedOnce }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(CategoryIntent.OnAddCategoryClick)
            assertEquals(CategorySideEffect.ShowFormBottomSheet, awaitItem())
        }

        viewModel.onIntent(CategoryIntent.OnNameChanged("   "))
        viewModel.container.stateFlow.first { it.formState.name == "   " }

        viewModel.onIntent(CategoryIntent.OnSubmitFormClick)
        val afterSubmit = viewModel.container.stateFlow.first { it.formState.showNameError }
        assertTrue(afterSubmit.formState.showNameError)
    }

    @Test
    fun `submit add form saves trimmed name icon and emits DismissFormBottomSheet`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(sampleCategories)
        val expectedParam = CategoryParam(
            name = "Kopi & Jajan",
            typeCategory = TypeCategory.EXPENSE,
            iconResourceName = "ic_cafe",
        )
        everySuspend { categoriesRepository.setCategory(expectedParam) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)
        viewModel.container.stateFlow.first { it.hasLoadedOnce }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(CategoryIntent.OnAddCategoryClick)
            assertEquals(CategorySideEffect.ShowFormBottomSheet, awaitItem())

            viewModel.onIntent(CategoryIntent.OnNameChanged("  Kopi & Jajan  "))
            viewModel.onIntent(CategoryIntent.OnIconSelected("ic_cafe"))
            viewModel.container.stateFlow.first {
                it.formState.name == "  Kopi & Jajan  " && it.formState.selectedIconResourceName == "ic_cafe"
            }

            viewModel.onIntent(CategoryIntent.OnSubmitFormClick)
            assertEquals(CategorySideEffect.DismissFormBottomSheet, awaitItem())
        }

        verifySuspend { categoriesRepository.setCategory(expectedParam) }
    }

    @Test
    fun `submit edit form updates existing category and emits DismissFormBottomSheet`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(sampleCategories)
        val target = sampleCategories[1]
        val expectedParam = CategoryUpdateParam(
            id = target.id,
            name = "Klinik & Obat",
            typeCategory = target.type,
            iconResourceName = "ic_fitness",
        )
        everySuspend { categoriesRepository.updateCategory(expectedParam) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)
        viewModel.container.stateFlow.first { it.hasLoadedOnce }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(CategoryIntent.OnEditCategoryClick(target))
            assertEquals(CategorySideEffect.ShowFormBottomSheet, awaitItem())

            viewModel.onIntent(CategoryIntent.OnNameChanged("Klinik & Obat"))
            viewModel.onIntent(CategoryIntent.OnIconSelected("ic_fitness"))
            viewModel.container.stateFlow.first {
                it.formState.editingCategory == target &&
                    it.formState.name == "Klinik & Obat" &&
                    it.formState.selectedIconResourceName == "ic_fitness"
            }

            viewModel.onIntent(CategoryIntent.OnSubmitFormClick)
            assertEquals(CategorySideEffect.DismissFormBottomSheet, awaitItem())
        }

        verifySuspend { categoriesRepository.updateCategory(expectedParam) }
    }

    @Test
    fun `delete category with existing transactions emits ShowDeleteBlockedBottomSheet`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(sampleCategories)

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)
        viewModel.container.stateFlow.first { it.hasLoadedOnce }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(CategoryIntent.OnDeleteCategoryClick(sampleCategories[0]))
            assertEquals(
                CategorySideEffect.ShowDeleteBlockedBottomSheet(category = sampleCategories[0]),
                awaitItem(),
            )
        }
    }

    @Test
    fun `delete category without transactions emits confirm then dismiss side effects`() = runTest {
        every { categoriesRepository.getCategoriesOverview() } returns flowOf(sampleCategories)
        val unusedCategory = sampleCategories[1]
        everySuspend { categoriesRepository.deleteCategory(unusedCategory.id) } returns Unit

        val viewModel = createViewModel()
        viewModel.onIntent(CategoryIntent.Init)
        viewModel.container.stateFlow.first { it.hasLoadedOnce }

        viewModel.container.sideEffectFlow.test {
            viewModel.onIntent(CategoryIntent.OnDeleteCategoryClick(unusedCategory))
            assertEquals(
                CategorySideEffect.ShowDeleteConfirmBottomSheet(category = unusedCategory),
                awaitItem(),
            )

            viewModel.onIntent(CategoryIntent.OnConfirmDeleteClick(unusedCategory.id))
            assertEquals(CategorySideEffect.DismissDeleteConfirmBottomSheet, awaitItem())
        }

        verifySuspend { categoriesRepository.deleteCategory(unusedCategory.id) }
    }
}
