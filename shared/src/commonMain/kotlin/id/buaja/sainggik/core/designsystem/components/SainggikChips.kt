package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Immutable
data class SainggikChipColors(
    val containerColor: Color,
    val contentColor: Color,
    val iconColor: Color,
    val borderColor: Color,
    val selectedContainerColor: Color = containerColor,
    val selectedContentColor: Color = contentColor,
    val selectedIconColor: Color = iconColor,
    val selectedBorderColor: Color = Color.Transparent,
    val disabledContainerColor: Color = containerColor,
    val disabledContentColor: Color = contentColor.copy(alpha = 0.5f),
    val disabledIconColor: Color = disabledContentColor,
)

object SainggikChipDefaults {
    val FilterChipContentPadding = PaddingValues(
        horizontal = 16.dp,
        vertical = 8.dp
    )
    val ActionChipContentPadding = PaddingValues(
        horizontal = 14.dp,
        vertical = 8.dp
    )
    val InputChipContentPadding = PaddingValues(
        start = 12.dp,
        end = 8.dp,
        top = 6.dp,
        bottom = 6.dp
    )

    @Composable
    fun filterChipColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        contentColor: Color = SainggikTheme.colors.onSurfaceVariant,
        iconColor: Color = contentColor,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        selectedContainerColor: Color = SainggikTheme.colors.primary,
        selectedContentColor: Color = SainggikTheme.colors.onPrimary,
        selectedIconColor: Color = selectedContentColor,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f),
        disabledIconColor: Color = disabledContentColor,
    ): SainggikChipColors = SainggikChipColors(
        containerColor = containerColor,
        contentColor = contentColor,
        iconColor = iconColor,
        borderColor = borderColor,
        selectedContainerColor = selectedContainerColor,
        selectedContentColor = selectedContentColor,
        selectedIconColor = selectedIconColor,
        selectedBorderColor = Color.Transparent,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        disabledIconColor = disabledIconColor,
    )

    @Composable
    fun actionChipColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        contentColor: Color = SainggikTheme.colors.onSurface,
        iconColor: Color = SainggikTheme.colors.primary,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f)
    ): SainggikChipColors = SainggikChipColors(
        containerColor = containerColor,
        contentColor = contentColor,
        iconColor = iconColor,
        borderColor = borderColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor
    )

    @Composable
    fun inputChipColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainer,
        contentColor: Color = SainggikTheme.colors.onSurface,
        iconColor: Color = SainggikTheme.colors.onSurfaceVariant,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        disabledContentColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f)
    ): SainggikChipColors = SainggikChipColors(
        containerColor = containerColor,
        contentColor = contentColor,
        iconColor = iconColor,
        borderColor = borderColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor
    )
}

@Deprecated(
    message = "Use SainggikFilterChip instead",
    replaceWith = ReplaceWith(
        expression = "SainggikFilterChip(selected = selected, label = label, onClick = onClick, modifier = modifier)"
    )
)
@Composable
fun SainggikChips(
    selected: Boolean,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    SainggikFilterChip(
        modifier = modifier,
        selected = selected,
        label = label,
        onClick = onClick
    )
}

