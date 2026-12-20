package id.buaja.sainggik.core.designsystem.theme

import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf

@Immutable
data class SainggikMotionSpec(
    val durationMillis: Int,
    val delayMillis: Int = 0,
    val easing: Easing,
) {
    fun <T> tween(): TweenSpec<T> = tween(
        durationMillis = durationMillis,
        delayMillis = delayMillis,
        easing = easing,
    )
}

@Immutable
data class SainggikMotion(
    val stateChange: SainggikMotionSpec,
    val surfaceEnter: SainggikMotionSpec,
    val surfaceExit: SainggikMotionSpec,
)

val LocalSainggikMotion = staticCompositionLocalOf {
    val unspecifiedMotion = SainggikMotionSpec(
        durationMillis = 0,
        delayMillis = 0,
        easing = LinearEasing,
    )
    SainggikMotion(
        stateChange = unspecifiedMotion,
        surfaceEnter = unspecifiedMotion,
        surfaceExit = unspecifiedMotion,
    )
}
