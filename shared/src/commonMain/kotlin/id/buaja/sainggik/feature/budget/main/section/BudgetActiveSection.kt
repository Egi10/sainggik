package id.buaja.sainggik.feature.budget.main.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikFilterChip
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.AddCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.InfoBanner
import id.buaja.sainggik.feature.budget.main.component.BudgetCategoryCard
import id.buaja.sainggik.feature.budget.main.component.BudgetSummaryHeroCard
import id.buaja.sainggik.feature.budget.main.contract.BudgetIntent
import id.buaja.sainggik.feature.budget.main.contract.BudgetState
import id.buaja.sainggik.feature.budget.main.contract.OnBudgetIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_budget_bulk_entry
import sainggik.shared.generated.resources.empty_budget_filter_near_limit
import sainggik.shared.generated.resources.empty_budget_filter_near_limit_title
import sainggik.shared.generated.resources.empty_budget_filter_safe
import sainggik.shared.generated.resources.empty_budget_filter_safe_title
import sainggik.shared.generated.resources.empty_no_budgets_desc
import sainggik.shared.generated.resources.empty_no_budgets_title
import sainggik.shared.generated.resources.filter_budget_all
import sainggik.shared.generated.resources.filter_budget_near_limit
import sainggik.shared.generated.resources.filter_budget_safe
import sainggik.shared.generated.resources.label_budget_warning_all
import sainggik.shared.generated.resources.label_budget_warning_count
import sainggik.shared.generated.resources.title_budget_per_category

@Composable
internal fun BudgetActiveSection(
    state: BudgetState.Active,
    onIntent: OnBudgetIntent,
    modifier: Modifier = Modifier,
) {
    val filteredCategories = state.filteredCategories

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = SainggikTheme.spacing.pageMargin,
            end = SainggikTheme.spacing.pageMargin,
            top = SainggikTheme.spacing.gutterSm,
            bottom = SainggikTheme.spacing.gutterXl,
        ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        item(key = "hero_summary") {
            BudgetSummaryHeroCard(
                shortPeriodLabel = state.shortPeriodLabel,
                nextResetDateLabel = state.nextResetDateLabel,
                totalRemaining = state.totalRemaining,
                totalSpent = state.totalSpent,
                totalLimit = state.totalLimit,
                usedPercentage = state.usedPercentage,
                onHistoryClick = {
                    onIntent.invoke(BudgetIntent.OnHistoryClick)
                },
            )
        }

        if (state.shouldShowWarningBanner) {
            item(key = "warning_banner") {
                val warningMessage = if (
                    state.categories.isNotEmpty() &&
                    state.warningCategoryCount >= state.categories.size
                ) {
                    stringResource(Res.string.label_budget_warning_all)
                } else {
                    stringResource(
                        Res.string.label_budget_warning_count,
                        state.warningCategoryCount,
                    )
                }

                InfoBanner(
                    icon = SainggikIcon.Warning,
                    message = warningMessage,
                    onDismiss = {
                        onIntent.invoke(BudgetIntent.OnDismissWarningBanner)
                    },
                )
            }
        }

        item(key = "filter_chips") {
            BudgetFilterRow(
                selectedFilter = state.selectedFilter,
                onFilterSelected = { filter ->
                    onIntent.invoke(BudgetIntent.OnFilterSelected(filter = filter))
                },
            )
        }

        item(key = "section_title") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = stringResource(Res.string.title_budget_per_category),
                    style = SainggikTheme.typography.titleLarge,
                    color = SainggikTheme.colors.onSurface,
                )

                SainggikButton(
                    text = stringResource(Res.string.button_budget_bulk_entry),
                    leadingIcon = SainggikIcon.AddCircle,
                    size = SainggikButtonSize.Small,
                    colors = SainggikButtonDefaults.secondaryColors(
                        contentColor = SainggikTheme.colors.primary,
                        borderColor = SainggikTheme.colors.outlineVariant,
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 12.dp,
                        vertical = 4.dp,
                    ),
                    onClick = {
                        onIntent.invoke(BudgetIntent.OnBulkAddBudgetClick)
                    },
                )
            }
        }

        if (filteredCategories.isEmpty()) {
            item(key = "empty_filtered") {
                when (state.selectedFilter) {
                    BudgetState.Active.Filter.NEAR_LIMIT -> {
                        BudgetFilteredEmptyCard(
                            icon = SainggikIcon.CheckCircle,
                            iconContainerColor = SainggikTheme.colors.secondaryContainer,
                            iconTint = SainggikTheme.colors.onSecondaryContainer,
                            title = stringResource(Res.string.empty_budget_filter_near_limit_title),
                            description = stringResource(Res.string.empty_budget_filter_near_limit),
                        )
                    }

                    BudgetState.Active.Filter.SAFE -> {
                        BudgetFilteredEmptyCard(
                            icon = SainggikIcon.Warning,
                            iconContainerColor = SainggikTheme.colors.tertiaryContainer,
                            iconTint = SainggikTheme.colors.onTertiaryContainer,
                            title = stringResource(Res.string.empty_budget_filter_safe_title),
                            description = stringResource(Res.string.empty_budget_filter_safe),
                        )
                    }

                    BudgetState.Active.Filter.ALL -> {
                        BudgetFilteredEmptyCard(
                            icon = SainggikIcon.Budget,
                            iconContainerColor = SainggikTheme.colors.surfaceContainer,
                            iconTint = SainggikTheme.colors.primary,
                            title = stringResource(Res.string.empty_no_budgets_title),
                            description = stringResource(Res.string.empty_no_budgets_desc),
                        )
                    }
                }
            }
        } else {
            items(
                items = filteredCategories,
                key = { it.budgetId },
            ) { item ->
                BudgetCategoryCard(
                    item = item,
                    onClick = {
                        onIntent.invoke(
                            BudgetIntent.OnBudgetItemClick(budgetId = item.budgetId),
                        )
                    },
                )
            }
        }
    }
}

