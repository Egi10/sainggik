package id.buaja.sainggik.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.feature.home.component.HomeExpiredBudgetBottomSheet
import id.buaja.sainggik.feature.home.contract.HomeIntent
import id.buaja.sainggik.feature.home.contract.HomeSideEffect
import id.buaja.sainggik.feature.home.contract.HomeState
import id.buaja.sainggik.feature.home.navigation.HomeDestination
import id.buaja.sainggik.feature.home.navigation.OnHomeDestination
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Composable
fun HomeRoute(
    onHomeDestination: OnHomeDestination,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onIntent(HomeIntent.Init)
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            HomeSideEffect.NavigateToAddTransaction -> {
                onHomeDestination.invoke(HomeDestination.NavigateToAddTransaction)
            }

            is HomeSideEffect.NavigateToTransactionDetail -> {
                onHomeDestination.invoke(
                    HomeDestination.NavigateToTransactionDetail(
                        transactionId = sideEffect.transactionId,
                    ),
                )
            }

            HomeSideEffect.NavigateToActivity -> {
                onHomeDestination.invoke(HomeDestination.NavigateToActivity)
            }

            HomeSideEffect.NavigateToBudget -> {
                onHomeDestination.invoke(HomeDestination.NavigateToBudget)
            }

            HomeSideEffect.NavigateToBudgetHistory -> {
                onHomeDestination.invoke(HomeDestination.NavigateToBudgetHistory)
            }

            HomeSideEffect.NavigateToReport -> {
                onHomeDestination.invoke(HomeDestination.NavigateToReport)
            }

            HomeSideEffect.NavigateToSettings -> {
                onHomeDestination.invoke(HomeDestination.NavigateToSettings)
            }
        }
    }

    HomeScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    val activeState = state as? HomeState.Active
    val expiredPrompt = activeState?.expiredBudgetPrompt
    if (activeState?.shouldShowExpiredBudgetSheet == true && expiredPrompt != null) {
        HomeExpiredBudgetBottomSheet(
            prompt = expiredPrompt,
            isCopying = activeState.isCopyingPreviousBudget,
            onCopyPreviousClick = {
                viewModel.onIntent(HomeIntent.OnCopyPreviousBudgetClick)
            },
            onResetBudgetClick = {
                viewModel.onIntent(HomeIntent.OnResetBudgetClick)
            },
            onDismiss = {
                viewModel.onIntent(HomeIntent.OnDismissExpiredBudgetSheet)
            },
        )
    }
}
