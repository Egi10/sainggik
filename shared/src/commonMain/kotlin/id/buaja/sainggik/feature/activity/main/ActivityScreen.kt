package id.buaja.sainggik.feature.activity.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.feature.activity.main.component.ActivityTopBar
import id.buaja.sainggik.feature.activity.main.contract.ActivityIntent
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import id.buaja.sainggik.feature.activity.main.contract.OnActivityIntent
import id.buaja.sainggik.feature.activity.main.section.ActivityActiveSection
import id.buaja.sainggik.feature.activity.main.section.ActivityEmptySection
import id.buaja.sainggik.feature.activity.main.section.ActivityLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_error_load_data

@Composable
internal fun ActivityScreen(
    state: ActivityState,
    onIntent: OnActivityIntent,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets(),
        topBar = {
            ActivityTopBar(
                state = state,
                onIntent = onIntent,
            )
        },
    ) { paddingValues ->
        ActivityContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun ActivityContent(
    state: ActivityState,
    onIntent: OnActivityIntent,
    modifier: Modifier = Modifier,
) {
    when (val uiState = state.uiState) {
        ActivityState.UiState.Loading -> {
            ActivityLoadingSection(
                modifier = modifier,
            )
        }

        ActivityState.UiState.Empty -> {
            ActivityEmptySection(
                modifier = modifier,
                onAddTransactionClick = {
                    onIntent.invoke(ActivityIntent.OnAddTransactionClick)
                },
            )
        }

        is ActivityState.UiState.Active -> {
            ActivityActiveSection(
                modifier = modifier,
                state = uiState,
                periodLabel = state.periodFilter.periodLabel,
                onIntent = onIntent,
            )
        }

        is ActivityState.UiState.Error -> {
            ErrorState(
                modifier = modifier,
                description = uiState.message.ifBlank {
                    stringResource(Res.string.desc_error_load_data)
                },
                onRetryClick = {
                    onIntent.invoke(ActivityIntent.OnRetryClick)
                },
            )
        }
    }
}

@Preview(name = "Activity - Loading")
@Composable
private fun ActivityScreenLoadingPreview() {
    SainggikTheme {
        ActivityScreen(
            state = ActivityState(
                uiState = ActivityState.UiState.Loading,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Activity - Empty")
@Composable
private fun ActivityScreenEmptyPreview() {
    SainggikTheme {
        ActivityScreen(
            state = ActivityState(
                uiState = ActivityState.UiState.Empty,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Activity - Active")
@Composable
private fun ActivityScreenActivePreview() {
    SainggikTheme {
        ActivityScreen(
            state = sampleActivityState(),
            onIntent = {},
        )
    }
}

@Preview(name = "Activity - Filtered Not Found")
@Composable
private fun ActivityScreenFilteredEmptyPreview() {
    SainggikTheme {
        val sample = sampleActivityState()
        val activeUiState = sample.uiState as ActivityState.UiState.Active
        ActivityScreen(
            state = sample.copy(
                uiState = activeUiState.copy(
                    searchQuery = "Tiket Pesawat",
                    selectedFilter = ActivityState.UiState.Active.Filter.EXPENSE,
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Activity - Error")
@Composable
private fun ActivityScreenErrorPreview() {
    SainggikTheme {
        ActivityScreen(
            state = ActivityState(
                uiState = ActivityState.UiState.Error(""),
            ),
            onIntent = {},
        )
    }
}

private fun sampleActivityPeriodFilter(): ActivityState.PeriodFilter = ActivityState.PeriodFilter(
    periodLabel = "Desember 2026",
    selectedPeriodId = ActivityState.PERIOD_CURRENT_MONTH,
    periodOptions = listOf(
        ActivityState.PeriodOption(
            id = ActivityState.PERIOD_CURRENT_MONTH,
            title = "Desember 2026",
            subtitle = "Bulan berjalan · 6 transaksi",
            startDateRaw = "2026-12-01",
            endDateRaw = "2026-12-31",
        ),
        ActivityState.PeriodOption(
            id = ActivityState.PERIOD_PREVIOUS_MONTH,
            title = "November 2026",
            subtitle = "Bulan lalu · 18 transaksi",
            startDateRaw = "2026-11-01",
            endDateRaw = "2026-11-30",
        ),
        ActivityState.PeriodOption(
            id = ActivityState.PERIOD_LAST_7_DAYS,
            title = "7 Hari Terakhir",
            subtitle = "12 – 18 Des 2026",
            startDateRaw = "2026-12-12",
            endDateRaw = "2026-12-19",
        ),
        ActivityState.PeriodOption(
            id = ActivityState.PERIOD_LAST_30_DAYS,
            title = "30 Hari Terakhir",
            subtitle = "19 Nov – 18 Des 2026",
            startDateRaw = "2026-11-19",
            endDateRaw = "2026-12-20",
        ),
    ),
    customStartDateRaw = "2026-12-01",
    customEndDateRaw = "2026-12-18",
    customStartDateLabel = "01 Des 2026",
    customEndDateLabel = "18 Des 2026",
)

private fun sampleActivityState(): ActivityState = ActivityState(
    uiState = ActivityState.UiState.Active(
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
            ActivityState.UiState.Active.TransactionGroup(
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
            ActivityState.UiState.Active.TransactionGroup(
                id = "2026-12-12-14",
                dateLabel = "12–14 Des 2026",
                netAmount = -765_000.0,
                items = listOf(
                    ActivityState.UiState.Active.TransactionItem(
                        id = 5L,
                        title = "Listrik PLN Prabayar",
                        categoryName = "Tagihan",
                        timeOrDateLabel = "14 Des 2026",
                        iconResourceName = "ic_bills",
                        amount = 350_000.0,
                        type = ActivityState.UiState.Active.TransactionType.EXPENSE,
                    ),
                    ActivityState.UiState.Active.TransactionItem(
                        id = 6L,
                        title = "Kebutuhan Rumah",
                        categoryName = "Belanja",
                        timeOrDateLabel = "12 Des 2026",
                        iconResourceName = "ic_shopping",
                        amount = 415_000.0,
                        type = ActivityState.UiState.Active.TransactionType.EXPENSE,
                    ),
                ),
            ),
        ),
    ),
    periodFilter = sampleActivityPeriodFilter(),
)
