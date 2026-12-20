package id.buaja.sainggik.feature.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.feature.splash.contract.SplashIntent
import id.buaja.sainggik.feature.splash.contract.SplashSideEffect
import id.buaja.sainggik.feature.splash.navigation.OnSplashDestination
import id.buaja.sainggik.feature.splash.navigation.SplashDestination
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Composable
internal fun SplashRoute(
    onSplashDestination: OnSplashDestination,
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = koinViewModel()
) {
    val state by viewModel.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onIntent(
            intent = SplashIntent.Init
        )
    }

    viewModel.collectSideEffect {
        when (it) {
            SplashSideEffect.NavigateToOnboarding -> {
                onSplashDestination.invoke(SplashDestination.NavigateToOnboarding)
            }

            SplashSideEffect.NavigateToHome -> {
                onSplashDestination.invoke(SplashDestination.NavigateToHome)
            }
        }
    }

    SplashScreen(
        modifier = modifier,
        state = state
    )
}