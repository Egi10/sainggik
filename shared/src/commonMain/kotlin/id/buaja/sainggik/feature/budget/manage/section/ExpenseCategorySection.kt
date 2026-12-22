package id.buaja.sainggik.feature.budget.manage.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikChipDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikFilterChip
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_category_already_budgeted
import sainggik.shared.generated.resources.label_category_already_budgeted
import sainggik.shared.generated.resources.label_expense_category

@Composable
internal fun ExpenseCategorySection(
    categories: List<BudgetManageState.Category>,
    selectedCategoryId: Long?,
    onCategorySelected: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val hasAlreadyBudgetedCategory = categories.any { it.isAlreadyBudgeted }

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm + 2.dp,
        ),
    ) {
        Text(
            text = stringResource(Res.string.label_expense_category),
            style = SainggikTheme.typography.labelMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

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
                if (category.isAlreadyBudgeted) {
                    SainggikFilterChip(
                        selected = false,
                        enabled = false,
                        label = stringResource(
                            Res.string.label_category_already_budgeted,
                            category.name,
                        ),
                        leadingIcon = SainggikIcon.CheckCircle,
                        colors = SainggikChipDefaults.filterChipColors(
                            borderColor = SainggikTheme.colors.outlineVariant,
                            disabledContainerColor = SainggikTheme.colors.surfaceContainerLow,
                            disabledContentColor = SainggikTheme.colors.onSurfaceVariant,
                            disabledIconColor = SainggikTheme.colors.success,
                        ),
                        contentPadding = PaddingValues(
                            horizontal = 12.dp,
                            vertical = 10.dp,
                        ),
                        onClick = {},
                    )
                } else {
                    SainggikFilterChip(
                        selected = selectedCategoryId == category.id,
                        label = category.name,
                        leadingIcon = resolveCategoryIcon(
                            iconResourceName = category.iconResourceName,
                            categoryName = category.name,
                        ),
                        colors = SainggikChipDefaults.filterChipColors(
                            contentColor = SainggikTheme.colors.onSurface,
                            iconColor = SainggikTheme.colors.primary,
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

        if (hasAlreadyBudgetedCategory) {
            Text(
                text = stringResource(Res.string.desc_category_already_budgeted),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
private fun ExpenseCategorySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ExpenseCategorySection(
                categories = listOf(
                    BudgetManageState.Category(
                        id = 1L,
                        name = "Makanan & Minuman",
                        iconResourceName = "ic_food",
                        isAlreadyBudgeted = true,
                    ),
                    BudgetManageState.Category(
                        id = 2L,
                        name = "Transportasi",
                        iconResourceName = "ic_transport",
                    ),
                    BudgetManageState.Category(
                        id = 3L,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                    ),
                    BudgetManageState.Category(
                        id = 4L,
                        name = "Tagihan",
                        iconResourceName = "ic_bills",
                    ),
                    BudgetManageState.Category(
                        id = 5L,
                        name = "Hiburan",
                        iconResourceName = "ic_entertainment",
                    ),
                ),
                selectedCategoryId = 2L,
                onCategorySelected = {},
            )
        }
    }
}
