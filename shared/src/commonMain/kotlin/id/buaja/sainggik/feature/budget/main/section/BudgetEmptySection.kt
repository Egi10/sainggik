package id.buaja.sainggik.feature.budget.main.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.icon.collection.DateRange
import id.buaja.sainggik.core.designsystem.icon.collection.NotificationsActive
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.EmptyState
import id.buaja.sainggik.core.ui.EmptyStateGuideItem
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_start_set_budget
import sainggik.shared.generated.resources.desc_budget_empty
import sainggik.shared.generated.resources.desc_budget_step_auto_alert
import sainggik.shared.generated.resources.desc_budget_step_category_limit
import sainggik.shared.generated.resources.desc_budget_step_payday_cycle
import sainggik.shared.generated.resources.title_budget_empty
import sainggik.shared.generated.resources.title_budget_how_it_works
import sainggik.shared.generated.resources.title_budget_step_auto_alert
import sainggik.shared.generated.resources.title_budget_step_category_limit
import sainggik.shared.generated.resources.title_budget_step_payday_cycle

@Composable
internal fun BudgetEmptySection(
    onAddBudgetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyState(
        modifier = modifier,
        icon = SainggikIcon.Budget,
        title = stringResource(Res.string.title_budget_empty),
        description = stringResource(Res.string.desc_budget_empty),
        actionButtonText = stringResource(Res.string.button_start_set_budget),
        onActionClick = onAddBudgetClick,
        guideTitle = stringResource(Res.string.title_budget_how_it_works),
        guideItems = listOf(
            EmptyStateGuideItem(
                icon = SainggikIcon.Category,
                title = stringResource(Res.string.title_budget_step_category_limit),
                description = stringResource(Res.string.desc_budget_step_category_limit),
            ),
            EmptyStateGuideItem(
                icon = SainggikIcon.DateRange,
                title = stringResource(Res.string.title_budget_step_payday_cycle),
                description = stringResource(Res.string.desc_budget_step_payday_cycle),
            ),
            EmptyStateGuideItem(
                icon = SainggikIcon.NotificationsActive,
                title = stringResource(Res.string.title_budget_step_auto_alert),
                description = stringResource(Res.string.desc_budget_step_auto_alert),
            ),
        ),
    )
}

@Preview
@Composable
private fun BudgetEmptySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetEmptySection(
                onAddBudgetClick = {},
            )
        }
    }
}
