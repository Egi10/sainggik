package id.buaja.sainggik.feature.onboarding.navigation

typealias OnOnboardingDestination = (OnboardingDestination) -> Unit

sealed interface OnboardingDestination {
    data object NavigateToHome : OnboardingDestination
}
