package id.buaja.sainggik.feature.splash.navigation

typealias OnSplashDestination = (SplashDestination) -> Unit

sealed interface SplashDestination {
    data object NavigateToOnboarding : SplashDestination
    data object NavigateToHome : SplashDestination
}