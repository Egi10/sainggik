package id.buaja.sainggik.feature.report.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Analytics
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Lightbulb
import id.buaja.sainggik.core.designsystem.icon.collection.Savings
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.EmptyState
import id.buaja.sainggik.core.ui.EmptyStateGuideItem
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_setup_first_budget
import sainggik.shared.generated.resources.desc_report_empty
import sainggik.shared.generated.resources.desc_report_guide_insights
import sainggik.shared.generated.resources.desc_report_guide_realization
import sainggik.shared.generated.resources.desc_report_guide_weekly
import sainggik.shared.generated.resources.title_report_empty
import sainggik.shared.generated.resources.title_report_empty_guide
import sainggik.shared.generated.resources.title_report_guide_insights
import sainggik.shared.generated.resources.title_report_guide_realization
import sainggik.shared.generated.resources.title_report_guide_weekly

@Composable
internal fun ReportEmptySection(
    onSetupBudgetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyState(
        modifier = modifier,
        icon = SainggikIcon.Analytics,
        title = stringResource(Res.string.title_report_empty),
        description = stringResource(Res.string.desc_report_empty),
        actionButtonText = stringResource(Res.string.button_setup_first_budget),
        actionLeadingIcon = SainggikIcon.Budget,
        onActionClick = onSetupBudgetClick,
        guideTitle = stringResource(Res.string.title_report_empty_guide),
        guideItems = listOf(
            EmptyStateGuideItem(
                icon = SainggikIcon.Savings,
                title = stringResource(Res.string.title_report_guide_realization),
                description = stringResource(Res.string.desc_report_guide_realization),
            ),
            EmptyStateGuideItem(
                icon = SainggikIcon.Lightbulb,
                title = stringResource(Res.string.title_report_guide_insights),
                description = stringResource(Res.string.desc_report_guide_insights),
            ),
            EmptyStateGuideItem(
                icon = SainggikIcon.Analytics,
                title = stringResource(Res.string.title_report_guide_weekly),
                description = stringResource(Res.string.desc_report_guide_weekly),
            ),
        ),
    )
}

@Preview
@Composable
private fun ReportEmptySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            ReportEmptySection(
                onSetupBudgetClick = {},
            )
        }
    }
}
