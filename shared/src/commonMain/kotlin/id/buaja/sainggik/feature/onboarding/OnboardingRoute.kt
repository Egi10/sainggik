package id.buaja.sainggik.feature.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.feature.onboarding.contract.OnboardingSideEffect
import id.buaja.sainggik.feature.onboarding.navigation.OnOnboardingDestination
import id.buaja.sainggik.feature.onboarding.navigation.OnboardingDestination
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Composable
internal fun OnboardingRoute(
    onOnboardingDestination: OnOnboardingDestination,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = koinViewModel()
) {
    val state by viewModel.collectAsState()

    viewModel.collectSideEffect {
        when (it) {
            OnboardingSideEffect.NavigateToHome -> {
                onOnboardingDestination.invoke(OnboardingDestination.NavigateToHome)
            }
        }
    }

    OnboardingScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent
    )
}
