package id.buaja.sainggik.feature.report.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.report.contract.ReportState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_report_active_categories
import sainggik.shared.generated.resources.label_report_delta_down
import sainggik.shared.generated.resources.label_report_delta_stable
import sainggik.shared.generated.resources.label_report_delta_up
import sainggik.shared.generated.resources.label_report_status_over_limit
import sainggik.shared.generated.resources.label_report_status_within_limit
import sainggik.shared.generated.resources.label_report_total_cycle_expense
import sainggik.shared.generated.resources.title_report_category_portion
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun ReportCategoryBreakdownSection(
    categories: List<ReportState.Content.CategoryItem>,
    totalSpent: Double,
    modifier: Modifier = Modifier,
) {
    if (categories.isEmpty()) return

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.title_report_category_portion),
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = stringResource(
                    Res.string.label_report_active_categories,
                    categories.size,
                ),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }

        SainggikCard(
            modifier = Modifier.fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(
                all = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            CategoryProportionBar(
                categories = categories,
                totalSpent = totalSpent,
            )

            Spacer(
                modifier = Modifier.height(SainggikTheme.spacing.gutterSm),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(Res.string.label_report_total_cycle_expense),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Text(
                    text = formatCurrency(
                        amount = totalSpent.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                )
            }

            Spacer(
                modifier = Modifier.height(SainggikTheme.spacing.gutterMd),
            )

            HorizontalDivider(
                color = SainggikTheme.colors.outlineVariant,
            )

            Spacer(
                modifier = Modifier.height(SainggikTheme.spacing.gutterSm),
            )

            categories.forEachIndexed { index, category ->
                CategoryBreakdownRow(
                    category = category,
                    paletteIndex = index,
                )

                if (index < categories.lastIndex) {
                    Spacer(
                        modifier = Modifier.height(SainggikTheme.spacing.gutterSm),
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryProportionBar(
    categories: List<ReportState.Content.CategoryItem>,
    totalSpent: Double,
    modifier: Modifier = Modifier,
) {
    val activeSegments = categories
        .mapIndexedNotNull { index, item ->
            if (item.spentAmount > 0.0) {
                index to item.spentAmount.toFloat()
            } else {
                null
            }
        }

    if (totalSpent <= 0.0 || activeSegments.isEmpty()) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(shape = CircleShape)
                .background(color = SainggikTheme.colors.surfaceContainer),
        )
        return
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(shape = CircleShape),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        activeSegments.forEachIndexed { segmentPosition, segment ->
            val paletteIndex = segment.first
            val amount = segment.second
            val shape = when {
                activeSegments.size == 1 -> CircleShape
                segmentPosition == 0 -> RoundedCornerShape(
                    topStart = 10.dp,
                    bottomStart = 10.dp,
                )

                segmentPosition == activeSegments.lastIndex -> RoundedCornerShape(
                    topEnd = 10.dp,
                    bottomEnd = 10.dp,
                )

                else -> RoundedCornerShape(0.dp)
            }

            Box(
                modifier = Modifier
                    .weight(amount.coerceAtLeast(1f))
                    .height(10.dp)
                    .background(
                        color = categorySegmentColor(paletteIndex),
                        shape = shape,
                    ),
            )
        }
    }
}

@Composable
private fun CategoryBreakdownRow(
    category: ReportState.Content.CategoryItem,
    paletteIndex: Int,
    modifier: Modifier = Modifier,
) {
    val iconStyle = categoryIconStyle(paletteIndex)
    val dotColor = categorySegmentColor(paletteIndex)
    val deltaText = category.deltaPercent?.let { delta ->
        when {
            delta > 0 -> stringResource(Res.string.label_report_delta_up, delta)
            delta < 0 -> stringResource(Res.string.label_report_delta_down, abs(delta))
            else -> stringResource(Res.string.label_report_delta_stable)
        }
    }
    val metaText = if (deltaText != null) {
        "${category.sharePercent}% · $deltaText"
    } else {
        "${category.sharePercent}%"
    }
    val statusText = if (category.isOverLimit) {
        stringResource(Res.string.label_report_status_over_limit)
    } else {
        stringResource(Res.string.label_report_status_within_limit)
    }
    val statusColor = if (category.isOverLimit) {
        SainggikTheme.colors.error
    } else {
        SainggikTheme.colors.success
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = SainggikTheme.spacing.gutterXs),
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
            iconSize = 20.dp,
            shape = SainggikTheme.shapes.medium,
            containerColor = iconStyle.containerColor,
            iconTint = iconStyle.iconTint,
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = category.name,
                style = SainggikTheme.typography.titleMedium,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(shape = CircleShape)
                        .background(color = dotColor),
                )

                Text(
                    text = metaText,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = formatCurrency(
                    amount = category.spentAmount.roundToLong(),
                    locale = AppLocale.INDONESIA,
                ),
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
            )

            Text(
                text = statusText,
                style = SainggikTheme.typography.labelSmall,
                color = statusColor,
                maxLines = 1,
            )
        }
    }
}

private data class CategoryIconStyle(
    val containerColor: Color,
    val iconTint: Color,
)

@Composable
private fun categorySegmentColor(index: Int): Color {
    return when (index % 5) {
        0 -> SainggikTheme.colors.primary
        1 -> SainggikTheme.colors.tertiary
        2 -> SainggikTheme.colors.secondary
        3 -> SainggikTheme.colors.primaryContainer
        else -> SainggikTheme.colors.outlineVariant
    }
}

@Composable
private fun categoryIconStyle(index: Int): CategoryIconStyle {
    return when (index % 5) {
        0 -> CategoryIconStyle(
            containerColor = SainggikTheme.colors.primaryContainer,
            iconTint = SainggikTheme.colors.onPrimary,
        )

        1 -> CategoryIconStyle(
            containerColor = SainggikTheme.colors.tertiaryContainer,
            iconTint = SainggikTheme.colors.tertiary,
        )

        2 -> CategoryIconStyle(
            containerColor = SainggikTheme.colors.secondaryContainer,
            iconTint = SainggikTheme.colors.onSecondaryContainer,
        )

        3 -> CategoryIconStyle(
            containerColor = SainggikTheme.colors.surfaceContainer,
            iconTint = SainggikTheme.colors.primary,
        )

        else -> CategoryIconStyle(
            containerColor = SainggikTheme.colors.surfaceContainerHighest,
            iconTint = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@Preview
@Composable
private fun ReportCategoryBreakdownSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ReportCategoryBreakdownSection(
                totalSpent = 5_850_000.0,
                categories = listOf(
                    ReportState.Content.CategoryItem(
                        budgetId = 1,
                        categoryId = 1,
                        name = "Makanan & Minuman",
                        iconResourceName = "ic_food",
                        budgetAmount = 2_000_000.0,
                        spentAmount = 2_220_000.0,
                        sharePercent = 38,
                        deltaPercent = 14,
                        isOverLimit = true,
                    ),
                    ReportState.Content.CategoryItem(
                        budgetId = 2,
                        categoryId = 4,
                        name = "Tagihan & Utilitas",
                        iconResourceName = "ic_bills",
                        budgetAmount = 1_500_000.0,
                        spentAmount = 1_400_000.0,
                        sharePercent = 24,
                        deltaPercent = 0,
                        isOverLimit = false,
                    ),
                    ReportState.Content.CategoryItem(
                        budgetId = 3,
                        categoryId = 2,
                        name = "Transportasi",
                        iconResourceName = "ic_transport",
                        budgetAmount = 1_000_000.0,
                        spentAmount = 935_000.0,
                        sharePercent = 16,
                        deltaPercent = -12,
                        isOverLimit = false,
                    ),
                    ReportState.Content.CategoryItem(
                        budgetId = 4,
                        categoryId = 3,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                        budgetAmount = 1_000_000.0,
                        spentAmount = 820_000.0,
                        sharePercent = 14,
                        deltaPercent = -21,
                        isOverLimit = false,
                    ),
                    ReportState.Content.CategoryItem(
                        budgetId = 5,
                        categoryId = 5,
                        name = "Hiburan",
                        iconResourceName = "ic_entertainment",
                        budgetAmount = 500_000.0,
                        spentAmount = 475_000.0,
                        sharePercent = 8,
                        deltaPercent = -5,
                        isOverLimit = false,
                    ),
                ),
            )
        }
    }
}
