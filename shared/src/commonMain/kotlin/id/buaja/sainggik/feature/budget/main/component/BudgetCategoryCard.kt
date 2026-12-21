package id.buaja.sainggik.feature.budget.main.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikInteractiveCard
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicator
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicatorDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.AccountBalanceWallet
import id.buaja.sainggik.core.designsystem.icon.collection.CardGiftcard
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.icon.collection.DirectionsCar
import id.buaja.sainggik.core.designsystem.icon.collection.Movie
import id.buaja.sainggik.core.designsystem.icon.collection.ReceiptLong
import id.buaja.sainggik.core.designsystem.icon.collection.Restaurant
import id.buaja.sainggik.core.designsystem.icon.collection.ShoppingBag
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.main.contract.BudgetState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_exceeded_amount
import sainggik.shared.generated.resources.label_budget_limit_amount
import sainggik.shared.generated.resources.label_budget_remaining_amount
import sainggik.shared.generated.resources.label_budget_spent_amount
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun BudgetCategoryCard(
    item: BudgetState.Active.Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val iconContainerColor = when (item.status) {
        BudgetState.Active.Category.Status.SAFE -> SainggikTheme.colors.surfaceContainer
        BudgetState.Active.Category.Status.WARNING -> SainggikTheme.colors.tertiaryContainer
        BudgetState.Active.Category.Status.EXCEEDED -> SainggikTheme.colors.errorContainer
    }
    val iconTint = when (item.status) {
        BudgetState.Active.Category.Status.SAFE -> SainggikTheme.colors.primary
        BudgetState.Active.Category.Status.WARNING -> SainggikTheme.colors.onTertiaryContainer
        BudgetState.Active.Category.Status.EXCEEDED -> SainggikTheme.colors.onErrorContainer
    }
    val badgeContainerColor = when (item.status) {
        BudgetState.Active.Category.Status.SAFE -> SainggikTheme.colors.secondaryContainer
        BudgetState.Active.Category.Status.WARNING -> SainggikTheme.colors.tertiaryContainer
        BudgetState.Active.Category.Status.EXCEEDED -> SainggikTheme.colors.errorContainer
    }
    val badgeContentColor = when (item.status) {
        BudgetState.Active.Category.Status.SAFE -> SainggikTheme.colors.onSecondaryContainer
        BudgetState.Active.Category.Status.WARNING -> SainggikTheme.colors.onTertiaryContainer
        BudgetState.Active.Category.Status.EXCEEDED -> SainggikTheme.colors.onErrorContainer
    }

    val remainingText = if (item.remainingAmount < 0) {
        stringResource(
            Res.string.label_budget_exceeded_amount,
            formatCurrency(
                amount = abs(item.remainingAmount).roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
        )
    } else {
        stringResource(
            Res.string.label_budget_remaining_amount,
            formatCurrency(
                amount = item.remainingAmount.roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
        )
    }

    val remainingTextColor = if (item.remainingAmount < 0) {
        SainggikTheme.colors.error
    } else {
        SainggikTheme.colors.onSurfaceVariant
    }

    SainggikInteractiveCard(
        modifier = modifier
            .fillMaxWidth(),
        onClick = onClick,
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg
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
                    iconResourceName = item.iconResourceName,
                    categoryName = item.name,
                ),
                containerSize = 40.dp,
                iconSize = 18.dp,
                shape = SainggikTheme.shapes.medium,
                containerColor = iconContainerColor,
                iconTint = iconTint,
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = item.name,
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = remainingText,
                    style = SainggikTheme.typography.bodySmall,
                    color = remainingTextColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            StatusBadge(
                text = "${item.progress}%",
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        SainggikProgressIndicator(
            modifier = Modifier
                .fillMaxWidth(),
            progress = item.progress,
            showLabel = false,
            warningThreshold = 80, // TODO ini nanti harusnya dari data
            colors = SainggikProgressIndicatorDefaults.colors(
                warningColor = SainggikTheme.colors.tertiary,
            ),
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            )
        ) {
            Text(
                modifier = Modifier
                    .weight(1f),
                text = stringResource(
                    Res.string.label_budget_spent_amount,
                    formatCurrency(
                        amount = item.spentAmount.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                ),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = stringResource(
                    Res.string.label_budget_limit_amount,
                    formatCurrency(
                        amount = item.budgetAmount.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                ),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }
    }
}

private fun resolveCategoryIcon(
    iconResourceName: String?,
    categoryName: String,
): ImageVector {
    return when (iconResourceName) {
        "ic_food" -> SainggikIcon.Restaurant
        "ic_transport" -> SainggikIcon.DirectionsCar
        "ic_shopping" -> SainggikIcon.ShoppingBag
        "ic_bills" -> SainggikIcon.ReceiptLong
        "ic_entertainment" -> SainggikIcon.Movie
        "ic_salary" -> SainggikIcon.AccountBalanceWallet
        "ic_bonus" -> SainggikIcon.CardGiftcard
        "ic_investment" -> SainggikIcon.TrendingUp
        else -> {
            val normalized = categoryName.lowercase()
            when {
                normalized.contains("makan") || normalized.contains("minum") -> SainggikIcon.Restaurant
                normalized.contains("transport") -> SainggikIcon.DirectionsCar
                normalized.contains("belanja") -> SainggikIcon.ShoppingBag
                normalized.contains("tagihan") -> SainggikIcon.ReceiptLong
                normalized.contains("hiburan") -> SainggikIcon.Movie
                else -> SainggikIcon.Category
            }
        }
    }
}

@Preview
@Composable
private fun BudgetCategoryCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            BudgetCategoryCard(
                item = BudgetState.Active.Category(
                    budgetId = 1,
                    categoryId = 1,
                    name = "Makanan & Minuman",
                    iconResourceName = "ic_food",
                    budgetAmount = 1_500_000.0,
                    spentAmount = 1_275_000.0,
                    remainingAmount = 225_000.0,
                    progress = 85,
                    status = BudgetState.Active.Category.Status.WARNING,
                ),
                onClick = {},
            )

            BudgetCategoryCard(
                item = BudgetState.Active.Category(
                    budgetId = 2,
                    categoryId = 4,
                    name = "Tagihan",
                    iconResourceName = "ic_bills",
                    budgetAmount = 1_200_000.0,
                    spentAmount = 900_000.0,
                    remainingAmount = 300_000.0,
                    progress = 75,
                    status = BudgetState.Active.Category.Status.SAFE,
                ),
                onClick = {},
            )

            BudgetCategoryCard(
                item = BudgetState.Active.Category(
                    budgetId = 3,
                    categoryId = 3,
                    name = "Belanja",
                    iconResourceName = "ic_shopping",
                    budgetAmount = 1_000_000.0,
                    spentAmount = 1_150_000.0,
                    remainingAmount = -150_000.0,
                    progress = 115,
                    status = BudgetState.Active.Category.Status.EXCEEDED,
                ),
                onClick = {},
            )
        }
    }
}
