package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class SainggikToggleColors(
    val checkedTrackColor: Color,
    val uncheckedTrackColor: Color,
    val disabledTrackColor: Color,
    val checkedThumbColor: Color,
    val uncheckedThumbColor: Color,
    val disabledThumbColor: Color,
    val checkedBorderColor: Color,
    val uncheckedBorderColor: Color,
    val disabledBorderColor: Color
)

object SainggikToggleDefaults {
    val TrackWidth = 50.dp
    val TrackHeight = 30.dp

    @Composable
    fun colors(
        checkedTrackColor: Color = SainggikTheme.colors.primary,
        uncheckedTrackColor: Color = SainggikTheme.colors.surfaceContainerHighest,
        disabledTrackColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        checkedThumbColor: Color = SainggikTheme.colors.onPrimary,
        uncheckedThumbColor: Color = SainggikTheme.colors.onSurfaceVariant,
        disabledThumbColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.4f),
        checkedBorderColor: Color = Color.Transparent,
        uncheckedBorderColor: Color = SainggikTheme.colors.outline,
        disabledBorderColor: Color = SainggikTheme.colors.outlineVariant
    ): SainggikToggleColors = SainggikToggleColors(
        checkedTrackColor = checkedTrackColor,
        uncheckedTrackColor = uncheckedTrackColor,
        disabledTrackColor = disabledTrackColor,
        checkedThumbColor = checkedThumbColor,
        uncheckedThumbColor = uncheckedThumbColor,
        disabledThumbColor = disabledThumbColor,
        checkedBorderColor = checkedBorderColor,
        uncheckedBorderColor = uncheckedBorderColor,
        disabledBorderColor = disabledBorderColor
    )
}

@Composable
fun SainggikToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: SainggikToggleColors = SainggikToggleDefaults.colors()
) {
    val trackColor by animateColorAsState(
        targetValue = when {
            !enabled -> colors.disabledTrackColor
            checked -> colors.checkedTrackColor
            else -> colors.uncheckedTrackColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "toggleTrackColor"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            !enabled -> colors.disabledBorderColor
            checked -> colors.checkedBorderColor
            else -> colors.uncheckedBorderColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "toggleBorderColor"
    )

    val thumbColor by animateColorAsState(
        targetValue = when {
            !enabled -> colors.disabledThumbColor
            checked -> colors.checkedThumbColor
            else -> colors.uncheckedThumbColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "toggleThumbColor"
    )

    val thumbSize by animateDpAsState(
        targetValue = if (checked) {
            22.dp
        } else {
            18.dp
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "toggleThumbSize"
    )

    val thumbOffsetX by animateDpAsState(
        targetValue = if (checked) {
            24.dp
        } else {
            4.dp
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "toggleThumbOffset"
    )

    Box(
        modifier = modifier
            .size(
                width = SainggikToggleDefaults.TrackWidth,
                height = SainggikToggleDefaults.TrackHeight
            )
            .clip(
                shape = SainggikTheme.shapes.full
            )
            .background(
                color = trackColor,
                shape = SainggikTheme.shapes.full
            )
            .border(
                width = 1.dp,
                color = borderColor,
                shape = SainggikTheme.shapes.full
            )
            .toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .offset(
                    x = thumbOffsetX
                )
                .size(thumbSize)
                .clip(
                    shape = SainggikTheme.shapes.full
                )
                .background(
                    color = thumbColor,
                    shape = SainggikTheme.shapes.full
                )
        )
    }
}

@Preview
@Composable
private fun SainggikTogglePreview() {
    SainggikTheme {
        Row(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin
                ),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg
            )
        ) {
            SainggikToggle(
                checked = true,
                onCheckedChange = {}
            )

            SainggikToggle(
                checked = false,
                onCheckedChange = {}
            )
        }
    }
}
