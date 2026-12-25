package id.buaja.sainggik.feature.activity.main.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Analytics
import id.buaja.sainggik.core.designsystem.icon.collection.FilterList
import id.buaja.sainggik.core.designsystem.icon.collection.ReceiptLong
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.EmptyState
import id.buaja.sainggik.core.ui.EmptyStateGuideItem
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_record_transaction
import sainggik.shared.generated.resources.desc_activity_empty
import sainggik.shared.generated.resources.desc_activity_guide_cashflow
import sainggik.shared.generated.resources.desc_activity_guide_filter
import sainggik.shared.generated.resources.title_activity_empty
import sainggik.shared.generated.resources.title_activity_empty_guide
import sainggik.shared.generated.resources.title_activity_guide_cashflow
import sainggik.shared.generated.resources.title_activity_guide_filter

@Composable
internal fun ActivityEmptySection(
    onAddTransactionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyState(
        modifier = modifier,
        icon = SainggikIcon.ReceiptLong,
        title = stringResource(Res.string.title_activity_empty),
        description = stringResource(Res.string.desc_activity_empty),
        actionButtonText = stringResource(Res.string.button_record_transaction),
        onActionClick = onAddTransactionClick,
        guideTitle = stringResource(Res.string.title_activity_empty_guide),
        guideItems = listOf(
            EmptyStateGuideItem(
                icon = SainggikIcon.FilterList,
                title = stringResource(Res.string.title_activity_guide_filter),
                description = stringResource(Res.string.desc_activity_guide_filter),
            ),
            EmptyStateGuideItem(
                icon = SainggikIcon.Analytics,
                title = stringResource(Res.string.title_activity_guide_cashflow),
                description = stringResource(Res.string.desc_activity_guide_cashflow),
            ),
        ),
    )
}

@Preview
@Composable
private fun ActivityEmptySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
        ) {
            ActivityEmptySection(
                onAddTransactionClick = {},
            )
        }
    }
}
