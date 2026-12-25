package id.buaja.sainggik.feature.activity.main.component

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.CalendarMonth
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.AppHeader
import id.buaja.sainggik.core.ui.AppHeaderMode
import id.buaja.sainggik.feature.activity.main.contract.ActivityIntent
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import id.buaja.sainggik.feature.activity.main.contract.OnActivityIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_record
import sainggik.shared.generated.resources.label_filter_period
import sainggik.shared.generated.resources.title_activity

@Composable
internal fun ActivityTopBar(
    state: ActivityState,
    onIntent: OnActivityIntent,
    modifier: Modifier = Modifier,
) {
    val subtitle = when (state.uiState) {
        is ActivityState.UiState.Active -> {
            state.periodFilter.periodLabel.takeIf { it.isNotBlank() }
        }

        ActivityState.UiState.Loading,
        ActivityState.UiState.Empty,
        is ActivityState.UiState.Error -> {
            null
        }
    }

    val mode = when (state.uiState) {
        is ActivityState.UiState.Active -> {
            AppHeaderMode.IconWithAction(
                icon = SainggikIcon.CalendarMonth,
                iconContentDescription = stringResource(Res.string.label_filter_period),
                onIconClick = {
                    onIntent.invoke(ActivityIntent.OnPeriodFilterClick)
                },
                actionText = stringResource(Res.string.button_record),
                actionLeadingIcon = SainggikIcon.Add,
                onActionClick = {
                    onIntent.invoke(ActivityIntent.OnAddTransactionClick)
                },
            )
        }

        ActivityState.UiState.Loading,
        ActivityState.UiState.Empty,
        is ActivityState.UiState.Error -> {
            AppHeaderMode.None
        }
    }

    AppHeader(
        modifier = modifier.statusBarsPadding(),
        title = stringResource(Res.string.title_activity),
        subtitle = subtitle,
        mode = mode,
    )
}

@Preview(name = "ActivityTopBar - Empty")
@Composable
private fun ActivityTopBarEmptyPreview() {
    SainggikTheme {
        ActivityTopBar(
            state = ActivityState(
                uiState = ActivityState.UiState.Empty,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityTopBar - Active")
@Composable
private fun ActivityTopBarActivePreview() {
    SainggikTheme {
        ActivityTopBar(
            state = ActivityState(
                uiState = ActivityState.UiState.Active(),
                periodFilter = ActivityState.PeriodFilter(
                    periodLabel = "Desember 2026",
                    selectedPeriodId = ActivityState.PERIOD_CURRENT_MONTH,
                ),
            ),
            onIntent = {},
        )
    }
}
