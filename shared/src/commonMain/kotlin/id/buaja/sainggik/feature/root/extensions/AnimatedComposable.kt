package id.buaja.sainggik.feature.root.extensions

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.IntOffset
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDeepLink
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import kotlin.jvm.JvmSuppressWildcards
import kotlin.reflect.KType

const val NAV_TRANSITION_DURATION_MS = 280

inline fun <reified T : Any> NavGraphBuilder.animatedComposable(
    typeMap: Map<KType, @JvmSuppressWildcards NavType<*>> = emptyMap(),
    deepLinks: List<NavDeepLink> = emptyList(),
    noinline sizeTransform:
    (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards
    SizeTransform?)? =
        null,
    noinline content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit
) {
    val transitionSpec = tween<IntOffset>(
        durationMillis = NAV_TRANSITION_DURATION_MS,
        easing = FastOutSlowInEasing,
    )

    composable(
        route = T::class,
        typeMap = typeMap,
        deepLinks = deepLinks,
        enterTransition = {
            slideInHorizontally(
                animationSpec = transitionSpec,
                initialOffsetX = { fullWidth -> fullWidth },
            )
        },
        exitTransition = {
            slideOutHorizontally(
                animationSpec = transitionSpec,
                targetOffsetX = { fullWidth -> -fullWidth / 4 },
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                animationSpec = transitionSpec,
                initialOffsetX = { fullWidth -> -fullWidth / 4 },
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                animationSpec = transitionSpec,
                targetOffsetX = { fullWidth -> fullWidth },
            )
        },
        sizeTransform = sizeTransform,
        content = content
    )
}
