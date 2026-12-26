package id.buaja.sainggik.feature.report.section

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
internal fun ReportLoadingSection(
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
        ReportHeroSkeleton(brush = shimmerBrush)

        ReportSectionSkeleton(brush = shimmerBrush) {
            repeat(2) {
                SainggikCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = SainggikTheme.shapes.extraLarge,
                    contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
                        verticalAlignment = Alignment.Top,
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier.size(44.dp),
                            shape = SainggikTheme.shapes.medium,
                            brush = shimmerBrush,
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth(0.7f)
                                    .height(18.dp),
                                shape = SainggikTheme.shapes.small,
                                brush = shimmerBrush,
                            )
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .width(100.dp)
                                    .height(20.dp),
                                shape = SainggikTheme.shapes.full,
                                brush = shimmerBrush,
                            )
                            SainggikShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(36.dp),
                                shape = SainggikTheme.shapes.small,
                                brush = shimmerBrush,
                            )
                        }
                    }
                }
            }
        }

        ReportSectionSkeleton(brush = shimmerBrush) {
            SainggikCard(
                modifier = Modifier.fillMaxWidth(),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            ) {
                SainggikShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )
                repeat(4) {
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
                                    .fillMaxWidth(0.6f)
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
                                .width(76.dp)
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
private fun ReportHeroSkeleton(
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
                    .width(140.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
            SainggikShimmerBox(
                modifier = Modifier
                    .width(110.dp)
                    .height(26.dp),
                shape = SainggikTheme.shapes.full,
                brush = brush,
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        SainggikShimmerBox(
            modifier = Modifier
                .width(200.dp)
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
                        .height(74.dp),
                    shape = SainggikTheme.shapes.large,
                    brush = brush,
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        SainggikShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(18.dp),
            shape = SainggikTheme.shapes.small,
            brush = brush,
        )
    }
}

@Composable
private fun ReportSectionSkeleton(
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
                    .width(180.dp)
                    .height(22.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
            SainggikShimmerBox(
                modifier = Modifier
                    .width(72.dp)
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
private fun ReportLoadingSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(SainggikTheme.colors.background),
        ) {
            ReportLoadingSection()
        }
    }
}
