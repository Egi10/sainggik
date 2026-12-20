package id.buaja.sainggik.feature.splash

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.usecase.configuration.GetAppStartupInfoUseCase
import id.buaja.sainggik.feature.splash.contract.SplashIntent
import id.buaja.sainggik.feature.splash.contract.SplashSideEffect
import id.buaja.sainggik.feature.splash.contract.SplashState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class SplashViewModel(
    private val getAppStartupInfoUseCase: GetAppStartupInfoUseCase
) : BaseViewModel<SplashState, SplashSideEffect>(
    initialState = SplashState()
) {
    fun onIntent(intent: SplashIntent) {
        when (intent) {
            SplashIntent.Init -> {
                getAppStartup()
            }
        }
    }

    private fun getAppStartup() = viewModelScope.launch {
        getAppStartupInfoUseCase.invoke()
            .onSuccess { result ->
                updateState {
                    copy(
                        versionApp = result.versionLabel
                    )
                }

                delay(
                    duration = 2.seconds
                )

                if (result.shouldShowOnboarding) {
                    sideEffect {
                        SplashSideEffect.NavigateToOnboarding
                    }
                } else {
                    sideEffect {
                        SplashSideEffect.NavigateToHome
                    }
                }
            }
    }
}