package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
fun StatBox(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    containerColor: Color = SainggikTheme.colors.surfaceContainerLow,
    labelColor: Color = SainggikTheme.colors.onSurfaceVariant,
    valueColor: Color = SainggikTheme.colors.onSurface,
    labelStyle: TextStyle = SainggikTheme.typography.bodySmall,
    valueStyle: TextStyle = SainggikTheme.typography.titleMedium,
    shape: Shape = SainggikTheme.shapes.large,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = 14.dp,
        vertical = SainggikTheme.spacing.gutterMd,
    ),
) {
    Column(
        modifier = modifier
            .clip(shape = shape)
            .background(
                color = containerColor,
                shape = shape,
            )
            .padding(paddingValues = contentPadding),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterXs,
        ),
    ) {
        Text(
            text = label,
            style = labelStyle,
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Text(
            text = value,
            style = valueStyle,
            color = valueColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview
@Composable
private fun StatBoxPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd,
                ),
            ) {
                StatBox(
                    modifier = Modifier.weight(1f),
                    label = "Total Terpakai",
                    value = "Rp 5.620.000",
                    labelStyle = SainggikTheme.typography.labelSmall,
                    valueStyle = SainggikTheme.typography.titleSmall,
                    contentPadding = PaddingValues(
                        all = SainggikTheme.spacing.gutterMd,
                    ),
                )

                StatBox(
                    modifier = Modifier.weight(1f),
                    label = "Sisa Hemat",
                    value = "Rp 380.000",
                    valueColor = SainggikTheme.colors.secondary,
                    labelStyle = SainggikTheme.typography.labelSmall,
                    valueStyle = SainggikTheme.typography.titleSmall,
                    contentPadding = PaddingValues(
                        all = SainggikTheme.spacing.gutterMd,
                    ),
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = SainggikTheme.shapes.extraLarge)
                    .background(color = SainggikTheme.colors.primary)
                    .padding(all = SainggikTheme.spacing.gutterLg),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd,
                ),
            ) {
                StatBox(
                    modifier = Modifier.weight(1f),
                    label = "Sudah Terpakai",
                    value = "Rp 4.050.000",
                    containerColor = SainggikTheme.colors.onPrimary.copy(alpha = 0.12f),
                    labelColor = SainggikTheme.colors.onPrimaryContainer,
                    valueColor = SainggikTheme.colors.onPrimary,
                )

                StatBox(
                    modifier = Modifier.weight(1f),
                    label = "Total Limit",
                    value = "Rp 6.000.000",
                    containerColor = SainggikTheme.colors.onPrimary.copy(alpha = 0.12f),
                    labelColor = SainggikTheme.colors.onPrimaryContainer,
                    valueColor = SainggikTheme.colors.onPrimary,
                )
            }
        }
    }
}
