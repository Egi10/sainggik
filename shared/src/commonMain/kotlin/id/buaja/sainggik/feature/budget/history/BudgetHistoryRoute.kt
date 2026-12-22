package id.buaja.sainggik.feature.budget.history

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
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCompactRupiah
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryIntent
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistorySideEffect
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import id.buaja.sainggik.feature.budget.navigation.BudgetHistoryDestination
import id.buaja.sainggik.feature.budget.navigation.OnBudgetHistoryDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_history_cycle_spent_ratio
import sainggik.shared.generated.resources.label_budget_history_exceeded_badge
import sainggik.shared.generated.resources.label_budget_history_saved_badge
import sainggik.shared.generated.resources.title_budget_history_select_cycle
import kotlin.math.roundToLong

@Composable
internal fun BudgetHistoryRoute(
    onBudgetHistoryDestination: OnBudgetHistoryDestination,
    modifier: Modifier = Modifier,
    viewModel: BudgetHistoryViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var showCyclePickerSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.onIntent(
            intent = BudgetHistoryIntent.Init,
        )
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            BudgetHistorySideEffect.NavigateBack -> {
                onBudgetHistoryDestination.invoke(BudgetHistoryDestination.NavigateBack)
            }

            BudgetHistorySideEffect.ShowCyclePickerBottomSheet -> {
                showCyclePickerSheet = true
            }
        }
    }

    BudgetHistoryScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    val contentState = state as? BudgetHistoryState.Content
    if (showCyclePickerSheet && (contentState != null)) {
        val pickerItems = contentState.pickerCycles.map { cycle ->
            val badgeText = if (cycle.isOverLimit) {
                stringResource(
                    Res.string.label_budget_history_exceeded_badge,
                    formatCompactRupiah(cycle.totalRemaining),
                )
            } else {
                stringResource(
                    Res.string.label_budget_history_saved_badge,
                    formatCompactRupiah(cycle.totalRemaining),
                )
            }

            CyclePickerItem(
                id = cycle.id,
                title = cycle.periodLabel,
                subtitle = stringResource(
                    Res.string.label_budget_history_cycle_spent_ratio,
                    formatCurrency(
                        amount = cycle.totalSpent.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                    formatCurrency(
                        amount = cycle.totalLimit.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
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
            title = stringResource(Res.string.title_budget_history_select_cycle),
            years = contentState.pickerYears,
            selectedYear = contentState.selectedPickerYear,
            items = pickerItems,
            selectedItemId = contentState.selectedCycleOption.id,
            onSelectYear = { year ->
                viewModel.onIntent(
                    intent = BudgetHistoryIntent.OnSelectPickerYear(year = year),
                )
            },
            onSelectItem = { item ->
                showCyclePickerSheet = false
                viewModel.onIntent(
                    intent = BudgetHistoryIntent.OnSelectCycle(cycleId = item.id),
                )
            },
            onDismiss = {
                showCyclePickerSheet = false
            },
        )
    }
}
