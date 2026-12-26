package id.buaja.sainggik.feature.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikChipDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikFilterChip
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.ListItemRow
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.home.contract.HomeState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_home_empty_filtered
import sainggik.shared.generated.resources.label_home_all
import sainggik.shared.generated.resources.label_home_filter_all
import sainggik.shared.generated.resources.label_home_filter_expense
import sainggik.shared.generated.resources.label_home_filter_income
import sainggik.shared.generated.resources.label_home_today
import sainggik.shared.generated.resources.label_home_yesterday
import sainggik.shared.generated.resources.title_home_recent_transactions
import kotlin.math.roundToLong

@Composable
internal fun HomeRecentTransactionsSection(
    transactions: List<HomeState.RecentTransactionItem>,
    selectedFilter: HomeState.TransactionFilter,
    onFilterSelected: (HomeState.TransactionFilter) -> Unit,
    onAllClick: () -> Unit,
    onTransactionClick: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
    ) {
        HomeSectionHeader(
            title = stringResource(Res.string.title_home_recent_transactions),
            actionText = stringResource(Res.string.label_home_all),
            onActionClick = onAllClick,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
        ) {
            HomeState.TransactionFilter.entries.forEach { filter ->
                val label = when (filter) {
                    HomeState.TransactionFilter.ALL -> stringResource(Res.string.label_home_filter_all)
                    HomeState.TransactionFilter.EXPENSE -> stringResource(Res.string.label_home_filter_expense)
                    HomeState.TransactionFilter.INCOME -> stringResource(Res.string.label_home_filter_income)
                }

                SainggikFilterChip(
                    selected = filter == selectedFilter,
                    label = label,
                    onClick = { onFilterSelected(filter) },
                    colors = SainggikChipDefaults.filterChipColors(
                        containerColor = SainggikTheme.colors.surfaceContainerLowest,
                        contentColor = SainggikTheme.colors.onSurfaceVariant,
                        borderColor = SainggikTheme.colors.outlineVariant,
                        selectedContainerColor = SainggikTheme.colors.primary,
                        selectedContentColor = SainggikTheme.colors.onPrimary,
                    ),
                )
            }
        }

        SainggikCard(
            modifier = Modifier.fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(0.dp),
        ) {
            if (transactions.isEmpty()) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(all = SainggikTheme.spacing.gutterLg),
                    text = stringResource(Res.string.desc_home_empty_filtered),
                    style = SainggikTheme.typography.bodyMedium,
                    color = SainggikTheme.colors.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            } else {
                transactions.forEachIndexed { index, item ->
                    val isIncome = item.type == TypeCategory.INCOME
                    val dateLabel = when {
                        item.isToday -> stringResource(Res.string.label_home_today)
                        item.isYesterday -> stringResource(Res.string.label_home_yesterday)
                        else -> item.formattedDate
                    }
                    val formattedAmount = formatCurrency(
                        amount = item.amount.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    )

                    ListItemRow(
                        icon = resolveCategoryIcon(
                            iconResourceName = item.iconResourceName,
                            categoryName = item.categoryName,
                        ),
                        title = item.title,
                        subtitle = "${item.categoryName} · $dateLabel",
                        trailingText = if (isIncome) "+$formattedAmount" else "-$formattedAmount",
                        iconContainerColor = if (isIncome) {
                            SainggikTheme.colors.secondaryContainer
                        } else {
                            SainggikTheme.colors.surfaceContainer
                        },
                        iconTint = if (isIncome) {
                            SainggikTheme.colors.onSecondaryContainer
                        } else {
                            SainggikTheme.colors.primary
                        },
                        trailingTextColor = if (isIncome) {
                            SainggikTheme.colors.success
                        } else {
                            SainggikTheme.colors.error
                        },
                        onClick = { onTransactionClick(item.id) },
                    )

                    if (index < transactions.lastIndex) {
                        HorizontalDivider(color = SainggikTheme.colors.outlineVariant)
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun HomeRecentTransactionsSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            HomeRecentTransactionsSection(
                transactions = previewHomeActiveState().allRecentTransactions,
                selectedFilter = HomeState.TransactionFilter.ALL,
                onFilterSelected = {},
                onAllClick = {},
                onTransactionClick = {},
            )
        }
    }
}