@Composable
private fun BudgetFilterRow(
    selectedFilter: BudgetState.Active.Filter,
    onFilterSelected: (BudgetState.Active.Filter) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BudgetState.Active.Filter.entries.forEach { filter ->
            val label = when (filter) {
                BudgetState.Active.Filter.ALL -> stringResource(Res.string.filter_budget_all)
                BudgetState.Active.Filter.NEAR_LIMIT -> stringResource(Res.string.filter_budget_near_limit)
                BudgetState.Active.Filter.SAFE -> stringResource(Res.string.filter_budget_safe)
            }

            SainggikFilterChip(
                selected = selectedFilter == filter,
                label = label,
                contentPadding = PaddingValues(
                    vertical = SainggikTheme.spacing.gutterXs,
                    horizontal = SainggikTheme.spacing.gutterLg
                ),
                onClick = {
                    onFilterSelected(filter)
                },
            )
        }
    }
}

@Composable
private fun BudgetFilteredEmptyCard(
    icon: ImageVector,
    iconContainerColor: Color,
    iconTint: Color,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.section,
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconBadge(
            icon = icon,
            containerColor = iconContainerColor,
            iconTint = iconTint,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd),
        )

        Text(
            text = title,
            style = SainggikTheme.typography.titleLarge,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXs),
        )

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

private val previewWarningCategory = BudgetState.Active.Category(
    budgetId = 1,
    categoryId = 1,
    name = "Makanan & Minuman",
    iconResourceName = "ic_food",
    budgetAmount = 1_500_000.0,
    spentAmount = 1_275_000.0,
    remainingAmount = 225_000.0,
    progress = 85,
    status = BudgetState.Active.Category.Status.WARNING,
)

private val previewSafeCategory = BudgetState.Active.Category(
    budgetId = 2,
    categoryId = 4,
    name = "Tagihan",
    iconResourceName = "ic_bills",
    budgetAmount = 1_200_000.0,
    spentAmount = 900_000.0,
    remainingAmount = 300_000.0,
    progress = 75,
    status = BudgetState.Active.Category.Status.SAFE,
)

private fun previewBudgetActiveState(
    selectedFilter: BudgetState.Active.Filter = BudgetState.Active.Filter.ALL,
    categories: List<BudgetState.Active.Category> = listOf(
        previewWarningCategory,
        previewSafeCategory,
    ),
    totalLimit: Double = 6_000_000.0,
    totalSpent: Double = 4_050_000.0,
    totalRemaining: Double = totalLimit - totalSpent,
    usedPercentage: Int = 68,
    warningCategoryCount: Int = categories.count { item ->
        (item.status == BudgetState.Active.Category.Status.WARNING) || (item.status == BudgetState.Active.Category.Status.EXCEEDED)
    },
): BudgetState.Active = BudgetState.Active(
    periodLabel = "26 Des 2026 – 25 Jan 2027",
    shortPeriodLabel = "26 Des – 25 Jan",
    nextResetDateLabel = "26 Jan 2027",
    totalLimit = totalLimit,
    totalSpent = totalSpent,
    totalRemaining = totalRemaining,
    usedPercentage = usedPercentage,
    warningCategoryCount = warningCategoryCount,
    selectedFilter = selectedFilter,
    categories = categories,
)

@Preview(name = "Filter - Semua")
@Composable
private fun BudgetActiveSectionAllPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetActiveSection(
                state = previewBudgetActiveState(
                    selectedFilter = BudgetState.Active.Filter.ALL,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview(name = "Filter - Hampir Habis")
@Composable
private fun BudgetActiveSectionNearLimitPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetActiveSection(
                state = previewBudgetActiveState(
                    selectedFilter = BudgetState.Active.Filter.NEAR_LIMIT,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview(name = "Filter - Aman")
@Composable
private fun BudgetActiveSectionSafePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetActiveSection(
                state = previewBudgetActiveState(
                    selectedFilter = BudgetState.Active.Filter.SAFE,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview(name = "Filter - Hampir Habis (Empty)")
@Composable
private fun BudgetActiveSectionNearLimitEmptyPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetActiveSection(
                state = previewBudgetActiveState(
                    selectedFilter = BudgetState.Active.Filter.NEAR_LIMIT,
                    categories = listOf(previewSafeCategory),
                    totalLimit = 6_000_000.0,
                    totalSpent = 2_550_000.0,
                    usedPercentage = 43,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview(name = "Filter - Aman (Empty)")
@Composable
private fun BudgetActiveSectionSafeEmptyPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetActiveSection(
                state = previewBudgetActiveState(
                    selectedFilter = BudgetState.Active.Filter.SAFE,
                    categories = listOf(previewWarningCategory),
                    totalLimit = 6_000_000.0,
                    totalSpent = 5_580_000.0,
                    usedPercentage = 93,
                ),
                onIntent = {},
            )
        }
    }
}

@Preview(name = "Filter - Semua (Empty)")
@Composable
private fun BudgetActiveSectionEmptyPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetActiveSection(
                state = previewBudgetActiveState(
                    selectedFilter = BudgetState.Active.Filter.ALL,
                    categories = emptyList(),
                ),
                onIntent = {},
            )
        }
    }
}
