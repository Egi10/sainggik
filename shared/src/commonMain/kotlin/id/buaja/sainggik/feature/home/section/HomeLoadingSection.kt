package id.buaja.sainggik.feature.home.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikShimmerBox
import id.buaja.sainggik.core.designsystem.components.rememberShimmerBrush
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
internal fun HomeLoadingSection(
    modifier: Modifier = Modifier,
) {
    val shimmerBrush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterXs,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.section,
        ),
    ) {
        HomeHeroSkeleton(brush = shimmerBrush)

        HomeSectionSkeleton(brush = shimmerBrush) {
            SainggikCard(
                modifier = Modifier.fillMaxWidth(),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(100.dp)
                                .height(14.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = shimmerBrush,
                        )
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(150.dp)
                                .height(26.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = shimmerBrush,
                        )
                    }
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(90.dp)
                            .height(26.dp),
                        shape = SainggikTheme.shapes.full,
                        brush = shimmerBrush,
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    val heights = listOf(44.dp, 76.dp, 58.dp, 92.dp, 64.dp, 50.dp, 100.dp)
                    heights.forEach { barHeight ->
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(28.dp)
                                .height(barHeight),
                            shape = SainggikTheme.shapes.medium,
                            brush = shimmerBrush,
                        )
                    }
                }

                SainggikShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(36.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )
            }
        }

        HomeSectionSkeleton(brush = shimmerBrush) {
            SainggikCard(
                modifier = Modifier.fillMaxWidth(),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(130.dp)
                            .height(22.dp),
                        shape = SainggikTheme.shapes.small,
                        brush = shimmerBrush,
                    )
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(96.dp)
                            .height(22.dp),
                        shape = SainggikTheme.shapes.full,
                        brush = shimmerBrush,
                    )
                }
                repeat(3) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier.size(40.dp),
                            shape = SainggikTheme.shapes.medium,
                            brush = shimmerBrush,
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth(0.6f)
                                    .height(14.dp),
                                shape = SainggikTheme.shapes.small,
                                brush = shimmerBrush,
                            )
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp),
                                shape = SainggikTheme.shapes.full,
                                brush = shimmerBrush,
                            )
                        }
                    }
                }
            }
        }

        HomeSectionSkeleton(brush = shimmerBrush) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            ) {
                repeat(3) {
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(86.dp)
                            .height(34.dp),
                        shape = SainggikTheme.shapes.full,
                        brush = shimmerBrush,
                    )
                }
            }
            SainggikCard(
                modifier = Modifier.fillMaxWidth(),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            ) {
                repeat(3) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier.size(44.dp),
                            shape = SainggikTheme.shapes.medium,
                            brush = shimmerBrush,
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth(0.55f)
                                    .height(16.dp),
                                shape = SainggikTheme.shapes.small,
                                brush = shimmerBrush,
                            )
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth(0.4f)
                                    .height(12.dp),
                                shape = SainggikTheme.shapes.small,
                                brush = shimmerBrush,
                            )
                        }
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(72.dp)
                                .height(16.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = shimmerBrush,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeHeroSkeleton(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(all = 24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(130.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
            SainggikShimmerBox(
                modifier = Modifier
                    .width(80.dp)
                    .height(26.dp),
                shape = SainggikTheme.shapes.full,
                brush = brush,
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        SainggikShimmerBox(
            modifier = Modifier
                .width(190.dp)
                .height(34.dp),
            shape = SainggikTheme.shapes.small,
            brush = brush,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            repeat(2) {
                SainggikShimmerBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(68.dp),
                    shape = SainggikTheme.shapes.large,
                    brush = brush,
                )
            }
        }
    }
}

@Composable
private fun HomeSectionSkeleton(
    brush: Brush,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(160.dp)
                    .height(22.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
            SainggikShimmerBox(
                modifier = Modifier
                    .width(52.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
        }
        content()
    }
}

@Preview
@Composable
private fun HomeLoadingSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            HomeLoadingSection()
        }
    }
}
