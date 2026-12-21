package id.buaja.sainggik.feature.budget.main.section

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
import id.buaja.sainggik.core.designsystem.components.SainggikCardDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikShimmerBox
import id.buaja.sainggik.core.designsystem.components.rememberShimmerBrush
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
internal fun BudgetLoadingSection(
    modifier: Modifier = Modifier,
    categoryPlaceholderCount: Int = 10,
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
        BudgetHeroSkeletonCard(
            brush = shimmerBrush,
        )

        BudgetFilterRowSkeleton(
            brush = shimmerBrush,
        )

        SainggikShimmerBox(
            modifier = Modifier
                .width(176.dp)
                .height(22.dp),
            shape = SainggikTheme.shapes.small,
            brush = shimmerBrush,
        )

        repeat(categoryPlaceholderCount) {
            BudgetCategorySkeletonCard(
                brush = shimmerBrush,
            )
        }
    }
}

@Composable
private fun BudgetHeroSkeletonCard(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = SainggikCardDefaults.ElevatedContentPadding,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(148.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .width(88.dp)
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
                .height(34.dp),
            shape = SainggikTheme.shapes.small,
            brush = brush,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        SainggikShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp),
            shape = SainggikTheme.shapes.full,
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
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            BudgetStatSkeletonBox(
                modifier = Modifier
                    .weight(1f),
                brush = brush,
            )

            BudgetStatSkeletonBox(
                modifier = Modifier
                    .weight(1f),
                brush = brush,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        HorizontalDivider(
            color = SainggikTheme.colors.outlineVariant.copy(alpha = 0.5f),
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(144.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .width(76.dp)
                    .height(14.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
        }
    }
}

@Composable
private fun BudgetStatSkeletonBox(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(
                shape = SainggikTheme.shapes.large
            )
            .background(
                color = SainggikTheme.colors.surfaceContainerLow,
                shape = SainggikTheme.shapes.large,
            )
            .padding(
                horizontal = 14.dp,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        SainggikShimmerBox(
            modifier = Modifier
                .width(76.dp)
                .height(12.dp),
            shape = SainggikTheme.shapes.small,
            brush = brush,
        )

        SainggikShimmerBox(
            modifier = Modifier
                .width(108.dp)
                .height(18.dp),
            shape = SainggikTheme.shapes.small,
            brush = brush,
        )
    }
}

@Composable
private fun BudgetFilterRowSkeleton(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SainggikShimmerBox(
            modifier = Modifier
                .width(72.dp)
                .height(34.dp),
            shape = SainggikTheme.shapes.full,
            brush = brush,
        )

        SainggikShimmerBox(
            modifier = Modifier
                .width(108.dp)
                .height(34.dp),
            shape = SainggikTheme.shapes.full,
            brush = brush,
        )

        SainggikShimmerBox(
            modifier = Modifier
                .width(68.dp)
                .height(34.dp),
            shape = SainggikTheme.shapes.full,
            brush = brush,
        )
    }
}

@Composable
private fun BudgetCategorySkeletonCard(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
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
                        .width(136.dp)
                        .height(16.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(96.dp)
                        .height(12.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )
            }

            SainggikShimmerBox(
                modifier = Modifier
                    .width(46.dp)
                    .height(24.dp),
                shape = SainggikTheme.shapes.full,
                brush = brush,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        SainggikShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp),
            shape = SainggikTheme.shapes.full,
            brush = brush,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(114.dp)
                    .height(12.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )

            SainggikShimmerBox(
                modifier = Modifier
                    .width(102.dp)
                    .height(12.dp),
                shape = SainggikTheme.shapes.small,
                brush = brush,
            )
        }
    }
}

@Preview
@Composable
private fun BudgetLoadingSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetLoadingSection()
        }
    }
}
