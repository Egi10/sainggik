package id.buaja.sainggik.feature.category.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.designsystem.icon.collection.Edit
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.ListItemRow
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_category_custom
import sainggik.shared.generated.resources.label_category_default
import sainggik.shared.generated.resources.label_category_delete_action
import sainggik.shared.generated.resources.label_category_edit_action
import sainggik.shared.generated.resources.label_category_no_transaction
import sainggik.shared.generated.resources.label_category_transaction_count

@Composable
internal fun CategoryListCard(
    categories: List<CategoryOverview>,
    onEditClick: (CategoryOverview) -> Unit,
    onDeleteClick: (CategoryOverview) -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(all = 0.dp),
    ) {
        categories.forEachIndexed { index, category ->
            CategoryRowItem(
                category = category,
                onEditClick = { onEditClick(category) },
                onDeleteClick = { onDeleteClick(category) },
            )

            if (index < categories.lastIndex) {
                HorizontalDivider(
                    color = SainggikTheme.colors.outlineVariant.copy(alpha = 0.7f),
                    thickness = 1.dp,
                )
            }
        }
    }
}

@Composable
private fun CategoryRowItem(
    category: CategoryOverview,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val originLabel = if (category.isDefault) {
        stringResource(Res.string.label_category_default)
    } else {
        stringResource(Res.string.label_category_custom)
    }
    val subtitle = if (category.transactionCount > 0L) {
        stringResource(
            Res.string.label_category_transaction_count,
            originLabel,
            category.transactionCount,
        )
    } else {
        stringResource(
            Res.string.label_category_no_transaction,
            originLabel,
        )
    }
    val iconContainerColor = if (category.isDefault) {
        SainggikTheme.colors.surfaceContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val iconTint = if (category.isDefault) {
        SainggikTheme.colors.primary
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }

    ListItemRow(
        modifier = modifier,
        icon = resolveCategoryIcon(
            iconResourceName = category.iconResourceName,
            categoryName = category.name,
        ),
        title = category.name,
        subtitle = subtitle,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint,
        trailingContent = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CategoryActionIcon(
                    icon = SainggikIcon.Edit,
                    tint = SainggikTheme.colors.onSurfaceVariant,
                    contentDescription = stringResource(
                        Res.string.label_category_edit_action,
                        category.name,
                    ),
                    onClick = onEditClick,
                )

                CategoryActionIcon(
                    icon = SainggikIcon.Delete,
                    tint = SainggikTheme.colors.error,
                    contentDescription = stringResource(
                        Res.string.label_category_delete_action,
                        category.name,
                    ),
                    onClick = onDeleteClick,
                )
            }
        },
    )
}

@Composable
private fun CategoryActionIcon(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(36.dp)
            .clip(shape = SainggikTheme.shapes.full)
            .rippleClickable(
                onClick = onClick,
                role = Role.Button,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            modifier = Modifier.size(18.dp),
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
        )
    }
}

@Preview
@Composable
private fun CategoryListCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            CategoryListCard(
                categories = listOf(
                    CategoryOverview(
                        id = 1L,
                        name = "Makanan & Minuman",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_food",
                        transactionCount = 12L,
                        isDefault = true,
                    ),
                    CategoryOverview(
                        id = 2L,
                        name = "Transportasi",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_transport",
                        transactionCount = 8L,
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
                ),
                onEditClick = {},
                onDeleteClick = {},
            )
        }
    }
}
