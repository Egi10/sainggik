package id.buaja.sainggik.feature.category

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikSegmentedToggle
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.zeroInsets
import id.buaja.sainggik.core.ui.EmptyState
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.category.contract.CategoryIntent
import id.buaja.sainggik.feature.category.contract.CategoryState
import id.buaja.sainggik.feature.category.contract.CategoryState.CategoryContentState
import id.buaja.sainggik.feature.category.section.CategoryContentSection
import id.buaja.sainggik.feature.category.section.CategoryLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_add_category
import sainggik.shared.generated.resources.desc_category_empty
import sainggik.shared.generated.resources.label_back
import sainggik.shared.generated.resources.label_category_add_action
import sainggik.shared.generated.resources.label_expenses
import sainggik.shared.generated.resources.label_income
import sainggik.shared.generated.resources.title_category
import sainggik.shared.generated.resources.title_category_empty

@Composable
internal fun CategoryScreen(
    state: CategoryState,
    onIntent: (CategoryIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets.zeroInsets,
        topBar = {
            SainggikTopBar(
                modifier = Modifier
                    .statusBarsPadding(),
                title = stringResource(Res.string.title_category),
                mode = SainggikTopBarMode.BACK_WITH_ACTION,
                navigationContentDescription = stringResource(Res.string.label_back),
                onNavigationClick = { onIntent(CategoryIntent.OnBackClick) },
                actionText = stringResource(Res.string.label_category_add_action),
                actionIcon = SainggikIcon.Add,
                onActionClick = { onIntent(CategoryIntent.OnAddCategoryClick) },
            )
        },
    ) { innerPadding ->
        CategoryContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
                .navigationBarsPadding(),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun CategoryContent(
    state: CategoryState,
    onIntent: (CategoryIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val toggleItems = listOf(TypeCategory.EXPENSE, TypeCategory.INCOME)

    Column(
        modifier = modifier,
    ) {
        SainggikSegmentedToggle(
            modifier = Modifier.padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterSm,
            ),
            items = toggleItems,
            selectedItem = state.selectedType,
            onItemSelected = { onIntent(CategoryIntent.OnTypeSelected(it)) },
            itemLabel = { type ->
                when (type) {
                    TypeCategory.EXPENSE -> stringResource(Res.string.label_expenses)
                    TypeCategory.INCOME -> stringResource(Res.string.label_income)
                }
            },
        )

        when (val contentState = state.contentState) {
            CategoryContentState.Loading -> {
                CategoryLoadingSection(
                    modifier = Modifier.fillMaxSize(),
                )
            }

            is CategoryContentState.Error -> {
                ErrorState(
                    modifier = Modifier.fillMaxSize(),
                    onRetryClick = { onIntent(CategoryIntent.OnRetryClick) },
                )
            }

            CategoryContentState.Empty -> {
                EmptyState(
                    modifier = Modifier.fillMaxSize(),
                    icon = SainggikIcon.Category,
                    title = stringResource(Res.string.title_category_empty),
                    description = stringResource(Res.string.desc_category_empty),
                    actionButtonText = stringResource(Res.string.button_add_category),
                    onActionClick = { onIntent(CategoryIntent.OnAddCategoryClick) },
                )
            }

            is CategoryContentState.Content -> {
                CategoryContentSection(
                    modifier = Modifier.fillMaxSize(),
                    selectedType = state.selectedType,
                    categories = contentState.categories,
                    onEditClick = { onIntent(CategoryIntent.OnEditCategoryClick(it)) },
                    onDeleteClick = { onIntent(CategoryIntent.OnDeleteCategoryClick(it)) },
                )
            }
        }
    }
}

private val previewExpenseCategories = listOf(
    CategoryOverview(1L, "Makanan & Minuman", TypeCategory.EXPENSE, "ic_food", 12L, true),
    CategoryOverview(2L, "Transportasi", TypeCategory.EXPENSE, "ic_transport", 8L, true),
    CategoryOverview(3L, "Belanja", TypeCategory.EXPENSE, "ic_shopping", 5L, true),
    CategoryOverview(4L, "Tagihan", TypeCategory.EXPENSE, "ic_bills", 4L, true),
    CategoryOverview(5L, "Hiburan", TypeCategory.EXPENSE, "ic_entertainment", 3L, true),
    CategoryOverview(9L, "Kesehatan", TypeCategory.EXPENSE, "ic_health", 0L, false),
)

private val previewIncomeCategories = listOf(
    CategoryOverview(6L, "Gaji", TypeCategory.INCOME, "ic_salary", 2L, true),
    CategoryOverview(7L, "Bonus", TypeCategory.INCOME, "ic_bonus", 1L, true),
    CategoryOverview(8L, "Investasi", TypeCategory.INCOME, "ic_investment", 0L, true),
)

@Preview
@Composable
private fun CategoryScreenExpensePreview() {
    SainggikTheme {
        CategoryScreen(
            state = CategoryState(
                selectedType = TypeCategory.EXPENSE,
                contentState = CategoryContentState.Content(
                    categories = previewExpenseCategories,
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun CategoryScreenIncomePreview() {
    SainggikTheme {
        CategoryScreen(
            state = CategoryState(
                selectedType = TypeCategory.INCOME,
                contentState = CategoryContentState.Content(
                    categories = previewIncomeCategories,
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun CategoryScreenEmptyPreview() {
    SainggikTheme {
        CategoryScreen(
            state = CategoryState(
                selectedType = TypeCategory.INCOME,
                contentState = CategoryContentState.Empty,
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun CategoryScreenLoadingPreview() {
    SainggikTheme {
        CategoryScreen(
            state = CategoryState(
                contentState = CategoryContentState.Loading,
            ),
            onIntent = {},
        )
    }
}
