package id.buaja.sainggik.feature.activity.main.section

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
import androidx.compose.material3.HorizontalDivider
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
internal fun ActivityLoadingSection(
    modifier: Modifier = Modifier,
    groupPlaceholderCount: Int = 10,
) {
    val shimmerBrush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterSm,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        ActivitySummarySkeletonRow(
            brush = shimmerBrush
        )

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(45.dp),
                shape = SainggikTheme.shapes.full,
                brush = shimmerBrush,
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
            ) {
                SainggikShimmerBox(
                    modifier = Modifier
                        .width(76.dp)
                        .height(32.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(108.dp)
                        .height(32.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(100.dp)
                        .height(32.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )
            }
        }

        repeat(groupPlaceholderCount) {
            ActivityTransactionGroupSkeleton(
                brush = shimmerBrush
            )
        }
    }
}

@Composable
private fun ActivitySummarySkeletonRow(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
    ) {
        repeat(2) {
            SainggikCard(
                modifier = Modifier
                    .weight(1f),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(
                    all = SainggikTheme.spacing.gutterLg,
                ),
            ) {
                SainggikShimmerBox(
                    modifier = Modifier
                        .width(84.dp)
                        .height(14.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )

                Spacer(
                    modifier = Modifier
                        .height(SainggikTheme.spacing.gutterSm),
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(116.dp)
                        .height(22.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )
            }
        }
    }
}

@Composable
private fun ActivityTransactionGroupSkeleton(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(136.dp)
                    .height(16.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .width(78.dp)
                    .height(16.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm),
        )

        SainggikCard(
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(
                all = 0.dp
            ),
        ) {
            repeat(2) { index ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = SainggikTheme.spacing.gutterLg,
                            vertical = 14.dp,
                        ),
                    horizontalArrangement = Arrangement.spacedBy(
                        space = SainggikTheme.spacing.gutterMd,
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SainggikShimmerBox(
                        modifier = Modifier
                            .size(44.dp),
                        shape = SainggikTheme.shapes.medium,
                        brush = brush,
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(128.dp)
                                .height(16.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = brush,
                        )

                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(156.dp)
                                .height(12.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = brush,
                        )
                    }

                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(76.dp)
                            .height(16.dp),
                        shape = SainggikTheme.shapes.small,
                        brush = brush,
                    )
                }

                if (index == 0) {
                    HorizontalDivider(
                        color = SainggikTheme.colors.outlineVariant,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ActivityLoadingSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
        ) {
            ActivityLoadingSection()
        }
    }
}
