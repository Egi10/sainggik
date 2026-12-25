package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Payments
import id.buaja.sainggik.core.designsystem.icon.collection.Restaurant
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Composable
fun ListItemRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = SainggikTheme.spacing.gutterLg,
        vertical = 14.dp,
    ),
    iconContainerSize: Dp = 44.dp,
    iconSize: Dp = 20.dp,
    iconShape: Shape = SainggikTheme.shapes.medium,
    iconContainerColor: Color = SainggikTheme.colors.surfaceContainer,
    iconTint: Color = SainggikTheme.colors.primary,
    titleStyle: TextStyle = SainggikTheme.typography.titleMedium,
    titleColor: Color = SainggikTheme.colors.onSurface,
    subtitleStyle: TextStyle = SainggikTheme.typography.bodySmall,
    subtitleColor: Color = SainggikTheme.colors.onSurfaceVariant,
    trailingContent: @Composable (() -> Unit)? = null,
) {
    val clickableModifier = if (onClick != null) {
        Modifier.rippleClickable(
            onClick = onClick,
            role = Role.Button,
        )
    } else {
        Modifier
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(clickableModifier)
            .padding(paddingValues = contentPadding),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconBadge(
            icon = icon,
            containerSize = iconContainerSize,
            iconSize = iconSize,
            shape = iconShape,
            containerColor = iconContainerColor,
            iconTint = iconTint,
        )

        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = title,
                style = titleStyle,
                color = titleColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = subtitle,
                style = subtitleStyle,
                color = subtitleColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        if (trailingContent != null) {
            trailingContent()
        }
    }
}

@Composable
fun ListItemRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    trailingText: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = SainggikTheme.spacing.gutterLg,
        vertical = 14.dp,
    ),
    iconContainerSize: Dp = 44.dp,
    iconSize: Dp = 20.dp,
    iconShape: Shape = SainggikTheme.shapes.medium,
    iconContainerColor: Color = SainggikTheme.colors.surfaceContainer,
    iconTint: Color = SainggikTheme.colors.primary,
    titleStyle: TextStyle = SainggikTheme.typography.titleMedium,
    titleColor: Color = SainggikTheme.colors.onSurface,
    subtitleStyle: TextStyle = SainggikTheme.typography.bodySmall,
    subtitleColor: Color = SainggikTheme.colors.onSurfaceVariant,
    trailingTextStyle: TextStyle = SainggikTheme.typography.titleSmall,
    trailingTextColor: Color = SainggikTheme.colors.onSurface,
) {
    ListItemRow(
        modifier = modifier,
        icon = icon,
        title = title,
        subtitle = subtitle,
        onClick = onClick,
        contentPadding = contentPadding,
        iconContainerSize = iconContainerSize,
        iconSize = iconSize,
        iconShape = iconShape,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint,
        titleStyle = titleStyle,
        titleColor = titleColor,
        subtitleStyle = subtitleStyle,
        subtitleColor = subtitleColor,
        trailingContent = {
            Text(
                text = trailingText,
                style = trailingTextStyle,
                color = trailingTextColor,
                maxLines = 1,
            )
        },
    )
}

@Preview
@Composable
private fun ListItemRowPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest),
        ) {
            ListItemRow(
                icon = SainggikIcon.Restaurant,
                title = "Kopi Kenangan",
                subtitle = "Makanan & Minuman · 09:42",
                trailingText = "-Rp 28.000",
                trailingTextColor = SainggikTheme.colors.error,
                onClick = {},
            )

            HorizontalDivider(
                color = SainggikTheme.colors.outlineVariant,
            )

            ListItemRow(
                icon = SainggikIcon.Payments,
                title = "Gaji Bulanan",
                subtitle = "Gaji · 08:00",
                trailingText = "+Rp 12.500.000",
                iconContainerColor = SainggikTheme.colors.secondaryContainer,
                iconTint = SainggikTheme.colors.onSecondaryContainer,
                trailingTextColor = SainggikTheme.colors.success,
                onClick = {},
            )
        }
    }
}
