package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Settings
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Immutable
data class SainggikButtonColors(
    val containerColor: Color,
    val contentColor: Color,
    val disabledContainerColor: Color,
    val disabledContentColor: Color,
    val borderColor: Color = Color.Transparent,
    val disabledBorderColor: Color = Color.Transparent,
    val rippleColor: Color = contentColor,
)

enum class SainggikButtonSize(
    val height: Dp,
    val contentPadding: PaddingValues,
    val iconSize: Dp,
    val iconSpacing: Dp = 8.dp,
) {
    ExtraSmall(
        height = SainggikButtonDefaults.ExtraSmallHeight,
        contentPadding = SainggikButtonDefaults.ExtraSmallContentPadding,
        iconSize = 12.dp,
        iconSpacing = 4.dp,
    ),
    Small(
        height = SainggikButtonDefaults.SmallHeight,
        contentPadding = SainggikButtonDefaults.SmallContentPadding,
        iconSize = 16.dp,
    ),
    Medium(
        height = SainggikButtonDefaults.MediumHeight,
        contentPadding = SainggikButtonDefaults.MediumContentPadding,
        iconSize = 16.dp,
    ),
    Large(
        height = SainggikButtonDefaults.LargeHeight,
        contentPadding = SainggikButtonDefaults.LargeContentPadding,
        iconSize = 16.dp,
    ),
}

object SainggikButtonDefaults {
    val ExtraSmallHeight = 22.dp
    val SmallHeight = 36.dp
    val MediumHeight = 44.dp
    val LargeHeight = 46.dp
    val IconButtonSize = 40.dp

    val ExtraSmallContentPadding = PaddingValues(
        horizontal = 10.dp,
        vertical = 4.dp,
    )
    val SmallContentPadding = PaddingValues(
        horizontal = 16.dp,
        vertical = 6.dp,
    )
    val MediumContentPadding = PaddingValues(
        horizontal = 20.dp,
        vertical = 10.dp,
    )
    val LargeContentPadding = PaddingValues(
        horizontal = 24.dp,
        vertical = 12.dp,
    )

    @Composable
    fun primaryColors(
        containerColor: Color = SainggikTheme.colors.primary,
        contentColor: Color = SainggikTheme.colors.onPrimary,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f),
    ): SainggikButtonColors = SainggikButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        rippleColor = contentColor,
    )

    @Composable
    fun secondaryColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        contentColor: Color = SainggikTheme.colors.primary,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerLow,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f),
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        disabledBorderColor: Color = SainggikTheme.colors.outlineVariant.copy(alpha = 0.5f),
    ): SainggikButtonColors = SainggikButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        borderColor = borderColor,
        disabledBorderColor = disabledBorderColor,
        rippleColor = contentColor,
    )

    @Composable
    fun destructiveColors(
        containerColor: Color = SainggikTheme.colors.error,
        contentColor: Color = SainggikTheme.colors.onError,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f),
    ): SainggikButtonColors = SainggikButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        rippleColor = contentColor,
    )

    @Composable
    fun iconColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        contentColor: Color = SainggikTheme.colors.onSurface,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f),
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        disabledBorderColor: Color = SainggikTheme.colors.outlineVariant.copy(alpha = 0.5f),
    ): SainggikButtonColors = SainggikButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        borderColor = borderColor,
        disabledBorderColor = disabledBorderColor,
        rippleColor = contentColor,
    )
}

@Composable
fun SainggikButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enable: Boolean = true,
    size: SainggikButtonSize = SainggikButtonSize.Medium,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    colors: SainggikButtonColors = SainggikButtonDefaults.primaryColors(),
    contentPadding: PaddingValues = size.contentPadding,
) {
    BaseSainggikButton(
        modifier = modifier,
        text = text,
        onClick = onClick,
        enabled = enable,
        size = size,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        colors = colors,
        contentPadding = contentPadding,
    )
}

@Composable
fun SainggikSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: SainggikButtonSize = SainggikButtonSize.Medium,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    colors: SainggikButtonColors = SainggikButtonDefaults.secondaryColors(),
    contentPadding: PaddingValues = size.contentPadding,
) {
    BaseSainggikButton(
        modifier = modifier,
        text = text,
        onClick = onClick,
        enabled = enabled,
        size = size,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        colors = colors,
        contentPadding = contentPadding,
    )
}

