package id.buaja.sainggik.feature.activity.main.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import id.buaja.sainggik.core.ui.ListItemRow
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun ActivityTransactionGroupCard(
    group: ActivityState.UiState.Active.TransactionGroup,
    onTransactionClick: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isPositiveNet = group.netAmount > 0.0
    val netAmountLabel = buildString {
        append(if (group.netAmount >= 0.0) "+" else "-")
        append(
            formatCurrency(
                amount = abs(group.netAmount).roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
        )
    }
    val netAmountColor = if (isPositiveNet) {
        SainggikTheme.colors.success
    } else {
        SainggikTheme.colors.onSurfaceVariant
    }

    Column(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier
                    .weight(1f),
                text = group.dateLabel,
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = netAmountLabel,
                style = SainggikTheme.typography.labelMedium,
                color = netAmountColor,
                maxLines = 1,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm),
        )

        SainggikCard(
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(0.dp),
        ) {
            group.items.forEachIndexed { index, item ->
                ActivityTransactionRow(
                    item = item,
                    onClick = {
                        onTransactionClick(item.id)
                    },
                )

                if (index < group.items.lastIndex) {
                    HorizontalDivider(
                        color = SainggikTheme.colors.outlineVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun ActivityTransactionRow(
    item: ActivityState.UiState.Active.TransactionItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isIncome = item.type == ActivityState.UiState.Active.TransactionType.INCOME
    val iconContainerColor = if (isIncome) {
        SainggikTheme.colors.secondaryContainer
    } else {
        SainggikTheme.colors.surfaceContainer
    }
    val iconTint = if (isIncome) {
        SainggikTheme.colors.onSecondaryContainer
    } else {
        SainggikTheme.colors.primary
    }
    val amountColor = if (isIncome) {
        SainggikTheme.colors.success
    } else {
        SainggikTheme.colors.error
    }
    val formattedAmount = buildString {
        append(if (isIncome) "+" else "-")
        append(
            formatCurrency(
                amount = abs(item.amount).roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
        )
    }

    ListItemRow(
        modifier = modifier,
        icon = resolveCategoryIcon(
            iconResourceName = item.iconResourceName,
            categoryName = item.categoryName,
        ),
        title = item.title,
        subtitle = "${item.categoryName} · ${item.timeOrDateLabel}",
        trailingText = formattedAmount,
        onClick = onClick,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint,
        trailingTextColor = amountColor,
    )
}

@Preview
@Composable
private fun ActivityTransactionGroupCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            ActivityTransactionGroupCard(
                group = ActivityState.UiState.Active.TransactionGroup(
                    id = "2026-12-18",
                    dateLabel = "Hari ini · 18 Des 2026",
                    netAmount = -52_500.0,
                    items = listOf(
                        ActivityState.UiState.Active.TransactionItem(
                            id = 1L,
                            title = "Kopi Kenangan",
                            categoryName = "Makanan & Minuman",
                            timeOrDateLabel = "09:42",
                            iconResourceName = "ic_food",
                            amount = 28_000.0,
                            type = ActivityState.UiState.Active.TransactionType.EXPENSE,
                        ),
                        ActivityState.UiState.Active.TransactionItem(
                            id = 2L,
                            title = "GoRide ke Stasiun",
                            categoryName = "Transportasi",
                            timeOrDateLabel = "08:15",
                            iconResourceName = "ic_transport",
                            amount = 24_500.0,
                            type = ActivityState.UiState.Active.TransactionType.EXPENSE,
                        ),
                    ),
                ),
                onTransactionClick = {},
            )

            ActivityTransactionGroupCard(
                group = ActivityState.UiState.Active.TransactionGroup(
                    id = "2026-12-15",
                    dateLabel = "15 Des 2026",
                    netAmount = 12_315_000.0,
                    items = listOf(
                        ActivityState.UiState.Active.TransactionItem(
                            id = 3L,
                            title = "Gaji Bulanan",
                            categoryName = "Gaji",
                            timeOrDateLabel = "08:00",
                            iconResourceName = "ic_salary",
                            amount = 12_500_000.0,
                            type = ActivityState.UiState.Active.TransactionType.INCOME,
                        ),
                        ActivityState.UiState.Active.TransactionItem(
                            id = 4L,
                            title = "Tiket Bioskop",
                            categoryName = "Hiburan",
                            timeOrDateLabel = "19:30",
                            iconResourceName = "ic_entertainment",
                            amount = 185_000.0,
                            type = ActivityState.UiState.Active.TransactionType.EXPENSE,
                        ),
                    ),
                ),
                onTransactionClick = {},
            )
        }
    }
}
