package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.ErrorOutline
import id.buaja.sainggik.core.designsystem.icon.collection.Schedule
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
fun StatusBadge(
    text: String,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    iconSize: Dp = 14.dp,
    containerColor: Color = SainggikTheme.colors.secondaryContainer,
    contentColor: Color = SainggikTheme.colors.onSecondaryContainer,
    borderColor: Color = Color.Transparent,
    shape: Shape = SainggikTheme.shapes.full,
    textStyle: TextStyle = SainggikTheme.typography.labelMedium,
    contentPadding: PaddingValues = if (leadingIcon != null) {
        PaddingValues(
            horizontal = SainggikTheme.spacing.gutterMd,
            vertical = 6.dp,
        )
    } else {
        PaddingValues(
            horizontal = 10.dp,
            vertical = SainggikTheme.spacing.gutterXs,
        )
    },
) {
    Row(
        modifier = modifier
            .clip(shape = shape)
            .background(
                color = containerColor,
                shape = shape,
            )
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = shape,
                    )
                } else {
                    Modifier
                },
            )
            .padding(paddingValues = contentPadding),
        horizontalArrangement = Arrangement.spacedBy(
            space = 6.dp,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            Icon(
                modifier = Modifier.size(iconSize),
                imageVector = leadingIcon,
                contentDescription = null,
                tint = contentColor,
            )
        }

        Text(
            text = text,
            style = textStyle,
            color = contentColor,
        )
    }
}

@Preview
@Composable
private fun StatusBadgePreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
            ) {
                StatusBadge(
                    text = "68% terpakai",
                )

                StatusBadge(
                    text = "85%",
                    containerColor = SainggikTheme.colors.tertiaryContainer,
                    contentColor = SainggikTheme.colors.onTertiaryContainer,
                )

                StatusBadge(
                    text = "115%",
                    containerColor = SainggikTheme.colors.errorContainer,
                    contentColor = SainggikTheme.colors.onErrorContainer,
                )
            }

            StatusBadge(
                text = "Sedang Dikembangkan",
                leadingIcon = SainggikIcon.Schedule,
            )

            StatusBadge(
                text = "Gangguan Memuat Data",
                leadingIcon = SainggikIcon.ErrorOutline,
                containerColor = SainggikTheme.colors.errorContainer,
                contentColor = SainggikTheme.colors.onErrorContainer,
            )
        }
    }
}
