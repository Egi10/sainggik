package id.buaja.sainggik.feature.onboarding.contract

import androidx.compose.runtime.Stable

@Stable
data class OnboardingState(
    val name: String = "",
    val selectedPayday: Int = DEFAULT_PAYDAY,
    val paydayOptions: List<Int> = PAYDAY_OPTIONS,
    val cyclePeriodLabel: String = "",
) {
    companion object {
        const val DEFAULT_PAYDAY = 26
        val PAYDAY_OPTIONS = listOf(1, 5, 10, 15, 20, 25, 26, 28)
    }
}
