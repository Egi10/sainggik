package id.buaja.sainggik.feature.onboarding.contract

sealed interface OnboardingSideEffect {
    data object NavigateToHome : OnboardingSideEffect
}
