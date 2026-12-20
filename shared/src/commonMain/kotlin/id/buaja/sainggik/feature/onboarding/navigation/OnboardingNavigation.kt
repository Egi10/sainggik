package id.buaja.sainggik.feature.onboarding.navigation

import androidx.navigation.NavGraphBuilder
import id.buaja.sainggik.feature.onboarding.OnboardingRoute
import id.buaja.sainggik.feature.root.extensions.animatedComposable
import kotlinx.serialization.Serializable

@Serializable
object OnboardingRoute

fun NavGraphBuilder.onboardingScreen(
    onOnboardingDestination: OnOnboardingDestination,
) {
    animatedComposable<OnboardingRoute> {
        OnboardingRoute(
            onOnboardingDestination = onOnboardingDestination
        )
    }
}
