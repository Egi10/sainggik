package id.buaja.sainggik.feature.budget.manage.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikCardDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Lock
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_expense_category
import sainggik.shared.generated.resources.label_locked

@Composable
internal fun LockedExpenseCategorySection(
    category: BudgetManageState.Category,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        colors = SainggikCardDefaults.cardColors(
            containerColor = SainggikTheme.colors.surfaceContainerLow,
        ),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterMd,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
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
                containerSize = 44.dp,
                iconSize = 22.dp,
                shape = SainggikTheme.shapes.medium,
                containerColor = SainggikTheme.colors.primary,
                iconTint = SainggikTheme.colors.onPrimary,
            )

            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = 2.dp,
                ),
            ) {
                Text(
                    text = stringResource(Res.string.label_expense_category),
                    style = SainggikTheme.typography.labelMedium,
                    color = SainggikTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = category.name,
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            StatusBadge(
                text = stringResource(Res.string.label_locked),
                leadingIcon = SainggikIcon.Lock,
                iconSize = 14.dp,
                containerColor = SainggikTheme.colors.surfaceContainerLowest,
                contentColor = SainggikTheme.colors.onSurfaceVariant,
                borderColor = SainggikTheme.colors.outlineVariant,
                contentPadding = PaddingValues(
                    horizontal = 10.dp,
                    vertical = 6.dp,
                ),
            )
        }
    }
}

@Preview
@Composable
private fun LockedExpenseCategorySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            LockedExpenseCategorySection(
                category = BudgetManageState.Category(
                    id = 1L,
                    name = "Makanan & Minuman",
                    iconResourceName = "ic_food",
                ),
            )
        }
    }
}
