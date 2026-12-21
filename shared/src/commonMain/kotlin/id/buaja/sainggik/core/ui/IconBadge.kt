package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.ComingSoon
import id.buaja.sainggik.core.designsystem.icon.collection.SyncProblem
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
fun IconBadge(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    containerSize: Dp = 64.dp,
    iconSize: Dp = 30.dp,
    shape: Shape = SainggikTheme.shapes.extraLarge,
    containerColor: Color = SainggikTheme.colors.surfaceContainer,
    iconTint: Color = SainggikTheme.colors.primary,
) {
    Box(
        modifier = modifier
            .size(containerSize)
            .clip(shape = shape)
            .background(
                color = containerColor,
                shape = shape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            modifier = Modifier.size(iconSize),
            imageVector = icon,
            contentDescription = contentDescription,
            tint = iconTint,
        )
    }
}

@Preview
@Composable
private fun IconBadgePreview() {
    SainggikTheme {
        Row(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconBadge(
                icon = SainggikIcon.Budget,
            )

            IconBadge(
                icon = SainggikIcon.ComingSoon,
                containerSize = 80.dp,
                iconSize = 32.dp,
                containerColor = SainggikTheme.colors.primary,
                iconTint = SainggikTheme.colors.onPrimary,
            )

            IconBadge(
                icon = SainggikIcon.SyncProblem,
                containerSize = 40.dp,
                iconSize = 20.dp,
                shape = SainggikTheme.shapes.medium,
                containerColor = SainggikTheme.colors.errorContainer,
                iconTint = SainggikTheme.colors.onErrorContainer,
            )
        }
    }
}
