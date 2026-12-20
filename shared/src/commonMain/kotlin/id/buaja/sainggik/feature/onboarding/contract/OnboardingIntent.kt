package id.buaja.sainggik.feature.onboarding.contract

typealias OnOnboardingIntent = (OnboardingIntent) -> Unit

sealed interface OnboardingIntent {
    data class OnPaydaySelected(val day: Int) : OnboardingIntent
    data class OnNameChanged(val name: String) : OnboardingIntent
    data object OnSkipClick : OnboardingIntent
    data object OnStartClick : OnboardingIntent
}
