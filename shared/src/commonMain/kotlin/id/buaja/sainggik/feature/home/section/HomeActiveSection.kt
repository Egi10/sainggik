package id.buaja.sainggik.feature.home.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.InfoBanner
import id.buaja.sainggik.feature.home.component.HomeBalanceHeroCard
import id.buaja.sainggik.feature.home.component.HomeBudgetSection
import id.buaja.sainggik.feature.home.component.HomeDailySpendingSection
import id.buaja.sainggik.feature.home.component.HomeRecentTransactionsSection
import id.buaja.sainggik.feature.home.component.previewHomeActiveState
import id.buaja.sainggik.feature.home.contract.HomeIntent
import id.buaja.sainggik.feature.home.contract.HomeState
import id.buaja.sainggik.feature.home.contract.OnHomeIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_home_budget_alert

@Composable
internal fun HomeActiveSection(
    state: HomeState.Active,
    onIntent: OnHomeIntent,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterXs,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.section,
        ),
    ) {
        HomeBalanceHeroCard(
            remainingBalance = state.remainingBalance,
            totalIncome = state.totalIncome,
            totalExpense = state.totalExpense,
            balanceStatus = state.balanceStatus,
            isBalanceHidden = state.isBalanceHidden,
            onToggleBalanceVisibility = {
                onIntent.invoke(HomeIntent.OnToggleBalanceVisibility)
            },
        )

        HomeDailySpendingSection(
            summary = state.dailySpending,
            onDetailClick = {
                onIntent.invoke(HomeIntent.OnDailySpendingDetailClick)
            },
        )

        val alert = state.budgetAlert
        if (state.shouldShowBudgetAlert && alert != null) {
            InfoBanner(
                modifier = Modifier.fillMaxWidth(),
                icon = SainggikIcon.Warning,
                message = stringResource(
                    Res.string.label_home_budget_alert,
                    alert.categoryName,
                    alert.usedPercentage,
                ),
                containerColor = SainggikTheme.colors.tertiaryContainer,
                contentColor = SainggikTheme.colors.onTertiaryContainer,
                onDismiss = {
                    onIntent.invoke(HomeIntent.OnDismissBudgetAlert)
                },
            )
        }

        HomeBudgetSection(
            budgetSection = state.budgetSection,
            onDetailClick = {
                onIntent.invoke(HomeIntent.OnBudgetDetailClick)
            },
            onSetupBudgetClick = {
                onIntent.invoke(HomeIntent.OnSetupBudgetClick)
            },
        )

        HomeRecentTransactionsSection(
            transactions = state.filteredTransactions,
            selectedFilter = state.transactionFilter,
            onFilterSelected = { filter ->
                onIntent.invoke(HomeIntent.OnTransactionFilterSelected(filter))
            },
            onAllClick = {
                onIntent.invoke(HomeIntent.OnAllTransactionsClick)
            },
            onTransactionClick = { transactionId ->
                onIntent.invoke(HomeIntent.OnTransactionClick(transactionId))
            },
        )
    }
}

@Preview
@Composable
private fun HomeActiveSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            HomeActiveSection(
                state = previewHomeActiveState(),
                onIntent = {},
            )
        }
    }
}
