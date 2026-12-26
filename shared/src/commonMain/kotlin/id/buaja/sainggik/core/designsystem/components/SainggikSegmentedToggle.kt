package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Immutable
data class SainggikSegmentedToggleColors(
    val containerColor: Color,
    val selectedContainerColor: Color,
    val unselectedContainerColor: Color,
    val selectedContentColor: Color,
    val unselectedContentColor: Color,
)

object SainggikSegmentedToggleDefaults {
    @Composable
    fun colors(
        containerColor: Color = SainggikTheme.colors.surfaceContainer,
        selectedContainerColor: Color = SainggikTheme.colors.primary,
        unselectedContainerColor: Color = Color.Transparent,
        selectedContentColor: Color = SainggikTheme.colors.onPrimary,
        unselectedContentColor: Color = SainggikTheme.colors.onSurfaceVariant,
    ): SainggikSegmentedToggleColors = SainggikSegmentedToggleColors(
        containerColor = containerColor,
        selectedContainerColor = selectedContainerColor,
        unselectedContainerColor = unselectedContainerColor,
        selectedContentColor = selectedContentColor,
        unselectedContentColor = unselectedContentColor,
    )
}

@Composable
fun <T> SainggikSegmentedToggle(
    items: List<T>,
    selectedItem: T,
    onItemSelected: (T) -> Unit,
    itemLabel: @Composable (T) -> String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: SainggikSegmentedToggleColors = SainggikSegmentedToggleDefaults.colors(),
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = SainggikTheme.shapes.full)
            .background(
                color = colors.containerColor,
                shape = SainggikTheme.shapes.full,
            )
            .padding(all = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items.forEach { item ->
            SegmentItem(
                modifier = Modifier
                    .weight(1f),
                label = itemLabel(item),
                selected = selectedItem == item,
                enabled = enabled,
                colors = colors,
                onClick = {
                    onItemSelected(item)
                },
            )
        }
    }
}

@Composable
private fun SegmentItem(
    label: String,
    selected: Boolean,
    enabled: Boolean,
    colors: SainggikSegmentedToggleColors,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val containerColor by animateColorAsState(
        targetValue = if (selected) {
            colors.selectedContainerColor
        } else {
            colors.unselectedContainerColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "segmentContainerColor",
    )

    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            colors.selectedContentColor
        } else {
            colors.unselectedContentColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "segmentContentColor",
    )

    Box(
        modifier = modifier
            .clip(shape = SainggikTheme.shapes.full)
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full,
            )
            .semantics {
                this.selected = selected
            }
            .rippleClickable(
                enabled = enabled,
                onClick = onClick,
                role = Role.Tab,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = 10.dp,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.titleSmall,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview
@Composable
private fun SainggikSegmentedTogglePreview() {
    val options = listOf("Pengeluaran", "Pemasukan")

    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            SainggikSegmentedToggle(
                items = options,
                selectedItem = options.first(),
                onItemSelected = {},
                itemLabel = { it },
            )

            SainggikSegmentedToggle(
                items = options,
                selectedItem = options.last(),
                onItemSelected = {},
                itemLabel = { it },
            )
        }
    }
}
