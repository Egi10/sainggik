package id.buaja.sainggik.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Deprecated(
    message = "SainggikScrollableTab tidak lagi digunakan di design system baru. Gunakan SainggikFilterChip."
)
@Composable
fun SainggikScrollableTab(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        if (selectedTabIndex == 0 && tabs.size > 1) {
            onTabSelected(0)
        }
    }

    Column(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(
                    state = rememberScrollState()
                )
                .padding(
                    start = SainggikTheme.spacing.pageMargin
                )
        ) {
            tabs.forEachIndexed { index, title ->
                @Suppress("DEPRECATION")
                SainggikTab(
                    modifier = Modifier
                        .padding(
                            end = 32.dp
                        ),
                    text = title,
                    selected = selectedTabIndex == index,
                    onClick = {
                        onTabSelected(index)
                    }
                )
            }
        }

        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth(),
            thickness = 1.dp,
            color = SainggikTheme.colors.outlineVariant
        )
    }
}

@Deprecated(
    message = "SainggikTab tidak lagi digunakan di design system baru. Gunakan SainggikFilterChip."
)
@Composable
fun SainggikTab(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var textWidth by remember {
        mutableStateOf(
            value = 0.dp
        )
    }
    val density = LocalDensity.current

    val animatedIndicatorWidth by animateDpAsState(
        targetValue = if (selected) {
            textWidth
        } else {
            0.dp
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "indicator_width"
    )

    val animatedTextColor by animateColorAsState(
        targetValue = if (selected) {
            SainggikTheme.colors.primary
        } else {
            SainggikTheme.colors.onSurfaceVariant
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "text_color"
    )

    Column(
        modifier = modifier
            .rippleClickable(
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        Text(
            text = text,
            style = SainggikTheme.typography.labelLarge,
            color = animatedTextColor,
            onTextLayout = { textLayoutResult ->
                textWidth = with(density) {
                    textLayoutResult.size.width.toDp()
                }
            }
        )

        Spacer(
            modifier = Modifier
                .height(13.dp)
        )

        Box(
            modifier = Modifier
                .width(animatedIndicatorWidth)
                .height(2.dp)
                .background(
                    color = SainggikTheme.colors.primary
                )
        )
    }
}

@Suppress("DEPRECATION")
@Preview
@Composable
private fun SainggikScrollableTabPreview() {
    SainggikTheme {
        var selectedTab by rememberSaveable {
            mutableStateOf(
                value = 0
            )
        }
        val tabItems = listOf("Pengeluaran", "Pemasukan", "Budget", "Kantong")

        Box(
            modifier = Modifier
                .statusBarsPadding()
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    bottom = 24.dp
                )
        ) {
            SainggikScrollableTab(
                tabs = tabItems,
                selectedTabIndex = selectedTab,
                onTabSelected = {
                    selectedTab = it
                }
            )
        }
    }
}
