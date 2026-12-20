package id.buaja.sainggik.feature.splash.contract

sealed interface SplashIntent {
    data object Init : SplashIntent
}