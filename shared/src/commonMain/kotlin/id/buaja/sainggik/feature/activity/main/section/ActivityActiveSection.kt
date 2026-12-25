package id.buaja.sainggik.feature.activity.main.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikFilterChip
import id.buaja.sainggik.core.designsystem.components.SainggikSearchField
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldSize
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.RestartAlt
import id.buaja.sainggik.core.designsystem.icon.collection.Search
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.feature.activity.main.component.ActivitySummaryCards
import id.buaja.sainggik.feature.activity.main.component.ActivityTransactionGroupCard
import id.buaja.sainggik.feature.activity.main.contract.ActivityIntent
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import id.buaja.sainggik.feature.activity.main.contract.OnActivityIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_reset_search_filter
import sainggik.shared.generated.resources.desc_activity_not_found_filter_only
import sainggik.shared.generated.resources.desc_activity_not_found_with_query
import sainggik.shared.generated.resources.filter_budget_all
import sainggik.shared.generated.resources.label_activity_filter_type_all
import sainggik.shared.generated.resources.label_activity_filter_type_expense
import sainggik.shared.generated.resources.label_activity_filter_type_income
import sainggik.shared.generated.resources.label_expenses
import sainggik.shared.generated.resources.label_income
import sainggik.shared.generated.resources.placeholder_search_activity
import sainggik.shared.generated.resources.title_activity_not_found

@Composable
internal fun ActivityActiveSection(
    state: ActivityState.UiState.Active,
    periodLabel: String,
    onIntent: OnActivityIntent,
    modifier: Modifier = Modifier,
) {
    val filteredGroups = state.filteredGroups

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = SainggikTheme.spacing.pageMargin,
            end = SainggikTheme.spacing.pageMargin,
            top = SainggikTheme.spacing.gutterXs,
            bottom = SainggikTheme.spacing.gutterXl,
        ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        item(key = "summary_cards") {
            ActivitySummaryCards(
                totalIncome = state.totalIncome,
                totalExpense = state.totalExpense,
            )
        }

        item(key = "search_and_filter") {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd,
                ),
            ) {
                SainggikSearchField(
                    value = state.searchQuery,
                    onValueChange = { query ->
                        onIntent.invoke(ActivityIntent.OnSearchQueryChange(query = query))
                    },
                    placeholder = stringResource(Res.string.placeholder_search_activity),
                    size = SainggikTextFieldSize.Small,
                )

                ActivityFilterRow(
                    selectedFilter = state.selectedFilter,
                    onFilterSelected = { filter ->
                        onIntent.invoke(ActivityIntent.OnFilterSelected(filter = filter))
                    },
                )
            }
        }

        if (filteredGroups.isEmpty()) {
            item(key = "empty_filtered") {
                ActivityFilteredEmptyCard(
                    searchQuery = state.searchQuery,
                    selectedFilter = state.selectedFilter,
                    periodLabel = periodLabel,
                    onResetClick = {
                        onIntent.invoke(ActivityIntent.OnResetSearchAndFilter)
                    },
                )
            }
        } else {
            items(
                items = filteredGroups,
                key = { it.id },
            ) { group ->
                ActivityTransactionGroupCard(
                    group = group,
                    onTransactionClick = { transactionId ->
                        onIntent.invoke(
                            ActivityIntent.OnTransactionItemClick(transactionId = transactionId),
                        )
                    },
                )
            }
        }
    }
}

@Composable
private fun ActivityFilterRow(
    selectedFilter: ActivityState.UiState.Active.Filter,
    onFilterSelected: (ActivityState.UiState.Active.Filter) -> Unit,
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
        ActivityState.UiState.Active.Filter.entries.forEach { filter ->
            val label = when (filter) {
                ActivityState.UiState.Active.Filter.ALL -> {
                    stringResource(Res.string.filter_budget_all)
                }

                ActivityState.UiState.Active.Filter.EXPENSE -> {
                    stringResource(Res.string.label_expenses)
                }

                ActivityState.UiState.Active.Filter.INCOME -> {
                    stringResource(Res.string.label_income)
                }
            }

            SainggikFilterChip(
                selected = selectedFilter == filter,
                label = label,
                contentPadding = PaddingValues(
                    vertical = SainggikTheme.spacing.gutterXs,
                    horizontal = SainggikTheme.spacing.gutterLg,
                ),
                onClick = {
                    onFilterSelected(filter)
                },
            )
        }
    }
}

@Composable
private fun ActivityFilteredEmptyCard(
    searchQuery: String,
    selectedFilter: ActivityState.UiState.Active.Filter,
    periodLabel: String,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val filterTypeLabel = when (selectedFilter) {
        ActivityState.UiState.Active.Filter.ALL -> {
            stringResource(Res.string.label_activity_filter_type_all)
        }

        ActivityState.UiState.Active.Filter.EXPENSE -> {
            stringResource(Res.string.label_activity_filter_type_expense)
        }

        ActivityState.UiState.Active.Filter.INCOME -> {
            stringResource(Res.string.label_activity_filter_type_income)
        }
    }

    val trimmedQuery = searchQuery.trim()
    val description = if (trimmedQuery.isNotEmpty()) {
        stringResource(
            Res.string.desc_activity_not_found_with_query,
            filterTypeLabel,
            trimmedQuery,
            periodLabel,
        )
    } else {
        stringResource(
            Res.string.desc_activity_not_found_filter_only,
            filterTypeLabel,
            periodLabel,
        )
    }

    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.section,
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconBadge(
            icon = SainggikIcon.Search,
            containerColor = SainggikTheme.colors.surfaceContainer,
            iconTint = SainggikTheme.colors.primary,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        Text(
            text = stringResource(Res.string.title_activity_not_found),
            style = SainggikTheme.typography.headlineMedium,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm),
        )

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        SainggikButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(Res.string.button_reset_search_filter),
            leadingIcon = SainggikIcon.RestartAlt,
            size = SainggikButtonSize.Medium,
            onClick = onResetClick,
        )
    }
}

@Preview(name = "Activity Active - Semua")
@Composable
private fun ActivityActiveSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
        ) {
            ActivityActiveSection(
                state = ActivityState.UiState.Active(
                    totalIncome = 12_500_000.0,
                    totalExpense = 4_050_000.0,
                    transactionGroups = listOf(
                        ActivityState.UiState.Active.TransactionGroup(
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
                    ),
                ),
                periodLabel = "Desember 2026",
                onIntent = {},
            )
        }
    }
}

@Preview(name = "Activity Active - Not Found")
@Composable
private fun ActivityActiveSectionEmptyPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
        ) {
            ActivityActiveSection(
                state = ActivityState.UiState.Active(
                    totalIncome = 12_500_000.0,
                    totalExpense = 4_050_000.0,
                    searchQuery = "Tiket Pesawat",
                    selectedFilter = ActivityState.UiState.Active.Filter.EXPENSE,
                ),
                periodLabel = "Desember 2026",
                onIntent = {},
            )
        }
    }
}
