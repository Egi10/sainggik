package id.buaja.sainggik.feature.category.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.category.component.CategoryListCard
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_category_count
import sainggik.shared.generated.resources.title_category_list_expense
import sainggik.shared.generated.resources.title_category_list_income

@Composable
internal fun CategoryContentSection(
    selectedType: TypeCategory,
    categories: List<CategoryOverview>,
    onEditClick: (CategoryOverview) -> Unit,
    onDeleteClick: (CategoryOverview) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sectionTitle = when (selectedType) {
        TypeCategory.EXPENSE -> stringResource(Res.string.title_category_list_expense)
        TypeCategory.INCOME -> stringResource(Res.string.title_category_list_income)
    }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = SainggikTheme.spacing.pageMargin,
            end = SainggikTheme.spacing.pageMargin,
            top = SainggikTheme.spacing.gutterMd,
            bottom = SainggikTheme.spacing.gutterXl,
        ),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
    ) {
        item(key = "category_section_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = SainggikTheme.spacing.gutterXs),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = sectionTitle,
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = stringResource(
                        Res.string.label_category_count,
                        categories.size,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }

        item(key = "category_list_card") {
            CategoryListCard(
                categories = categories,
                onEditClick = onEditClick,
                onDeleteClick = onDeleteClick,
            )
        }
    }
}

@Preview
@Composable
private fun CategoryContentSectionPreview() {
    SainggikTheme {
        CategoryContentSection(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
            selectedType = TypeCategory.EXPENSE,
            categories = listOf(
                CategoryOverview(1L, "Makanan & Minuman", TypeCategory.EXPENSE, "ic_food", 12L, true),
                CategoryOverview(2L, "Transportasi", TypeCategory.EXPENSE, "ic_transport", 8L, true),
                CategoryOverview(9L, "Kesehatan", TypeCategory.EXPENSE, "ic_health", 0L, false),
            ),
            onEditClick = {},
            onDeleteClick = {},
        )
    }
}
