package id.buaja.sainggik.feature.activity.detail.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
internal fun ActivityDetailLoadingSection(
    modifier: Modifier = Modifier,
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterSm,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        SainggikCard(
            modifier = Modifier
                .fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = SainggikTheme.spacing.section,
            ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SainggikShimmerBox(
                    modifier = Modifier.size(56.dp),
                    shape = SainggikTheme.shapes.large,
                    brush = brush,
                )

                Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(96.dp)
                        .height(24.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = brush,
                )

                Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(180.dp)
                        .height(32.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )

                Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(140.dp)
                        .height(20.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )

                Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXs))

                SainggikShimmerBox(
                    modifier = Modifier
                        .width(120.dp)
                        .height(14.dp),
                    shape = SainggikTheme.shapes.small,
                    brush = brush,
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(120.dp)
                    .height(16.dp),
                brush = brush,
            )

            SainggikCard(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(0.dp),
            ) {
                repeat(3) { index ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = SainggikTheme.spacing.gutterLg,
                                vertical = SainggikTheme.spacing.gutterMd,
                            ),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(100.dp)
                                .height(16.dp),
                            brush = brush,
                        )
                        SainggikShimmerBox(
                            modifier = Modifier
                                .width(120.dp)
                                .height(16.dp),
                            brush = brush,
                        )
                    }
                    if (index < 2) {
                        HorizontalDivider(
                            color = SainggikTheme.colors.outlineVariant,
                        )
                    }
                }
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
        ) {
            SainggikShimmerBox(
                modifier = Modifier
                    .width(140.dp)
                    .height(16.dp),
                brush = brush,
            )

            SainggikCard(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = SainggikTheme.shapes.extraLarge,
                contentPadding = PaddingValues(
                    all = SainggikTheme.spacing.gutterLg,
                ),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(160.dp)
                            .height(16.dp),
                        brush = brush,
                    )
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(72.dp)
                            .height(16.dp),
                        brush = brush,
                    )
                }

                Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

                SainggikShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    shape = SainggikTheme.shapes.full,
                    brush = brush,
                )

                Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm + 2.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(110.dp)
                            .height(14.dp),
                        brush = brush,
                    )
                    SainggikShimmerBox(
                        modifier = Modifier
                            .width(100.dp)
                            .height(14.dp),
                        brush = brush,
                    )
                }
            }
        }
    }
}

@Preview(name = "ActivityDetailLoadingSection")
@Composable
private fun ActivityDetailLoadingSectionPreview() {
    SainggikTheme {
        ActivityDetailLoadingSection(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
        )
    }
}