@Composable
fun SainggikFilterChip(
    selected: Boolean,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
    colors: SainggikChipColors = SainggikChipDefaults.filterChipColors(),
    contentPadding: PaddingValues = SainggikChipDefaults.FilterChipContentPadding
) {
    val containerColor by animateColorAsState(
        targetValue = when {
            !enabled -> colors.disabledContainerColor
            selected -> colors.selectedContainerColor
            else -> colors.containerColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "filterChipContainerColor"
    )
    val contentColor by animateColorAsState(
        targetValue = when {
            !enabled -> colors.disabledContentColor
            selected -> colors.selectedContentColor
            else -> colors.contentColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "filterChipContentColor"
    )
    val iconColor by animateColorAsState(
        targetValue = when {
            !enabled -> colors.disabledIconColor
            selected -> colors.selectedIconColor
            else -> colors.iconColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "filterChipIconColor"
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) {
            colors.selectedBorderColor
        } else {
            colors.borderColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "filterChipBorderColor"
    )

    Row(
        modifier = modifier
            .semantics {
                role = Role.Checkbox
                this.selected = selected
            }
            .clip(
                shape = SainggikTheme.shapes.full
            )
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full
            )
            .border(
                width = 1.dp,
                color = borderColor,
                shape = SainggikTheme.shapes.full
            )
            .rippleClickable(
                onClick = onClick,
                enabled = enabled,
                role = Role.Checkbox
            )
            .padding(
                paddingValues = contentPadding
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leadingIcon?.let {
            Icon(
                modifier = Modifier
                    .size(16.dp),
                imageVector = it,
                contentDescription = null,
                tint = iconColor
            )

            Spacer(
                modifier = Modifier
                    .width(SainggikTheme.spacing.gutterXs + 2.dp)
            )
        }

        Text(
            text = label,
            style = SainggikTheme.typography.labelMedium,
            color = contentColor
        )
    }
}

@Composable
fun SainggikActionChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
    colors: SainggikChipColors = SainggikChipDefaults.actionChipColors(),
    contentPadding: PaddingValues = SainggikChipDefaults.ActionChipContentPadding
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
    val iconTint = if (enabled) {
        colors.iconColor
    } else {
        colors.disabledContentColor
    }

    Row(
        modifier = modifier
            .clip(
                shape = SainggikTheme.shapes.full
            )
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full
            )
            .border(
                width = 1.dp,
                color = colors.borderColor,
                shape = SainggikTheme.shapes.full
            )
            .rippleClickable(
                onClick = onClick,
                enabled = enabled,
                role = Role.Button
            )
            .padding(
                paddingValues = contentPadding
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leadingIcon?.let {
            Icon(
                modifier = Modifier
                    .size(16.dp),
                imageVector = it,
                contentDescription = null,
                tint = iconTint
            )

            Spacer(
                modifier = Modifier
                    .width(SainggikTheme.spacing.gutterXs + 2.dp)
            )
        }

        Text(
            text = label,
            style = SainggikTheme.typography.labelMedium,
            color = contentColor
        )
    }
}

@Composable
fun SainggikInputChip(
    label: String,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    colors: SainggikChipColors = SainggikChipDefaults.inputChipColors(),
    contentPadding: PaddingValues = SainggikChipDefaults.InputChipContentPadding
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
    val iconColor = if (enabled) {
        colors.iconColor
    } else {
        colors.disabledContentColor
    }

    Row(
        modifier = modifier
            .clip(
                shape = SainggikTheme.shapes.full
            )
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full
            )
            .border(
                width = 1.dp,
                color = colors.borderColor,
                shape = SainggikTheme.shapes.full
            )
            .then(
                if (onClick != null) {
                    Modifier.rippleClickable(
                        onClick = onClick,
                        enabled = enabled
                    )
                } else {
                    Modifier
                }
            )
            .padding(
                paddingValues = contentPadding
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leadingIcon?.let {
            Icon(
                modifier = Modifier
                    .size(16.dp),
                imageVector = it,
                contentDescription = null,
                tint = iconColor
            )

            Spacer(
                modifier = Modifier
                    .width(SainggikTheme.spacing.gutterXs + 2.dp)
            )
        }

        Text(
            text = label,
            style = SainggikTheme.typography.labelMedium,
            color = contentColor
        )

        Spacer(
            modifier = Modifier
                .width(SainggikTheme.spacing.gutterXs)
        )

        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(
                    shape = SainggikTheme.shapes.full
                )
                .rippleClickable(
                    onClick = onRemove,
                    enabled = enabled,
                    role = Role.Button
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(14.dp),
                imageVector = SainggikIcon.Close,
                contentDescription = "Hapus $label",
                tint = iconColor
            )
        }
    }
}

@Preview
@Composable
private fun SainggikChipsPreview() {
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
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm
                )
            ) {
                SainggikFilterChip(
                    selected = true,
                    label = "Hari ini",
                    onClick = {}
                )

                SainggikFilterChip(
                    selected = false,
                    label = "Bulan ini",
                    onClick = {}
                )

                SainggikFilterChip(
                    selected = true,
                    label = "Budget",
                    leadingIcon = SainggikIcon.Budget,
                    onClick = {}
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm
                )
            ) {
                SainggikActionChip(
                    label = "Pilih Periode",
                    leadingIcon = SainggikIcon.Calendar,
                    onClick = {}
                )

                SainggikInputChip(
                    label = "Makan & Minum",
                    onRemove = {}
                )
            }
        }
    }
}
