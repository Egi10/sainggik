package id.buaja.sainggik.feature.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Settings
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.AppHeader
import id.buaja.sainggik.core.ui.AppHeaderMode
import id.buaja.sainggik.feature.home.contract.HomeIntent
import id.buaja.sainggik.feature.home.contract.HomeState
import id.buaja.sainggik.feature.home.contract.OnHomeIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_record
import sainggik.shared.generated.resources.label_home_settings

@Composable
internal fun HomeTopBar(
    state: HomeState,
    onIntent: OnHomeIntent,
    modifier: Modifier = Modifier,
) {
    val subtitle = when (state) {
        is HomeState.Active -> state.monthYearLabel
        is HomeState.Empty -> state.monthYearLabel
        is HomeState.Error -> state.monthYearLabel
        HomeState.Loading -> null
    }

    val mode = when (state) {
        is HomeState.Active -> {
            AppHeaderMode.IconWithAction(
                icon = SainggikIcon.Settings,
                iconContentDescription = stringResource(Res.string.label_home_settings),
                onIconClick = {
                    onIntent.invoke(HomeIntent.OnSettingsClick)
                },
                actionText = stringResource(Res.string.button_record),
                actionLeadingIcon = SainggikIcon.Add,
                onActionClick = {
                    onIntent.invoke(HomeIntent.OnAddTransactionClick)
                },
            )
        }

        is HomeState.Empty,
        is HomeState.Error -> {
            AppHeaderMode.IconOnly(
                icon = SainggikIcon.Settings,
                contentDescription = stringResource(Res.string.label_home_settings),
                onClick = {
                    onIntent.invoke(HomeIntent.OnSettingsClick)
                },
            )
        }

        HomeState.Loading -> AppHeaderMode.None
    }

    AppHeader(
        modifier = modifier.statusBarsPadding(),
        subtitle = subtitle,
        mode = mode,
    )
}

@Preview
@Composable
private fun HomeTopBarPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier.background(SainggikTheme.colors.background),
        ) {
            HomeTopBar(
                state = HomeState.Empty(monthYearLabel = "Desember 2026"),
                onIntent = {},
            )

            HomeTopBar(
                state = previewHomeActiveState(),
                onIntent = {},
            )
        }
    }
}

internal fun previewHomeActiveState(
    budgetSection: HomeState.BudgetSection = HomeState.BudgetSection.Comparison(
        primaryShortLabel = "Des–Jan",
        referenceShortLabel = "Nov–Des",
        primaryTotalSpent = 4_050_000.0,
        baselineTotalSpent = 4_650_000.0,
        overallDeltaPercent = -13,
        items = listOf(
            HomeState.ComparisonItem(
                categoryId = 1,
                name = "Makanan & Minuman",
                iconResourceName = "ic_food",
                primarySpent = 1_275_000.0,
                baselineSpent = 1_100_000.0,
                deltaPercent = 16,
            ),
            HomeState.ComparisonItem(
                categoryId = 4,
                name = "Tagihan",
                iconResourceName = "ic_bills",
                primarySpent = 900_000.0,
                baselineSpent = 1_000_000.0,
                deltaPercent = -10,
            ),
            HomeState.ComparisonItem(
                categoryId = 3,
                name = "Belanja",
                iconResourceName = "ic_shopping",
                primarySpent = 650_000.0,
                baselineSpent = 900_000.0,
                deltaPercent = -28,
            ),
        ),
    ),
    budgetAlert: HomeState.BudgetAlert? = HomeState.BudgetAlert(
        categoryName = "Makanan & Minuman",
        usedPercentage = 85,
    ),
    expiredBudgetPrompt: HomeState.ExpiredBudgetPrompt? = null,
): HomeState.Active {
    return HomeState.Active(
        monthYearLabel = "Desember 2026",
        remainingBalance = 8_450_000.0,
        totalIncome = 12_500_000.0,
        totalExpense = 4_050_000.0,
        balanceStatus = HomeState.BalanceStatus.SAFE,
        dailySpending = HomeState.DailySpendingSummary(
            totalLast7Days = 495_000.0,
            averageDaily = 70_714.0,
            yesterdaySpending = 50_000.0,
            todaySpending = 100_000.0,
            days = listOf(
                HomeState.DailyBarEntry("2026-12-20", 6, 45_000.0, isYesterday = false, isToday = false),
                HomeState.DailyBarEntry("2026-12-21", 0, 80_000.0, isYesterday = false, isToday = false),
                HomeState.DailyBarEntry("2026-12-22", 1, 60_000.0, isYesterday = false, isToday = false),
                HomeState.DailyBarEntry("2026-12-23", 2, 95_000.0, isYesterday = false, isToday = false),
                HomeState.DailyBarEntry("2026-12-24", 3, 65_000.0, isYesterday = false, isToday = false),
                HomeState.DailyBarEntry("2026-12-25", 4, 50_000.0, isYesterday = true, isToday = false),
                HomeState.DailyBarEntry("2026-12-26", 5, 100_000.0, isYesterday = false, isToday = true),
            ),
        ),
        budgetAlert = budgetAlert,
        budgetSection = budgetSection,
        allRecentTransactions = listOf(
            HomeState.RecentTransactionItem(
                id = 1,
                title = "Kopi Kenangan",
                categoryName = "Makanan & Minuman",
                iconResourceName = "ic_food",
                type = id.buaja.sainggik.domain.model.category.TypeCategory.EXPENSE,
                amount = 28_000.0,
                dateIso = "2026-12-26",
                formattedDate = "26 Des 2026",
                isToday = true,
                isYesterday = false,
            ),
            HomeState.RecentTransactionItem(
                id = 2,
                title = "GoRide ke Stasiun",
                categoryName = "Transportasi",
                iconResourceName = "ic_transport",
                type = id.buaja.sainggik.domain.model.category.TypeCategory.EXPENSE,
                amount = 24_500.0,
                dateIso = "2026-12-26",
                formattedDate = "26 Des 2026",
                isToday = true,
                isYesterday = false,
            ),
            HomeState.RecentTransactionItem(
                id = 3,
                title = "Gaji Bulanan",
                categoryName = "Gaji",
                iconResourceName = "ic_salary",
                type = id.buaja.sainggik.domain.model.category.TypeCategory.INCOME,
                amount = 12_500_000.0,
                dateIso = "2026-12-15",
                formattedDate = "15 Des 2026",
                isToday = false,
                isYesterday = false,
            ),
            HomeState.RecentTransactionItem(
                id = 4,
                title = "Listrik PLN Prabayar",
                categoryName = "Tagihan",
                iconResourceName = "ic_bills",
                type = id.buaja.sainggik.domain.model.category.TypeCategory.EXPENSE,
                amount = 350_000.0,
                dateIso = "2026-12-14",
                formattedDate = "14 Des 2026",
                isToday = false,
                isYesterday = false,
            ),
            HomeState.RecentTransactionItem(
                id = 5,
                title = "Kebutuhan Rumah",
                categoryName = "Belanja",
                iconResourceName = "ic_shopping",
                type = id.buaja.sainggik.domain.model.category.TypeCategory.EXPENSE,
                amount = 415_000.0,
                dateIso = "2026-12-12",
                formattedDate = "12 Des 2026",
                isToday = false,
                isYesterday = false,
            ),
        ),
        expiredBudgetPrompt = expiredBudgetPrompt,
    )
}
