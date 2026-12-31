package id.buaja.sainggik.feature.budget.bulk.section

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.bulk.component.BulkBudgetCategoryCard
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.BulkMode
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.IncomeCapacityStatus
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_clear_selection
import sainggik.shared.generated.resources.button_select_all
import sainggik.shared.generated.resources.desc_category_already_budgeted
import sainggik.shared.generated.resources.label_budget_bulk_active_count
import sainggik.shared.generated.resources.label_budget_bulk_categories_in_cycle
import sainggik.shared.generated.resources.label_budget_bulk_exceeded_short
import sainggik.shared.generated.resources.label_budget_bulk_select_header

@Composable
internal fun BulkCategorySelectionSection(
    state: BudgetBulkManageState,
    mode: BulkMode,
    onToggleSelectAll: () -> Unit,
    onToggleCategory: (Long) -> Unit,
    onAmountChanged: (Long, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val overflowLimits = state.itemOverflowLimits
    val shortfallFormatted = remember(state.amountShortfall) {
        formatCurrency(amount = state.amountShortfall, locale = AppLocale.INDONESIA)
    }

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd
        ),
    ) {
        when (mode) {
            is BulkMode.AllBudgeted -> {
                AllBudgetedHeader(
                    budgetedCount = mode.budgetedCount,
                    totalCategories = mode.totalCategories,
                )
            }

            BulkMode.Loading,
            is BulkMode.Editable,
                -> {
                val editableMode = mode as? BulkMode.Editable
                SelectableCategoriesHeader(
                    isExceeding = editableMode?.capacityStatus ==
                            IncomeCapacityStatus.EXCEEDS_AVAILABLE,
                    shortfallFormatted = shortfallFormatted,
                    hasSelectableItems = state.selectableItems.isNotEmpty(),
                    areAllSelectableSelected = state.areAllSelectableSelected,
                    hasAlreadyBudgeted = editableMode?.hasAlreadyBudgeted == true,
                    onToggleSelectAll = onToggleSelectAll,
                )
            }
        }

        state.items.forEach { item ->
            BulkBudgetCategoryCard(
                item = item,
                activeLimitAmount = state.activeLimitForCategory(item.categoryId),
                maxAllowedAmount = overflowLimits[item.categoryId],
                onToggleClick = {
                    onToggleCategory(item.categoryId)
                },
                onAmountChanged = { value ->
                    onAmountChanged(item.categoryId, value)
                },
            )
        }
    }
}

@Composable
private fun AllBudgetedHeader(
    budgetedCount: Int,
    totalCategories: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(Res.string.label_budget_bulk_categories_in_cycle),
            style = SainggikTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.SemiBold,
            ),
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        Text(
            text = stringResource(
                Res.string.label_budget_bulk_active_count,
                budgetedCount,
                totalCategories,
            ),
            style = SainggikTheme.typography.labelMedium.copy(
                fontFeatureSettings = "tnum",
            ),
            color = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun SelectableCategoriesHeader(
    isExceeding: Boolean,
    shortfallFormatted: String,
    hasSelectableItems: Boolean,
    areAllSelectableSelected: Boolean,
    hasAlreadyBudgeted: Boolean,
    onToggleSelectAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = 6.dp,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.label_budget_bulk_select_header),
                style = SainggikTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                ),
                color = SainggikTheme.colors.onSurfaceVariant,
            )

            SelectableHeaderAction(
                isExceeding = isExceeding,
                shortfallFormatted = shortfallFormatted,
                hasSelectableItems = hasSelectableItems,
                areAllSelectableSelected = areAllSelectableSelected,
                onToggleSelectAll = onToggleSelectAll,
            )
        }

        if (hasAlreadyBudgeted) {
            Text(
                text = stringResource(Res.string.desc_category_already_budgeted),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SelectableHeaderAction(
    isExceeding: Boolean,
    shortfallFormatted: String,
    hasSelectableItems: Boolean,
    areAllSelectableSelected: Boolean,
    onToggleSelectAll: () -> Unit,
) {
    when {
        isExceeding -> {
            Text(
                text = stringResource(
                    Res.string.label_budget_bulk_exceeded_short,
                    shortfallFormatted,
                ),
                style = SainggikTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontFeatureSettings = "tnum",
                ),
                color = SainggikTheme.colors.error,
            )
        }

        hasSelectableItems -> {
            val actionText = if (areAllSelectableSelected) {
                stringResource(Res.string.button_clear_selection)
            } else {
                stringResource(Res.string.button_select_all)
            }
            Text(
                modifier = Modifier
                    .clip(shape = SainggikTheme.shapes.small)
                    .clickable(onClick = onToggleSelectAll)
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                text = actionText,
                style = SainggikTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                ),
                color = SainggikTheme.colors.primary,
            )
        }
    }
}

