package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Home
import id.buaja.sainggik.core.designsystem.icon.collection.Saving
import id.buaja.sainggik.core.designsystem.icon.collection.Transactions
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Stable
data class SainggikNavigationBarMenu(
    val icon: ImageVector,
    val label: String,
    val destination: Any
)

@Immutable
data class SainggikNavigationBarColors(
    val containerColor: Color,
    val dividerColor: Color,
    val selectedColor: Color,
    val unselectedColor: Color,
    val shadowColor: Color
)

object SainggikNavigationBarDefaults {
    val MinHeight = 72.dp
    val Elevation = 12.dp

    @Composable
    fun colors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        dividerColor: Color = SainggikTheme.colors.outlineVariant,
        selectedColor: Color = SainggikTheme.colors.primary,
        unselectedColor: Color = SainggikTheme.colors.onSurfaceVariant,
        shadowColor: Color = SainggikTheme.colors.primary.copy(alpha = 0.18f)
    ): SainggikNavigationBarColors = SainggikNavigationBarColors(
        containerColor = containerColor,
        dividerColor = dividerColor,
        selectedColor = selectedColor,
        unselectedColor = unselectedColor,
        shadowColor = shadowColor
    )
}

@Composable
fun SainggikNavigationBar(
    items: List<SainggikNavigationBarMenu>,
    selected: SainggikNavigationBarMenu?,
    onItemClick: (SainggikNavigationBarMenu) -> Unit,
    modifier: Modifier = Modifier,
    colors: SainggikNavigationBarColors = SainggikNavigationBarDefaults.colors()
) {
    Surface(
        modifier = modifier
            .shadow(
                elevation = SainggikNavigationBarDefaults.Elevation,
                shape = RectangleShape,
                ambientColor = colors.shadowColor,
                spotColor = colors.shadowColor
            ),
        color = colors.containerColor
    ) {
        Column {
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                color = colors.dividerColor
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = SainggikTheme.spacing.pageMargin
                    )
                    .windowInsetsPadding(
                        insets = WindowInsets.navigationBars
                    )
                    .defaultMinSize(
                        minHeight = SainggikNavigationBarDefaults.MinHeight
                    )
                    .selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm
                ),
                content = {
                    items.forEach { item ->
                        SainggikNavigationBarItem(
                            modifier = Modifier
                                .weight(1f)
                                .rippleClickable(
                                    onClick = {
                                        onItemClick.invoke(item)
                                    }
                                )
                                .padding(
                                    vertical = SainggikTheme.spacing.gutterMd
                                ),
                            icon = item.icon,
                            label = item.label,
                            selected = selected == item,
                            colors = colors
                        )
                    }
                }
            )
        }
    }
}

@Composable
fun SainggikNavigationBarItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    colors: SainggikNavigationBarColors = SainggikNavigationBarDefaults.colors()
) {
    val animatedColor by animateColorAsState(
        targetValue = if (selected) {
            colors.selectedColor
        } else {
            colors.unselectedColor
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "navigationItemColor"
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterXs + 2.dp
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = animatedColor
        )

        Text(
            text = label,
            style = SainggikTheme.typography.labelSmall,
            color = animatedColor
        )
    }
}

@Preview
@Composable
fun SainggikNavigationBarPreview() {
    SainggikTheme {
        val items = listOf(
            SainggikNavigationBarMenu(
                icon = SainggikIcon.Home,
                label = "Beranda",
                destination = ""
            ),
            SainggikNavigationBarMenu(
                icon = SainggikIcon.Transactions,
                label = "Aktivitas",
                destination = ""
            ),
            SainggikNavigationBarMenu(
                icon = SainggikIcon.Budget,
                label = "Budget",
                destination = ""
            ),
            SainggikNavigationBarMenu(
                icon = SainggikIcon.Saving,
                label = "Kantong",
                destination = ""
            )
        )

        Scaffold(
            containerColor = SainggikTheme.colors.surfaceContainerLow,
            bottomBar = {
                SainggikNavigationBar(
                    items = items,
                    selected = items.first(),
                    onItemClick = {}
                )
            }
        ) {
        }
    }
}
