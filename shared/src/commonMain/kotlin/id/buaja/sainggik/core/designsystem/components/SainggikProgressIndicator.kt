package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class SainggikProgressIndicatorColors(
    val trackColor: Color,
    val healthyColor: Color,
    val warningColor: Color,
    val errorColor: Color,
    val labelColor: Color
)

object SainggikProgressIndicatorDefaults {
    val TrackHeight = 6.dp
    const val WarningThreshold = 70
    const val ErrorThreshold = 100

    @Composable
    fun colors(
        trackColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        healthyColor: Color = SainggikTheme.colors.secondary,
        warningColor: Color = SainggikTheme.colors.warning,
        errorColor: Color = SainggikTheme.colors.error,
        labelColor: Color = SainggikTheme.colors.onSurfaceVariant
    ): SainggikProgressIndicatorColors = SainggikProgressIndicatorColors(
        trackColor = trackColor,
        healthyColor = healthyColor,
        warningColor = warningColor,
        errorColor = errorColor,
        labelColor = labelColor
    )
}

@Composable
fun SainggikProgressIndicator(
    progress: Int,
    modifier: Modifier = Modifier,
    colors: SainggikProgressIndicatorColors = SainggikProgressIndicatorDefaults.colors()
) {
    val targetProgress = (progress.coerceIn(0, 100)) / 100f

    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(
            durationMillis = 600,
            easing = FastOutSlowInEasing
        ),
        label = "ProgressAnimation"
    )

    val progressColor = when {
        progress >= SainggikProgressIndicatorDefaults.ErrorThreshold -> colors.errorColor
        progress >= SainggikProgressIndicatorDefaults.WarningThreshold -> colors.warningColor
        else -> colors.healthyColor
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd
        )
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(SainggikProgressIndicatorDefaults.TrackHeight)
                .background(
                    color = colors.trackColor,
                    shape = SainggikTheme.shapes.full
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(
                        fraction = animatedProgress
                    )
                    .fillMaxHeight()
                    .background(
                        color = progressColor,
                        shape = SainggikTheme.shapes.full
                    )
            )
        }

        Text(
            text = "$progress%",
            style = SainggikTheme.typography.monoSmall,
            color = colors.labelColor
        )
    }
}

@Preview
@Composable
private fun SainggikProgressIndicatorPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin
                ),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd
            )
        ) {
            SainggikProgressIndicator(
                progress = 45
            )

            SainggikProgressIndicator(
                progress = 80
            )

            SainggikProgressIndicator(
                progress = 100
            )
        }
    }
}
