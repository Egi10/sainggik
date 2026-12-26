package id.buaja.sainggik.feature.home

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.zeroInsets
import id.buaja.sainggik.core.ui.ErrorState
import id.buaja.sainggik.feature.home.component.HomeTopBar
import id.buaja.sainggik.feature.home.component.previewHomeActiveState
import id.buaja.sainggik.feature.home.contract.HomeIntent
import id.buaja.sainggik.feature.home.contract.HomeState
import id.buaja.sainggik.feature.home.contract.OnHomeIntent
import id.buaja.sainggik.feature.home.section.HomeActiveSection
import id.buaja.sainggik.feature.home.section.HomeEmptySection
import id.buaja.sainggik.feature.home.section.HomeLoadingSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_error_load_data

@Composable
internal fun HomeScreen(
    state: HomeState,
    onIntent: OnHomeIntent,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets.zeroInsets,
        topBar = {
            HomeTopBar(
                state = state,
                onIntent = onIntent,
            )
        },
    ) { paddingValues ->
        HomeContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun HomeContent(
    state: HomeState,
    onIntent: OnHomeIntent,
    modifier: Modifier = Modifier,
) {
    when (state) {
        HomeState.Loading -> {
            HomeLoadingSection(
                modifier = modifier,
            )
        }

        is HomeState.Empty -> {
            HomeEmptySection(
                modifier = modifier,
                onAddTransactionClick = {
                    onIntent.invoke(HomeIntent.OnAddTransactionClick)
                },
            )
        }

        is HomeState.Active -> {
            HomeActiveSection(
                modifier = modifier,
                state = state,
                onIntent = onIntent,
            )
        }

        is HomeState.Error -> {
            ErrorState(
                modifier = modifier,
                description = state.message.ifBlank {
                    stringResource(Res.string.desc_error_load_data)
                },
                onRetryClick = {
                    onIntent.invoke(HomeIntent.OnRetryClick)
                },
            )
        }
    }
}

@Preview
@Composable
private fun HomeScreenLoadingPreview() {
    SainggikTheme {
        HomeScreen(
            state = HomeState.Loading,
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun HomeScreenEmptyPreview() {
    SainggikTheme {
        HomeScreen(
            state = HomeState.Empty(monthYearLabel = "Desember 2026"),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun HomeScreenActivePreview() {
    SainggikTheme {
        HomeScreen(
            state = previewHomeActiveState(),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun HomeScreenFirstCyclePreview() {
    SainggikTheme {
        HomeScreen(
            state = previewHomeActiveState(
                budgetAlert = null,
                budgetSection = HomeState.BudgetSection.FirstCycle(
                    periodLabel = "25 Des 2026 – 24 Jan 2027",
                    totalSpent = 850_000.0,
                    totalLimit = 1_500_000.0,
                    usedPercentage = 57,
                    topCategory = HomeState.FirstCycleCategory(
                        name = "Makanan & Minuman",
                        iconResourceName = "ic_food",
                        spentAmount = 850_000.0,
                        budgetAmount = 1_500_000.0,
                        remainingAmount = 650_000.0,
                        progress = 57,
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun HomeScreenNoBudgetPreview() {
    SainggikTheme {
        HomeScreen(
            state = previewHomeActiveState(
                budgetAlert = null,
                budgetSection = HomeState.BudgetSection.None,
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun HomeScreenErrorPreview() {
    SainggikTheme {
        HomeScreen(
            state = HomeState.Error(
                monthYearLabel = "Desember 2026",
                message = "Gagal memuat ringkasan keuangan",
            ),
            onIntent = {},
        )
    }
}
