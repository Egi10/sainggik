package id.buaja.sainggik.feature.report.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.ExpandMore
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.feature.report.contract.OnReportIntent
import id.buaja.sainggik.feature.report.contract.ReportIntent
import id.buaja.sainggik.feature.report.contract.ReportState
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.app_icon
import sainggik.shared.generated.resources.title_report

@Composable
internal fun ReportTopBar(
    state: ReportState,
    onIntent: OnReportIntent,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .statusBarsPadding()
            .fillMaxWidth()
            .padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(shape = SainggikTheme.shapes.large)
                    .background(
                        color = SainggikTheme.colors.surfaceContainerLowest,
                        shape = SainggikTheme.shapes.large,
                    )
                    .border(
                        width = 1.dp,
                        color = SainggikTheme.colors.outlineVariant,
                        shape = SainggikTheme.shapes.large,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    modifier = Modifier.size(26.dp),
                    painter = painterResource(Res.drawable.app_icon),
                    contentDescription = null,
                )
            }

            Text(
                text = stringResource(Res.string.title_report),
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        if (state is ReportState.Content) {
            CycleDropdownPill(
                periodLabel = state.selectedCycleOption.periodLabel,
                onClick = {
                    onIntent.invoke(ReportIntent.OnOpenCyclePickerClick)
                },
            )
        }
    }
}

@Composable
private fun CycleDropdownPill(
    periodLabel: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(shape = SainggikTheme.shapes.full)
            .background(
                color = SainggikTheme.colors.surfaceContainerLowest,
                shape = SainggikTheme.shapes.full,
            )
            .border(
                width = 1.dp,
                color = SainggikTheme.colors.outlineVariant,
                shape = SainggikTheme.shapes.full,
            )
            .rippleClickable(
                onClick = onClick,
                role = Role.Button,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterMd,
                vertical = SainggikTheme.spacing.gutterSm,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = 6.dp,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            modifier = Modifier.size(16.dp),
            imageVector = SainggikIcon.Calendar,
            contentDescription = null,
            tint = SainggikTheme.colors.primary,
        )

        Text(
            text = periodLabel,
            style = SainggikTheme.typography.labelMedium,
            color = SainggikTheme.colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Icon(
            modifier = Modifier.size(16.dp),
            imageVector = SainggikIcon.ExpandMore,
            contentDescription = null,
            tint = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@Preview
@Composable
private fun ReportTopBarPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier.background(SainggikTheme.colors.background),
        ) {
            ReportTopBar(
                state = ReportState.Empty,
                onIntent = {},
            )

            ReportTopBar(
                state = ReportState.Content(
                    cycles = listOf(
                        ReportState.Content.CycleOption(
                            periodLabel = "25 Nov – 26 Des 2026",
                            shortMonthLabel = "Nov–Des",
                            rawStartDate = "2026-11-25",
                            rawEndDate = "2026-12-26",
                            year = 2026,
                            totalSpent = 5_850_000.0,
                            totalLimit = 6_000_000.0,
                            totalRemaining = 150_000.0,
                            isActive = true,
                        ),
                    ),
                    detail = ReportState.Content.CycleDetail(
                        periodLabel = "25 Nov – 26 Des 2026",
                        rawStartDate = "2026-11-25",
                        rawEndDate = "2026-12-26",
                        year = 2026,
                        isActive = true,
                        totalSpent = 5_850_000.0,
                        totalLimit = 6_000_000.0,
                        totalRemaining = 150_000.0,
                        usedPercentage = 97,
                        totalIncome = 9_500_000.0,
                        previousCycleSpentDelta = -510_000.0,
                        insights = emptyList(),
                        categories = emptyList(),
                        weeklyTrends = emptyList(),
                        averageDailySpending = 195_000.0,
                        peakSpendingDay = null,
                    ),
                ),
                onIntent = {},
            )
        }
    }
}
