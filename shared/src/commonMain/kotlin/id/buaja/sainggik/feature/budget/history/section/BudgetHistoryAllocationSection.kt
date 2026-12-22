package id.buaja.sainggik.feature.budget.history.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_history_allocation_normal
import sainggik.shared.generated.resources.label_budget_history_allocation_overlimit
import sainggik.shared.generated.resources.label_budget_history_category_count
import sainggik.shared.generated.resources.title_budget_history_allocation
import kotlin.math.roundToLong

@Composable
internal fun BudgetHistoryAllocationSection(
    categories: List<BudgetHistoryState.Content.Category>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.title_budget_history_allocation),
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = stringResource(
                    Res.string.label_budget_history_category_count,
                    categories.size,
                ),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }

        SainggikCard(
            contentPadding = PaddingValues(0.dp),
        ) {
            categories.forEachIndexed { index, category ->
                BudgetHistoryAllocationRow(
                    category = category,
                )

                if (index < categories.lastIndex) {
                    HorizontalDivider(
                        color = SainggikTheme.colors.outlineVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun BudgetHistoryAllocationRow(
    category: BudgetHistoryState.Content.Category,
    modifier: Modifier = Modifier,
) {
    val iconContainerColor = if (category.isOverLimit) {
        SainggikTheme.colors.errorContainer
    } else {
        SainggikTheme.colors.surfaceContainer
    }
    val iconTint = if (category.isOverLimit) {
        SainggikTheme.colors.error
    } else {
        SainggikTheme.colors.primary
    }
    val formattedLimit = formatCurrency(
        amount = category.budgetAmount.roundToLong(),
        locale = AppLocale.INDONESIA,
    )
    val subtitleText = if (category.isOverLimit) {
        stringResource(
            Res.string.label_budget_history_allocation_overlimit,
            category.overLimitPercent,
            formattedLimit,
        )
    } else {
        stringResource(
            Res.string.label_budget_history_allocation_normal,
            category.progress,
            formattedLimit,
        )
    }
    val subtitleColor = if (category.isOverLimit) {
        SainggikTheme.colors.error
    } else {
        SainggikTheme.colors.onSurfaceVariant
    }
    val amountColor = if (category.isOverLimit) {
        SainggikTheme.colors.error
    } else {
        SainggikTheme.colors.onSurface
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconBadge(
            icon = resolveCategoryIcon(
                iconResourceName = category.iconResourceName,
                categoryName = category.name,
            ),
            containerSize = 40.dp,
            iconSize = 18.dp,
            shape = SainggikTheme.shapes.medium,
            containerColor = iconContainerColor,
            iconTint = iconTint,
        )

        Column(
            modifier = Modifier
                .weight(1f),
        ) {
            Text(
                text = category.name,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = subtitleText,
                style = SainggikTheme.typography.bodySmall,
                color = subtitleColor,
            )
        }

        Text(
            text = formatCurrency(
                amount = category.spentAmount.roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
            style = SainggikTheme.typography.titleSmall,
            color = amountColor,
            maxLines = 1,
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryAllocationSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BudgetHistoryAllocationSection(
                categories = listOf(
                    BudgetHistoryState.Content.Category(
                        budgetId = 1,
                        categoryId = 1,
                        name = "Makanan & Minuman",
                        iconResourceName = "ic_food",
                        budgetAmount = 1_500_000.0,
                        spentAmount = 1_650_000.0,
                        progress = 110,
                    ),
                    BudgetHistoryState.Content.Category(
                        budgetId = 2,
                        categoryId = 3,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                        budgetAmount = 1_500_000.0,
                        spentAmount = 1_320_000.0,
                        progress = 88,
                    ),
                    BudgetHistoryState.Content.Category(
                        budgetId = 3,
                        categoryId = 4,
                        name = "Tagihan",
                        iconResourceName = "ic_bills",
                        budgetAmount = 1_200_000.0,
                        spentAmount = 1_180_000.0,
                        progress = 98,
                    ),
                ),
            )
        }
    }
}
