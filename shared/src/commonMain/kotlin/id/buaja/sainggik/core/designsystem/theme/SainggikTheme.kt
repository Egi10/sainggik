package id.buaja.sainggik.core.designsystem.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SainggikTheme(
    @Suppress("UNUSED_PARAMETER") darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val sainggikColors = SainggikColors(
        accent = Color(0xFF65A30D),
        success = Color(0xFF3F6A00),
        warning = Color(0xFFB85E30),
        primary = Color(0xFF1F108E),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFF3730A3),
        onPrimaryContainer = Color(0xFFE2DFFF),
        secondary = Color(0xFF3F6A00),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFAEF35E),
        onSecondaryContainer = Color(0xFF1E3700),
        tertiary = Color(0xFF511C00),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFDBCC),
        onTertiaryContainer = Color(0xFF571F00),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF93000A),
        background = Color(0xFFFCF8FF),
        onBackground = Color(0xFF1B1B22),
        surface = Color(0xFFFCF8FF),
        onSurface = Color(0xFF1B1B22),
        surfaceDim = Color(0xFFDCD8E3),
        surfaceBright = Color(0xFFFCF8FF),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF6F2FC),
        surfaceContainer = Color(0xFFF0ECF6),
        surfaceContainerHigh = Color(0xFFEAE6F1),
        surfaceContainerHighest = Color(0xFFE4E1EB),
        surfaceVariant = Color(0xFFE4E0F1),
        onSurfaceVariant = Color(0xFF464553),
        outline = Color(0xFF777584),
        outlineVariant = Color(0xFFC8C4D5),
        inverseSurface = Color(0xFF303037),
        inverseOnSurface = Color(0xFFF3EFF9),
        inversePrimary = Color(0xFFC3C0FF),
    )

    val sainggikTypography = SainggikTypography(
        displayLarge = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 48.sp,
            letterSpacing = (-0.75).sp,
        ),
        displayLargeMobile = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 38.sp,
            letterSpacing = (-0.5).sp,
        ),
        headlineLarge = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 42.sp,
            letterSpacing = (-0.5).sp,
        ),
        headlineLargeMobile = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 32.sp,
            letterSpacing = (-0.25).sp,
        ),
        headlineMedium = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 28.sp,
            letterSpacing = (-0.2).sp,
        ),
        titleLarge = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 24.sp,
            letterSpacing = (-0.1).sp,
        ),
        titleMedium = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 22.sp,
            letterSpacing = 0.sp,
        ),
        titleSmall = TextStyle(
            fontFamily = manropeFamily(),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 20.sp,
            letterSpacing = 0.sp,
        ),
        bodyLarge = TextStyle(
            fontFamily = instrumentSansFamily(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 24.sp,
            letterSpacing = 0.sp,
        ),
        bodyMedium = TextStyle(
            fontFamily = instrumentSansFamily(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 20.sp,
            letterSpacing = 0.sp,
        ),
        bodySmall = TextStyle(
            fontFamily = instrumentSansFamily(),
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 16.sp,
            letterSpacing = 0.1.sp,
        ),
        labelLarge = TextStyle(
            fontFamily = instrumentSansFamily(),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp,
        ),
        labelMedium = TextStyle(
            fontFamily = instrumentSansFamily(),
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 16.sp,
            letterSpacing = 0.2.sp,
        ),
        labelSmall = TextStyle(
            fontFamily = instrumentSansFamily(),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            lineHeight = 14.sp,
            letterSpacing = 0.2.sp,
        ),
        monoMedium = TextStyle(
            fontFamily = fragmentMonoFamily(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 20.sp,
            letterSpacing = 0.sp,
            fontFeatureSettings = "tnum",
        ),
        monoSmall = TextStyle(
            fontFamily = fragmentMonoFamily(),
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 16.sp,
            letterSpacing = 0.sp,
            fontFeatureSettings = "tnum",
        ),
    )

    val sainggikShapes = SainggikShapes(
        extraSmall = RoundedCornerShape(4.dp),
        small = RoundedCornerShape(8.dp),
        medium = RoundedCornerShape(12.dp),
        large = RoundedCornerShape(16.dp),
        extraLarge = RoundedCornerShape(24.dp),
        full = CircleShape,
    )

    val sainggikSpacing = SainggikSpacing(
        gutterXs = 4.dp,
        gutterSm = 8.dp,
        gutterMd = 12.dp,
        gutterLg = 16.dp,
        gutterXl = 24.dp,
        section = 24.dp,
        pageMargin = 16.dp,
    )

    val sainggikMotion = SainggikMotion(
        stateChange = SainggikMotionSpec(
            durationMillis = 120,
            delayMillis = 0,
            easing = CubicBezierEasing(0f, 0f, 0.58f, 1f),
        ),
        surfaceEnter = SainggikMotionSpec(
            durationMillis = 240,
            delayMillis = 0,
            easing = CubicBezierEasing(0.2f, 0f, 0f, 1f),
        ),
        surfaceExit = SainggikMotionSpec(
            durationMillis = 160,
            delayMillis = 0,
            easing = CubicBezierEasing(0.3f, 0f, 1f, 1f),
        ),
    )

    CompositionLocalProvider(
        LocalSainggikColors provides sainggikColors,
        LocalSainggikTypography provides sainggikTypography,
        LocalSainggikShapes provides sainggikShapes,
        LocalSainggikSpacing provides sainggikSpacing,
        LocalSainggikMotion provides sainggikMotion,
        content = content,
    )
}

object SainggikTheme {
    val colors: SainggikColors
        @Composable
        get() = LocalSainggikColors.current
    val typography: SainggikTypography
        @Composable
        get() = LocalSainggikTypography.current
    val shapes: SainggikShapes
        @Composable
        get() = LocalSainggikShapes.current
    val spacing: SainggikSpacing
        @Composable
        get() = LocalSainggikSpacing.current
    val motion: SainggikMotion
        @Composable
        get() = LocalSainggikMotion.current
}
