package id.buaja.sainggik.feature.category.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikShimmerBox
import id.buaja.sainggik.core.designsystem.components.rememberShimmerBrush
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
internal fun CategoryLoadingSection(
    modifier: Modifier = Modifier,
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = modifier.padding(
            horizontal = SainggikTheme.spacing.pageMargin,
            vertical = SainggikTheme.spacing.gutterMd,
        ),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SainggikTheme.spacing.gutterXs),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(180.dp)
                    .height(18.dp),
                brush = brush,
            )
            SainggikShimmerBox(
                modifier = Modifier
                    .width(64.dp)
                    .height(16.dp),
                brush = brush,
            )
        }

        SainggikCard(
            modifier = Modifier.fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(all = 0.dp),
        ) {
            repeat(6) { index ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = SainggikTheme.spacing.gutterLg,
                            vertical = 14.dp,
                        ),
                    horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SainggikShimmerBox(
                        modifier = Modifier.size(44.dp),
                        shape = SainggikTheme.shapes.medium,
                        brush = brush,
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(140.dp)
                                .height(16.dp),
                            brush = brush,
                        )
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(110.dp)
                                .height(12.dp),
                            brush = brush,
                        )
                    }
                    SainggikShimmerBox(
                        modifier = Modifier.size(20.dp),
                        shape = SainggikTheme.shapes.full,
                        brush = brush,
                    )
                    SainggikShimmerBox(
                        modifier = Modifier.size(20.dp),
                        shape = SainggikTheme.shapes.full,
                        brush = brush,
                    )
                }

                if (index < 5) {
                    HorizontalDivider(
                        color = SainggikTheme.colors.outlineVariant.copy(alpha = 0.7f),
                        thickness = 1.dp,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun CategoryLoadingSectionPreview() {
    SainggikTheme {
        CategoryLoadingSection(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        )
    }
}
