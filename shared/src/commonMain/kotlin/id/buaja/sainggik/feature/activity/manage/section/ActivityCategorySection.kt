package id.buaja.sainggik.feature.activity.manage.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikChipDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikFilterChip
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_add_category_short
import sainggik.shared.generated.resources.desc_empty_transaction_category
import sainggik.shared.generated.resources.label_income_source
import sainggik.shared.generated.resources.placeholder_select_category

@Composable
internal fun ActivityCategorySection(
    selectedType: TypeCategory,
    categories: List<ActivityManageState.Category>,
    selectedCategoryId: Long?,
    onCategorySelected: (Long) -> Unit,
    onAddCategoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isIncome = selectedType == TypeCategory.INCOME
    val sectionTitle = if (isIncome) {
        stringResource(Res.string.label_income_source)
    } else {
        stringResource(Res.string.placeholder_select_category)
    }
    val unselectedIconColor = if (isIncome) {
        SainggikTheme.colors.success
    } else {
        SainggikTheme.colors.primary
    }

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm + 2.dp,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = sectionTitle,
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
            )

            Text(
                modifier = Modifier
                    .clip(shape = SainggikTheme.shapes.small)
                    .rippleClickable(
                        onClick = onAddCategoryClick,
                        role = Role.Button,
                    )
                    .padding(
                        horizontal = 4.dp,
                        vertical = 2.dp,
                    ),
                text = stringResource(Res.string.button_add_category_short),
                style = SainggikTheme.typography.labelLarge,
                color = SainggikTheme.colors.primary,
            )
        }

        if (categories.isEmpty()) {
            SainggikCard(
                contentPadding = PaddingValues(
                    all = SainggikTheme.spacing.gutterLg,
                ),
            ) {
                Text(
                    text = stringResource(Res.string.desc_empty_transaction_category),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        } else {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
            ) {
                categories.forEach { category ->
                    SainggikFilterChip(
                        selected = selectedCategoryId == category.id,
                        label = category.name,
                        leadingIcon = resolveCategoryIcon(
                            iconResourceName = category.iconResourceName,
                            categoryName = category.name,
                        ),
                        colors = SainggikChipDefaults.filterChipColors(
                            contentColor = SainggikTheme.colors.onSurface,
                            iconColor = unselectedIconColor,
                        ),
                        contentPadding = PaddingValues(
                            horizontal = 12.dp,
                            vertical = 10.dp,
                        ),
                        onClick = {
                            onCategorySelected(category.id)
                        },
                    )
                }
            }
        }
    }
}

@Preview(name = "ActivityCategorySection - Terisi")
@Composable
private fun ActivityCategorySectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXl,
            ),
        ) {
            ActivityCategorySection(
                selectedType = TypeCategory.EXPENSE,
                categories = listOf(
                    ActivityManageState.Category(
                        id = 1L,
                        name = "Makanan & Minuman",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_food",
                    ),
                    ActivityManageState.Category(
                        id = 2L,
                        name = "Transportasi",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_transport",
                    ),
                    ActivityManageState.Category(
                        id = 3L,
                        name = "Belanja",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_shopping",
                    ),
                    ActivityManageState.Category(
                        id = 4L,
                        name = "Tagihan",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_bills",
                    ),
                    ActivityManageState.Category(
                        id = 5L,
                        name = "Hiburan",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_entertainment",
                    ),
                ),
                selectedCategoryId = 1L,
                onCategorySelected = {},
                onAddCategoryClick = {},
            )

            ActivityCategorySection(
                selectedType = TypeCategory.INCOME,
                categories = listOf(
                    ActivityManageState.Category(
                        id = 6L,
                        name = "Gaji",
                        type = TypeCategory.INCOME,
                        iconResourceName = "ic_salary",
                    ),
                    ActivityManageState.Category(
                        id = 7L,
                        name = "Bonus",
                        type = TypeCategory.INCOME,
                        iconResourceName = "ic_bonus",
                    ),
                    ActivityManageState.Category(
                        id = 8L,
                        name = "Investasi",
                        type = TypeCategory.INCOME,
                        iconResourceName = "ic_investment",
                    ),
                    ActivityManageState.Category(
                        id = 9L,
                        name = "Hadiah",
                        type = TypeCategory.INCOME,
                        iconResourceName = "ic_gift",
                    ),
                ),
                selectedCategoryId = 6L,
                onCategorySelected = {},
                onAddCategoryClick = {},
            )
        }
    }
}

@Preview(name = "ActivityCategorySection - Kosong")
@Composable
private fun ActivityCategorySectionEmptyPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXl,
            ),
        ) {
            ActivityCategorySection(
                selectedType = TypeCategory.EXPENSE,
                categories = emptyList(),
                selectedCategoryId = null,
                onCategorySelected = {},
                onAddCategoryClick = {},
            )

            ActivityCategorySection(
                selectedType = TypeCategory.INCOME,
                categories = emptyList(),
                selectedCategoryId = null,
                onCategorySelected = {},
                onAddCategoryClick = {},
            )
        }
    }
}
