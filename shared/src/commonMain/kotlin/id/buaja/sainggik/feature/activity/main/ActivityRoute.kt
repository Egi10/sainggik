package id.buaja.sainggik.feature.activity.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.ui.DateRangeBottomSheet
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.feature.activity.main.component.ActivityPeriodFilterBottomSheet
import id.buaja.sainggik.feature.activity.main.contract.ActivityIntent
import id.buaja.sainggik.feature.activity.main.contract.ActivitySideEffect
import id.buaja.sainggik.feature.activity.main.contract.ActivityState
import id.buaja.sainggik.feature.activity.navigation.ActivityDestination
import id.buaja.sainggik.feature.activity.navigation.OnActivityDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_select_activity_date_range
import sainggik.shared.generated.resources.label_from
import sainggik.shared.generated.resources.label_to
import sainggik.shared.generated.resources.title_select_date_range

@Composable
internal fun ActivityRoute(
    onActivityDestination: OnActivityDestination,
    modifier: Modifier = Modifier,
    viewModel: ActivityViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var showPeriodFilterSheet by remember { mutableStateOf(false) }
    var dateRangePickerField by remember { mutableStateOf<DateRangeField?>(null) }

    LaunchedEffect(Unit) {
        viewModel.onIntent(
            intent = ActivityIntent.Init(),
        )
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            ActivitySideEffect.NavigateToAddTransaction -> {
                onActivityDestination.invoke(ActivityDestination.NavigateToAddTransaction)
            }

            is ActivitySideEffect.NavigateToTransactionDetail -> {
                onActivityDestination.invoke(
                    ActivityDestination.NavigateToTransactionDetail(
                        transactionId = sideEffect.transactionId,
                    ),
                )
            }

            ActivitySideEffect.ShowPeriodFilterSheet -> {
                showPeriodFilterSheet = true
            }
        }
    }

    ActivityScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    val isPeriodFilterAvailable = state.uiState is ActivityState.UiState.Active
    if (showPeriodFilterSheet && isPeriodFilterAvailable) {
        ActivityPeriodFilterBottomSheet(
            periodOptions = state.periodFilter.periodOptions,
            selectedPeriodId = state.periodFilter.selectedPeriodId,
            customStartDateLabel = state.periodFilter.customStartDateLabel,
            customEndDateLabel = state.periodFilter.customEndDateLabel,
            onSelectPeriod = { periodId ->
                showPeriodFilterSheet = false
                viewModel.onIntent(
                    intent = ActivityIntent.OnSelectPeriodOption(periodId = periodId),
                )
            },
            onCustomStartDateClick = {
                showPeriodFilterSheet = false
                dateRangePickerField = DateRangeField.START
            },
            onCustomEndDateClick = {
                showPeriodFilterSheet = false
                dateRangePickerField = DateRangeField.END
            },
            onApplyCustomRangeClick = {
                showPeriodFilterSheet = false
                viewModel.onIntent(
                    intent = ActivityIntent.OnApplyCustomDateRange,
                )
            },
            onDismiss = {
                showPeriodFilterSheet = false
            },
        )
    }

    if (isPeriodFilterAvailable) {
        dateRangePickerField?.let { activeField ->
            DateRangeBottomSheet(
                initialStartDateRaw = state.periodFilter.customStartDateRaw,
                initialEndDateRaw = state.periodFilter.customEndDateRaw,
                initialActiveField = activeField,
                title = stringResource(Res.string.title_select_date_range),
                subtitle = stringResource(Res.string.desc_select_activity_date_range),
                startLabel = stringResource(Res.string.label_from),
                endLabel = stringResource(Res.string.label_to),
                onDismiss = {
                    dateRangePickerField = null
                    showPeriodFilterSheet = true
                },
                onApply = { startDateRaw, endDateRaw ->
                    dateRangePickerField = null
                    viewModel.onIntent(
                        intent = ActivityIntent.OnCustomDateRangeSelected(
                            startDateRaw = startDateRaw,
                            endDateRaw = endDateRaw,
                        ),
                    )
                    showPeriodFilterSheet = true
                },
            )
        }
    }
}
