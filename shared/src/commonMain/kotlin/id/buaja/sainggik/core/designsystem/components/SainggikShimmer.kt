package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
fun rememberShimmerBrush(
    baseColor: Color = SainggikTheme.colors.surfaceContainerHigh,
    highlightColor: Color = SainggikTheme.colors.surfaceContainerLow,
    durationMillis: Int = 1100,
): Brush {
    val transition = rememberInfiniteTransition(label = "SainggikShimmerTransition")
    val translateAnim by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = durationMillis,
                easing = LinearEasing,
            ),
            repeatMode = RepeatMode.Restart,
        ),
        label = "SainggikShimmerOffset",
    )

    return Brush.linearGradient(
        colors = listOf(
            baseColor,
            highlightColor,
            baseColor,
        ),
        start = Offset(x = translateAnim - 300f, y = 0f),
        end = Offset(x = translateAnim, y = 260f),
    )
}

@Composable
fun SainggikShimmerBox(
    modifier: Modifier = Modifier,
    shape: Shape = SainggikTheme.shapes.small,
    brush: Brush = rememberShimmerBrush(),
) {
    Box(
        modifier = modifier
            .clip(shape = shape)
            .background(
                brush = brush,
                shape = shape,
            ),
    )
}

@Preview
@Composable
private fun SainggikShimmerBoxPreview() {
    SainggikTheme {
        val brush = rememberShimmerBrush()
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(140.dp)
                    .height(16.dp),
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = SainggikTheme.shapes.large,
                brush = brush,
            )
        }
    }
}
