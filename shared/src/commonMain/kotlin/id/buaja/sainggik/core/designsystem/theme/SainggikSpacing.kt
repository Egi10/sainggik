package id.buaja.sainggik.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp

@Immutable
data class SainggikSpacing(
    val gutterXs: Dp,
    val gutterSm: Dp,
    val gutterMd: Dp,
    val gutterLg: Dp,
    val gutterXl: Dp,
    val section: Dp,
    val pageMargin: Dp,
)

val LocalSainggikSpacing = staticCompositionLocalOf {
    SainggikSpacing(
        gutterXs = Dp.Unspecified,
        gutterSm = Dp.Unspecified,
        gutterMd = Dp.Unspecified,
        gutterLg = Dp.Unspecified,
        gutterXl = Dp.Unspecified,
        section = Dp.Unspecified,
        pageMargin = Dp.Unspecified,
    )
}
