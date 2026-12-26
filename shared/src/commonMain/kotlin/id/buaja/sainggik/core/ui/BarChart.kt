package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class BarChartItem(
    val label: String,
    val value: Double,
    val valueLabel: String,
    val barColor: Color,
    val valueColor: Color,
)

@Composable
fun BarChart(
    items: List<BarChartItem>,
    modifier: Modifier = Modifier,
    chartHeight: Dp = 168.dp,
    maxBarHeight: Dp = 112.dp,
    minBarHeight: Dp = 16.dp,
    emptyBarHeight: Dp = 8.dp,
    barWidth: Dp = 46.dp,
    barShape: Shape = RoundedCornerShape(
        topStart = 14.dp,
        topEnd = 14.dp,
        bottomStart = 6.dp,
        bottomEnd = 6.dp,
    ),
    valueLabelStyle: TextStyle = SainggikTheme.typography.labelMedium,
    labelStyle: TextStyle = SainggikTheme.typography.bodySmall,
    labelColor: Color = SainggikTheme.colors.onSurfaceVariant,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.SpaceEvenly,
) {
    if (items.isEmpty()) return

    val maxValue = items.maxOfOrNull { it.value }
        ?.takeIf { it > 0.0 } ?: 1.0

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(chartHeight),
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = Alignment.Bottom,
    ) {
        items.forEach { item ->
            val ratio = (item.value / maxValue).toFloat().coerceIn(0f, 1f)
            val barHeight = if (item.value <= 0.0) {
                emptyBarHeight
            } else {
                (maxBarHeight.value * ratio).dp.coerceAtLeast(minBarHeight)
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
            ) {
                Text(
                    text = item.valueLabel,
                    style = valueLabelStyle,
                    color = item.valueColor,
                    maxLines = 1,
                )

                Spacer(
                    modifier = Modifier.height(6.dp),
                )

                Box(
                    modifier = Modifier
                        .width(barWidth)
                        .height(barHeight)
                        .clip(shape = barShape)
                        .background(color = item.barColor),
                )

                Spacer(
                    modifier = Modifier.height(SainggikTheme.spacing.gutterSm),
                )

                Text(
                    text = item.label,
                    style = labelStyle,
                    color = labelColor,
                    maxLines = 1,
                )
            }
        }
    }
}

@Preview(name = "BarChart - Filled")
@Composable
private fun BarChartPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BarChart(
                items = listOf(
                    BarChartItem(
                        label = "Mgg 1",
                        value = 2_100_000.0,
                        valueLabel = "2,1 jt",
                        barColor = SainggikTheme.colors.primary,
                        valueColor = SainggikTheme.colors.primary,
                    ),
                    BarChartItem(
                        label = "Mgg 2",
                        value = 1_400_000.0,
                        valueLabel = "1,4 jt",
                        barColor = SainggikTheme.colors.primaryContainer,
                        valueColor = SainggikTheme.colors.onSurfaceVariant,
                    ),
                    BarChartItem(
                        label = "Mgg 3",
                        value = 1_300_000.0,
                        valueLabel = "1,3 jt",
                        barColor = SainggikTheme.colors.primaryContainer,
                        valueColor = SainggikTheme.colors.onSurfaceVariant,
                    ),
                    BarChartItem(
                        label = "Mgg 4",
                        value = 1_000_000.0,
                        valueLabel = "1,0 jt",
                        barColor = SainggikTheme.colors.secondaryContainer,
                        valueColor = SainggikTheme.colors.onSurfaceVariant,
                    ),
                ),
            )
        }
    }
}

@Preview(name = "BarChart - With Zero Values")
@Composable
private fun BarChartWithZeroPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BarChart(
                items = listOf(
                    BarChartItem(
                        label = "Mgg 1",
                        value = 0.0,
                        valueLabel = "0",
                        barColor = SainggikTheme.colors.surfaceContainer,
                        valueColor = SainggikTheme.colors.onSurfaceVariant,
                    ),
                    BarChartItem(
                        label = "Mgg 2",
                        value = 750_000.0,
                        valueLabel = "750 rb",
                        barColor = SainggikTheme.colors.primary,
                        valueColor = SainggikTheme.colors.primary,
                    ),
                    BarChartItem(
                        label = "Mgg 3",
                        value = 0.0,
                        valueLabel = "0",
                        barColor = SainggikTheme.colors.surfaceContainer,
                        valueColor = SainggikTheme.colors.onSurfaceVariant,
                    ),
                    BarChartItem(
                        label = "Mgg 4",
                        value = 250_000.0,
                        valueLabel = "250 rb",
                        barColor = SainggikTheme.colors.secondaryContainer,
                        valueColor = SainggikTheme.colors.onSurfaceVariant,
                    ),
                ),
            )
        }
    }
}
