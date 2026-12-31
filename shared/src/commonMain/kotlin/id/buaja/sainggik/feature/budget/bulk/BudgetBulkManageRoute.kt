package id.buaja.sainggik.feature.budget.bulk

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.ui.DateRangeBottomSheet
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageIntent
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageSideEffect
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.budget.navigation.BudgetBulkManageDestination
import id.buaja.sainggik.feature.budget.navigation.OnBudgetBulkManageDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_add_category
import sainggik.shared.generated.resources.button_later
import sainggik.shared.generated.resources.button_understand
import sainggik.shared.generated.resources.desc_empty_budget_category
import sainggik.shared.generated.resources.desc_error_load_budget
import sainggik.shared.generated.resources.desc_error_load_categories
import sainggik.shared.generated.resources.desc_error_save_budgets
import sainggik.shared.generated.resources.title_empty_budget_category
import sainggik.shared.generated.resources.title_error_load_budget
import sainggik.shared.generated.resources.title_error_load_categories
import sainggik.shared.generated.resources.title_error_save_budget

@Composable
internal fun BudgetBulkManageRoute(
    onDestination: OnBudgetBulkManageDestination,
    modifier: Modifier = Modifier,
    viewModel: BudgetBulkManageViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var datePickerField by remember { mutableStateOf<DateRangeField?>(null) }
    var showEmptyCategorySheet by remember { mutableStateOf(false) }
    var errorSheetType by remember { mutableStateOf<ErrorType?>(null) }

    LaunchedEffect(Unit) {
        viewModel.onIntent(BudgetBulkManageIntent.Init)
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            BudgetBulkManageSideEffect.NavigateBack -> {
                onDestination.invoke(BudgetBulkManageDestination.NavigateBack)
            }

            BudgetBulkManageSideEffect.NavigateToAddCategory -> {
                onDestination.invoke(BudgetBulkManageDestination.NavigateToAddCategory)
            }

            is BudgetBulkManageSideEffect.NavigateToRecordIncome -> {
                onDestination.invoke(
                    BudgetBulkManageDestination.NavigateToRecordIncome(
                        initialDateRaw = sideEffect.initialDateRaw,
                    ),
                )
            }

            is BudgetBulkManageSideEffect.ShowDateRangeBottomSheet -> {
                datePickerField = sideEffect.initialField
            }

            BudgetBulkManageSideEffect.ShowEmptyCategoryBottomSheet -> {
                showEmptyCategorySheet = true
            }

            is BudgetBulkManageSideEffect.ShowErrorBottomSheet -> {
                errorSheetType = sideEffect.type
            }
        }
    }

    BudgetBulkManageScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    datePickerField?.let { activeField ->
        DateRangeBottomSheet(
            initialStartDateRaw = state.startDateRaw,
            initialEndDateRaw = state.endDateRaw,
            initialActiveField = activeField,
            onDismiss = {
                datePickerField = null
            },
            onApply = { startDateRaw, endDateRaw ->
                datePickerField = null
                viewModel.onIntent(
                    BudgetBulkManageIntent.OnDateRangeApplied(
                        startDateRaw = startDateRaw,
                        endDateRaw = endDateRaw,
                    ),
                )
            },
        )
    }

    if (showEmptyCategorySheet) {
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Warning,
            title = stringResource(Res.string.title_empty_budget_category),
            description = stringResource(Res.string.desc_empty_budget_category),
            primaryButtonText = stringResource(Res.string.button_add_category),
            primaryButtonLeadingIcon = SainggikIcon.Add,
            onPrimaryClick = {
                showEmptyCategorySheet = false
                viewModel.onIntent(BudgetBulkManageIntent.OnAddCategoryClick)
            },
            secondaryButtonText = stringResource(Res.string.button_later),
            onDismiss = {
                showEmptyCategorySheet = false
                viewModel.onIntent(BudgetBulkManageIntent.OnBackClick)
            },
        )
    }

    errorSheetType?.let { type ->
        val title = when (type) {
            ErrorType.LOAD_CATEGORIES -> stringResource(Res.string.title_error_load_categories)
            ErrorType.LOAD_BUDGET -> stringResource(Res.string.title_error_load_budget)
            ErrorType.SAVE_BUDGETS -> stringResource(Res.string.title_error_save_budget)
        }
        val description = when (type) {
            ErrorType.LOAD_CATEGORIES -> stringResource(Res.string.desc_error_load_categories)
            ErrorType.LOAD_BUDGET -> stringResource(Res.string.desc_error_load_budget)
            ErrorType.SAVE_BUDGETS -> stringResource(Res.string.desc_error_save_budgets)
        }

        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            title = title,
            description = description,
            primaryButtonText = stringResource(Res.string.button_understand),
            onPrimaryClick = { errorSheetType = null },
            onDismiss = { errorSheetType = null },
        )
    }
}
