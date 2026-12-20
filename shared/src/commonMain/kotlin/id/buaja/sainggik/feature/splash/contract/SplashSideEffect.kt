package id.buaja.sainggik.feature.splash.contract

sealed interface SplashSideEffect {
    data object NavigateToOnboarding : SplashSideEffect
    data object NavigateToHome : SplashSideEffect
}