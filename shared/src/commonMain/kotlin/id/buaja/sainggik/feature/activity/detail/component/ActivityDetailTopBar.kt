package id.buaja.sainggik.feature.activity.detail.component

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Share
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import id.buaja.sainggik.feature.activity.detail.contract.OnActivityDetailIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_back
import sainggik.shared.generated.resources.label_share
import sainggik.shared.generated.resources.title_transaction_detail

@Composable
internal fun ActivityDetailTopBar(
    state: ActivityDetailState,
    onIntent: OnActivityDetailIntent,
    modifier: Modifier = Modifier,
) {
    val isLoaded = state.uiState is ActivityDetailState.UiState.Loaded

    SainggikTopBar(
        modifier = modifier
            .statusBarsPadding(),
        title = stringResource(Res.string.title_transaction_detail),
        mode = if (isLoaded) {
            SainggikTopBarMode.BACK_WITH_ICON
        } else {
            SainggikTopBarMode.BACK
        },
        navigationContentDescription = stringResource(Res.string.label_back),
        onNavigationClick = {
            onIntent.invoke(ActivityDetailIntent.OnBackClick)
        },
        actionIcon = if (isLoaded) {
            SainggikIcon.Share
        } else {
            null
        },
        actionContentDescription = stringResource(Res.string.label_share),
        onActionClick = {
            onIntent.invoke(ActivityDetailIntent.OnShareClick)
        },
    )
}

@Preview(name = "ActivityDetailTopBar - Loaded")
@Composable
private fun ActivityDetailTopBarLoadedPreview() {
    SainggikTheme {
        ActivityDetailTopBar(
            state = ActivityDetailState(
                transactionId = 1L,
                uiState = ActivityDetailState.UiState.Loaded(
                    id = 1L,
                    type = TypeCategory.EXPENSE,
                    amount = 28_000.0,
                    title = "Kopi Kenangan",
                    dateTimeLabel = "18 Des 2026 · 09:42",
                    categoryName = "Makanan & Minuman",
                    categoryIconResourceName = "ic_food",
                    transactionDateLabel = "18 Des 2026",
                    note = "Kopi Susu Gula Aren",
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityDetailTopBar - Loading")
@Composable
private fun ActivityDetailTopBarLoadingPreview() {
    SainggikTheme {
        ActivityDetailTopBar(
            state = ActivityDetailState(
                uiState = ActivityDetailState.UiState.Loading,
            ),
            onIntent = {},
        )
    }
}
