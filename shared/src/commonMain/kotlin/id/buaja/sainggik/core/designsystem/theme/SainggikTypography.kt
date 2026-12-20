package id.buaja.sainggik.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import sainggik.shared.generated.resources.FragmentMono_Regular
import sainggik.shared.generated.resources.InstrumentSans_Bold
import sainggik.shared.generated.resources.InstrumentSans_Medium
import sainggik.shared.generated.resources.InstrumentSans_Regular
import sainggik.shared.generated.resources.InstrumentSans_SemiBold
import sainggik.shared.generated.resources.Manrope_Bold
import sainggik.shared.generated.resources.Manrope_SemiBold
import sainggik.shared.generated.resources.Res

@Immutable
data class SainggikTypography(
    val displayLarge: TextStyle,
    val displayLargeMobile: TextStyle,
    val headlineLarge: TextStyle,
    val headlineLargeMobile: TextStyle,
    val headlineMedium: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val titleSmall: TextStyle,
    val bodyLarge: TextStyle,
    val bodyMedium: TextStyle,
    val bodySmall: TextStyle,
    val labelLarge: TextStyle,
    val labelMedium: TextStyle,
    val labelSmall: TextStyle,
    val monoMedium: TextStyle,
    val monoSmall: TextStyle,
) {
    @Deprecated(
        message = "Use headlineMedium instead",
        replaceWith = ReplaceWith("headlineMedium"),
    )
    val headline: TextStyle
        get() = headlineMedium

    @Deprecated(
        message = "Use titleLarge instead",
        replaceWith = ReplaceWith("titleLarge"),
    )
    val title: TextStyle
        get() = titleLarge

    @Deprecated(
        message = "Use bodyLarge instead",
        replaceWith = ReplaceWith("bodyLarge"),
    )
    val body: TextStyle
        get() = bodyLarge

    @Deprecated(
        message = "Use labelLarge instead",
        replaceWith = ReplaceWith("labelLarge"),
    )
    val label: TextStyle
        get() = labelLarge

    @Deprecated(
        message = "Use labelSmall instead",
        replaceWith = ReplaceWith("labelSmall"),
    )
    val caption: TextStyle
        get() = labelSmall
}

val LocalSainggikTypography = staticCompositionLocalOf {
    SainggikTypography(
        displayLarge = TextStyle.Default,
        displayLargeMobile = TextStyle.Default,
        headlineLarge = TextStyle.Default,
        headlineLargeMobile = TextStyle.Default,
        headlineMedium = TextStyle.Default,
        titleLarge = TextStyle.Default,
        titleMedium = TextStyle.Default,
        titleSmall = TextStyle.Default,
        bodyLarge = TextStyle.Default,
        bodyMedium = TextStyle.Default,
        bodySmall = TextStyle.Default,
        labelLarge = TextStyle.Default,
        labelMedium = TextStyle.Default,
        labelSmall = TextStyle.Default,
        monoMedium = TextStyle.Default,
        monoSmall = TextStyle.Default,
    )
}

@Composable
fun manropeFamily() = FontFamily(
    fonts = listOf(
        Font(
            resource = Res.font.Manrope_SemiBold,
            weight = FontWeight.SemiBold,
        ),
        Font(
            resource = Res.font.Manrope_Bold,
            weight = FontWeight.Bold,
        ),
    ),
)

@Composable
fun instrumentSansFamily() = FontFamily(
    fonts = listOf(
        Font(
            resource = Res.font.InstrumentSans_Regular,
            weight = FontWeight.Normal,
        ),
        Font(
            resource = Res.font.InstrumentSans_Medium,
            weight = FontWeight.Medium,
        ),
        Font(
            resource = Res.font.InstrumentSans_SemiBold,
            weight = FontWeight.SemiBold,
        ),
        Font(
            resource = Res.font.InstrumentSans_Bold,
            weight = FontWeight.Bold,
        ),
    ),
)

@Composable
fun fragmentMonoFamily() = FontFamily(
    fonts = listOf(
        Font(
            resource = Res.font.FragmentMono_Regular,
            weight = FontWeight.Normal,
        ),
    ),
)