@Preview
@Composable
private fun BulkCategorySelectionSelectablePreview() {
    val state = BudgetBulkManageState(
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 1L,
                name = "Makanan Sehari-hari",
                iconResourceName = "ic_food",
                isSelected = true,
                amountInput = "2000000",
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 2L,
                name = "Belanja",
                iconResourceName = "ic_shopping",
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 3L,
                name = "Hiburan",
                iconResourceName = "ic_entertainment",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkCategorySelectionSection(
                state = state,
                mode = state.mode,
                onToggleSelectAll = {},
                onToggleCategory = {},
                onAmountChanged = { _, _ -> },
            )
        }
    }
}

@Preview
@Composable
private fun BulkCategorySelectionPartialBudgetedPreview() {
    val state = BudgetBulkManageState(
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        budgetedCategoryIds = setOf(1L),
        existingAllocations = listOf(
            BudgetBulkManageState.AllocatedBudget(10L, 1L, "Makanan Sehari-hari", 1_500_000L),
        ),
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 1L,
                name = "Makanan Sehari-hari",
                iconResourceName = "ic_food",
                isAlreadyBudgeted = true,
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 2L,
                name = "Tagihan & Utilitas",
                iconResourceName = "ic_bills",
                isSelected = true,
                amountInput = "1200000",
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 3L,
                name = "Belanja",
                iconResourceName = "ic_shopping",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkCategorySelectionSection(
                state = state,
                mode = state.mode,
                onToggleSelectAll = {},
                onToggleCategory = {},
                onAmountChanged = { _, _ -> },
            )
        }
    }
}

@Preview
@Composable
private fun BulkCategorySelectionExceededPreview() {
    val state = BudgetBulkManageState(
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 1L,
                name = "Makanan Sehari-hari",
                iconResourceName = "ic_food",
                isSelected = true,
                amountInput = "3500000",
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 2L,
                name = "Transportasi",
                iconResourceName = "ic_transport",
                isSelected = true,
                amountInput = "2200000",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkCategorySelectionSection(
                state = state,
                mode = state.mode,
                onToggleSelectAll = {},
                onToggleCategory = {},
                onAmountChanged = { _, _ -> },
            )
        }
    }
}

@Preview
@Composable
private fun BulkCategorySelectionAllBudgetedPreview() {
    val state = BudgetBulkManageState(
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        budgetedCategoryIds = setOf(1L, 2L),
        existingAllocations = listOf(
            BudgetBulkManageState.AllocatedBudget(10L, 1L, "Makanan Sehari-hari", 1_500_000L),
            BudgetBulkManageState.AllocatedBudget(11L, 2L, "Transportasi", 1_000_000L),
        ),
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                1L,
                "Makanan Sehari-hari",
                "ic_food",
                isAlreadyBudgeted = true,
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                2L,
                "Transportasi",
                "ic_transport",
                isAlreadyBudgeted = true,
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkCategorySelectionSection(
                state = state,
                mode = state.mode,
                onToggleSelectAll = {},
                onToggleCategory = {},
                onAmountChanged = { _, _ -> },
            )
        }
    }
}
