package id.buaja.sainggik.feature.report

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.ui.CyclePickerBadgeStyle
import id.buaja.sainggik.core.ui.CyclePickerBottomSheet
import id.buaja.sainggik.core.ui.CyclePickerItem
import id.buaja.sainggik.core.utils.formatCompactAmount
import id.buaja.sainggik.core.utils.formatCompactRupiah
import id.buaja.sainggik.feature.report.contract.ReportIntent
import id.buaja.sainggik.feature.report.contract.ReportSideEffect
import id.buaja.sainggik.feature.report.contract.ReportState
import id.buaja.sainggik.feature.report.navigation.OnReportDestination
import id.buaja.sainggik.feature.report.navigation.ReportDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_report_select_cycle
import sainggik.shared.generated.resources.label_report_active_badge
import sainggik.shared.generated.resources.label_report_cycle_spent_ratio
import sainggik.shared.generated.resources.label_report_picker_over
import sainggik.shared.generated.resources.label_report_picker_saved
import sainggik.shared.generated.resources.title_report_select_cycle

@Composable
internal fun ReportRoute(
    onReportDestination: OnReportDestination,
    modifier: Modifier = Modifier,
    viewModel: ReportViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var showCyclePickerSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.onIntent(intent = ReportIntent.Init)
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            ReportSideEffect.ShowCyclePickerBottomSheet -> {
                showCyclePickerSheet = true
            }

            ReportSideEffect.NavigateToBudget -> {
                onReportDestination.invoke(ReportDestination.NavigateToBudget)
            }
        }
    }

    ReportScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    val contentState = state as? ReportState.Content
    if (showCyclePickerSheet && contentState != null) {
        val activeBadgeText = stringResource(Res.string.label_report_active_badge)
        val pickerItems = contentState.pickerCycles.map { cycle ->
            val badgeText = if (cycle.isOverLimit) {
                stringResource(
                    Res.string.label_report_picker_over,
                    formatCompactAmount(cycle.totalRemaining),
                )
            } else {
                stringResource(
                    Res.string.label_report_picker_saved,
                    formatCompactAmount(cycle.totalRemaining),
                )
            }

            CyclePickerItem(
                id = cycle.id,
                title = cycle.periodLabel,
                titleBadgeText = if (cycle.isActive) activeBadgeText else null,
                subtitle = stringResource(
                    Res.string.label_report_cycle_spent_ratio,
                    formatCompactRupiah(cycle.totalSpent),
                    formatCompactRupiah(cycle.totalLimit),
                ),
                badgeText = badgeText,
                badgeStyle = if (cycle.isOverLimit) {
                    CyclePickerBadgeStyle.NEGATIVE
                } else {
                    CyclePickerBadgeStyle.POSITIVE
                },
            )
        }

        CyclePickerBottomSheet(
            title = stringResource(Res.string.title_report_select_cycle),
            subtitle = stringResource(Res.string.desc_report_select_cycle),
            years = contentState.pickerYears,
            selectedYear = contentState.selectedPickerYear,
            items = pickerItems,
            selectedItemId = contentState.selectedCycleOption.id,
            onSelectYear = { year ->
                viewModel.onIntent(
                    intent = ReportIntent.OnSelectPickerYear(year = year),
                )
            },
            onSelectItem = { item ->
                showCyclePickerSheet = false
                viewModel.onIntent(
                    intent = ReportIntent.OnSelectCycle(cycleId = item.id),
                )
            },
            onDismiss = {
                showCyclePickerSheet = false
            },
        )
    }
}
