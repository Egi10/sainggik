package id.buaja.sainggik.feature.activity.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.detail.component.ActivityDetailBottomBar
import id.buaja.sainggik.feature.activity.detail.component.ActivityDetailTopBar
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import id.buaja.sainggik.feature.activity.detail.contract.OnActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.section.ActivityDetailBudgetImpactSection
import id.buaja.sainggik.feature.activity.detail.section.ActivityDetailHeroSection
import id.buaja.sainggik.feature.activity.detail.section.ActivityDetailInfoSection
import id.buaja.sainggik.feature.activity.detail.section.ActivityDetailLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_error_load_transaction

@Composable
internal fun ActivityDetailScreen(
    state: ActivityDetailState,
    onIntent: OnActivityDetailIntent,
    modifier: Modifier = Modifier,
) {
    val loadedState = state.uiState as? ActivityDetailState.UiState.Loaded

    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        topBar = {
            ActivityDetailTopBar(
                state = state,
                onIntent = onIntent,
            )
        },
        bottomBar = {
            if (loadedState != null) {
                ActivityDetailBottomBar(
                    isIncome = loadedState.isIncome,
                    isDeleting = state.isDeleting,
                    onIntent = onIntent,
                )
            }
        },
    ) { innerPadding ->
        ActivityDetailContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun ActivityDetailContent(
    state: ActivityDetailState,
    onIntent: OnActivityDetailIntent,
    modifier: Modifier = Modifier,
) {
    when (val uiState = state.uiState) {
        ActivityDetailState.UiState.Loading -> {
            ActivityDetailLoadingSection(
                modifier = modifier,
            )
        }

        is ActivityDetailState.UiState.Loaded -> {
            Column(
                modifier = modifier
                    .verticalScroll(state = rememberScrollState())
                    .padding(
                        horizontal = SainggikTheme.spacing.pageMargin,
                        vertical = SainggikTheme.spacing.gutterSm,
                    ),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterLg,
                ),
            ) {
                ActivityDetailHeroSection(
                    state = uiState,
                )

                ActivityDetailInfoSection(
                    state = uiState,
                )

                uiState.budgetImpact?.let { impact ->
                    ActivityDetailBudgetImpactSection(
                        budgetImpact = impact,
                    )
                }
            }
        }

        is ActivityDetailState.UiState.Error -> {
            ErrorState(
                modifier = modifier,
                description = uiState.message.ifBlank {
                    stringResource(Res.string.desc_error_load_transaction)
                },
                onRetryClick = {
                    onIntent.invoke(ActivityDetailIntent.OnRetryClick)
                },
            )
        }
    }
}

@Preview(name = "Detail Transaksi - Pengeluaran dengan Budget")
@Composable
private fun ActivityDetailScreenExpensePreview() {
    SainggikTheme {
        ActivityDetailScreen(
            state = ActivityDetailState(
                transactionId = 1L,
                uiState = ActivityDetailState.UiState.Loaded(
                    id = 1L,
                    type = TypeCategory.EXPENSE,
                    amount = 28_000.0,
                    title = "Kopi Kenangan",
                    dateTimeLabel = "18 Des 2026 · 09:42",
                    categoryName = "Makanan & Minuman",
                    categoryIconResourceName = "ic_food",
                    sourcePocketName = "Kantong Utama",
                    transactionDateLabel = "18 Des 2026",
                    note = "Kopi Susu Gula Aren (QRIS) — cabang Stasiun Sudirman",
                    budgetImpact = ActivityDetailState.BudgetImpact(
                        budgetId = 1L,
                        categoryName = "Makanan & Minuman",
                        budgetAmount = 1_500_000.0,
                        spentAmount = 1_275_000.0,
                        remainingAmount = 225_000.0,
                        progress = 85,
                        warningThreshold = 80,
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Detail Transaksi - Pemasukan")
@Composable
private fun ActivityDetailScreenIncomePreview() {
    SainggikTheme {
        ActivityDetailScreen(
            state = ActivityDetailState(
                transactionId = 2L,
                uiState = ActivityDetailState.UiState.Loaded(
                    id = 2L,
                    type = TypeCategory.INCOME,
                    amount = 8_500_000.0,
                    title = "Gaji Bulanan",
                    dateTimeLabel = "15 Des 2026 · 08:00",
                    categoryName = "Gaji",
                    categoryIconResourceName = "ic_salary",
                    transactionDateLabel = "15 Des 2026",
                    note = "Gaji bulan Desember",
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Detail Transaksi - Loading")
@Composable
private fun ActivityDetailScreenLoadingPreview() {
    SainggikTheme {
        ActivityDetailScreen(
            state = ActivityDetailState(
                uiState = ActivityDetailState.UiState.Loading,
            ),
            onIntent = {},
        )
    }
}
