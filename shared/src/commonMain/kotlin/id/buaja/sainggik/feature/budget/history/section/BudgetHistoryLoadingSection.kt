package id.buaja.sainggik.feature.budget.history.section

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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikShimmerBox
import id.buaja.sainggik.core.designsystem.components.rememberShimmerBrush
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
internal fun BudgetHistoryLoadingSection(
    modifier: Modifier = Modifier,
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
        SainggikCard(
            shape = SainggikTheme.shapes.full,
            contentPadding = PaddingValues(
                all = SainggikTheme.spacing.gutterSm
            ),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SainggikShimmerBox(
                    modifier = Modifier
                        .size(36.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(168.dp)
                        .height(18.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = shimmerBrush,
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .size(36.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = shimmerBrush,
                )
            }
        }

        SummarySkeletonCard(
            brush = shimmerBrush
        )

        ComparisonSkeletonCard(
            brush = shimmerBrush
        )

        AllocationSkeletonSection(
            brush = shimmerBrush
        )
    }
}

@Composable
private fun SummarySkeletonCard(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.pageMargin
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(156.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .width(96.dp)
                    .height(24.dp),
                shape = SainggikTheme.shapes.full,
                brush = brush,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        SainggikShimmerBox(
            modifier = Modifier
                .width(196.dp)
                .height(32.dp),
            shape = SainggikTheme.shapes.small,
            brush = brush,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd
            ),
        ) {
            repeat(2) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape = SainggikTheme.shapes.large)
                        .background(
                            color = SainggikTheme.colors.surfaceContainerLow,
                            shape = SainggikTheme.shapes.large,
                        )
                        .padding(
                            horizontal = 14.dp,
                            vertical = SainggikTheme.spacing.gutterMd,
                        ),
                    verticalArrangement = Arrangement.spacedBy(
                        space = SainggikTheme.spacing.gutterSm
                    ),
                ) {
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(88.dp)
                            .height(12.dp),
                        shape = SainggikTheme.shapes.small,
                        brush = brush,
                    )

                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(104.dp)
                            .height(16.dp),
                        shape = SainggikTheme.shapes.small,
                        brush = brush,
                    )
                }
            }
        }
    }
}

@Composable
private fun ComparisonSkeletonCard(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.pageMargin
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterXs
                ),
            ) {
                SainggikShimmerBox(
                    modifier = Modifier
                        .width(152.dp)
                        .height(20.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(128.dp)
                        .height(12.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )
            }

            SainggikShimmerBox(
                modifier = Modifier
                    .width(104.dp)
                    .height(26.dp),
                shape = SainggikTheme.shapes.full,
                brush = brush,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        SainggikShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(128.dp),
            shape = SainggikTheme.shapes.large,
            brush = brush,
        )
    }
}

@Composable
private fun AllocationSkeletonSection(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(156.dp)
                    .height(18.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .width(68.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
        }

        SainggikCard(
            contentPadding = PaddingValues(0.dp),
        ) {
            repeat(4) { index ->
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
                        modifier = Modifier
                            .size(40.dp),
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
                                .width(124.dp)
                                .height(14.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = brush,
                        )

                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(148.dp)
                                .height(12.dp),
                            shape = SainggikTheme.shapes.small,
                            brush = brush,
                        )
                    }

                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(84.dp)
                            .height(16.dp),
                        shape = SainggikTheme.shapes.small,
                        brush = brush,
                    )
                }

                if (index < 3) {
                    HorizontalDivider(
                        color = SainggikTheme.colors.outlineVariant.copy(alpha = 0.5f),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun BudgetHistoryLoadingSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetHistoryLoadingSection()
        }
    }
}