@Composable
fun SainggikDestructiveButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: SainggikButtonSize = SainggikButtonSize.Medium,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    colors: SainggikButtonColors = SainggikButtonDefaults.destructiveColors(),
    contentPadding: PaddingValues = size.contentPadding,
) {
    BaseSainggikButton(
        modifier = modifier,
        text = text,
        onClick = onClick,
        enabled = enabled,
        size = size,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        colors = colors,
        contentPadding = contentPadding,
    )
}

@Composable
fun SainggikIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: SainggikButtonColors = SainggikButtonDefaults.iconColors(),
) {
    val containerColor = if (enabled) {
        colors.containerColor
    } else {
        colors.disabledContainerColor
    }
    val contentColor = if (enabled) {
        colors.contentColor
    } else {
        colors.disabledContentColor
    }
    val borderColor = if (enabled) {
        colors.borderColor
    } else {
        colors.disabledBorderColor
    }

    Box(
        modifier = modifier
            .size(SainggikButtonDefaults.IconButtonSize)
            .clip(
                shape = SainggikTheme.shapes.full,
            )
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full,
            )
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = SainggikTheme.shapes.full,
                    )
                } else {
                    Modifier
                },
            )
            .rippleClickable(
                onClick = onClick,
                enabled = enabled,
                role = Role.Button,
                rippleColor = colors.rippleColor,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            modifier = Modifier
                .size(18.dp),
            imageVector = icon,
            contentDescription = contentDescription,
            tint = contentColor,
        )
    }
}

@Composable
private fun BaseSainggikButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean,
    size: SainggikButtonSize,
    leadingIcon: ImageVector?,
    trailingIcon: ImageVector?,
    colors: SainggikButtonColors,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val containerColor = if (enabled) {
        colors.containerColor
    } else {
        colors.disabledContainerColor
    }
    val contentColor = if (enabled) {
        colors.contentColor
    } else {
        colors.disabledContentColor
    }
    val borderColor = if (enabled) {
        colors.borderColor
    } else {
        colors.disabledBorderColor
    }

    Row(
        modifier = modifier
            .defaultMinSize(
                minHeight = size.height,
            )
            .clip(
                shape = SainggikTheme.shapes.full,
            )
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full,
            )
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = SainggikTheme.shapes.full,
                    )
                } else {
                    Modifier
                },
            )
            .rippleClickable(
                onClick = onClick,
                enabled = enabled,
                role = Role.Button,
                rippleColor = colors.rippleColor,
            )
            .padding(
                paddingValues = contentPadding,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = size.iconSpacing,
            alignment = Alignment.CenterHorizontally,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        leadingIcon?.let {
            Icon(
                modifier = Modifier
                    .size(size.iconSize),
                imageVector = it,
                contentDescription = null,
                tint = contentColor,
            )
        }

        Text(
            text = text,
            style = if (size == SainggikButtonSize.ExtraSmall) {
                SainggikTheme.typography.labelSmall
            } else {
                SainggikTheme.typography.labelLarge
            },
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        trailingIcon?.let {
            Icon(
                modifier = Modifier
                    .size(size.iconSize),
                imageVector = it,
                contentDescription = null,
                tint = contentColor,
            )
        }
    }
}

@Preview
@Composable
private fun SainggikButtonPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow,
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin,
                ),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            SainggikButton(
                text = "Extra Small (22dp)",
                size = SainggikButtonSize.ExtraSmall,
                leadingIcon = SainggikIcon.Add,
                onClick = {},
            )

            SainggikButton(
                text = "Small (36dp)",
                size = SainggikButtonSize.Small,
                leadingIcon = SainggikIcon.Add,
                onClick = {},
            )

            SainggikButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Medium (44dp)",
                size = SainggikButtonSize.Medium,
                onClick = {},
            )

            SainggikButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Large (46dp)",
                size = SainggikButtonSize.Large,
                leadingIcon = SainggikIcon.Add,
                onClick = {},
            )

            SainggikButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Simpan Perubahan",
                enable = false,
                onClick = {},
            )

            SainggikSecondaryButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Atur Budget",
                onClick = {},
            )

            SainggikDestructiveButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Hapus Transaksi",
                onClick = {},
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd,
                ),
            ) {
                SainggikIconButton(
                    icon = SainggikIcon.Add,
                    contentDescription = "Tambah",
                    onClick = {},
                    colors = SainggikButtonDefaults.primaryColors(),
                )

                SainggikIconButton(
                    icon = SainggikIcon.Settings,
                    contentDescription = "Pengaturan",
                    onClick = {},
                )
            }
        }
    }
}
