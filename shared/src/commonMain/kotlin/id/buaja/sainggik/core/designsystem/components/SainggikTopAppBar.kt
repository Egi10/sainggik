package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Back
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Immutable
data class SainggikTopAppBarColors(
    val titleColor: Color,
    val navigationIconColor: Color
)

object SainggikTopAppBarDefaults {
    val Height = 72.dp

    @Composable
    fun colors(
        titleColor: Color = SainggikTheme.colors.onSurface,
        navigationIconColor: Color = SainggikTheme.colors.onSurface
    ): SainggikTopAppBarColors = SainggikTopAppBarColors(
        titleColor = titleColor,
        navigationIconColor = navigationIconColor
    )
}

@Composable
fun SainggikTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    colors: SainggikTopAppBarColors = SainggikTopAppBarDefaults.colors()
) {
    Box(
        modifier = modifier
            .height(SainggikTopAppBarDefaults.Height)
            .padding(
                top = SainggikTheme.spacing.gutterLg,
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                bottom = SainggikTheme.spacing.gutterSm
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBackClick != null) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .rippleClickable(
                            onClick = onBackClick
                        ),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Icon(
                        imageVector = SainggikIcon.Back,
                        contentDescription = "Kembali",
                        tint = colors.navigationIconColor
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                )
            }

            Text(
                modifier = Modifier
                    .fillMaxWidth(
                        fraction = 0.845f
                    ),
                text = title,
                style = SainggikTheme.typography.titleLarge,
                color = colors.titleColor,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview
@Composable
private fun SainggikTopAppBarPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
        ) {
            SainggikTopAppBar(
                title = "Catat Transaksi",
                onBackClick = {}
            )
        }
    }
}
