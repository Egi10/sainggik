package id.buaja.sainggik.feature.budget.manage

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.ui.DateRangeBottomSheet
import id.buaja.sainggik.core.ui.DateRangeField
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageIntent
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageSideEffect
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.budget.navigation.BudgetManageDestination
import id.buaja.sainggik.feature.budget.navigation.OnBudgetManageDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_add_category
import sainggik.shared.generated.resources.button_cancel
import sainggik.shared.generated.resources.button_delete_budget
import sainggik.shared.generated.resources.button_later
import sainggik.shared.generated.resources.button_understand
import sainggik.shared.generated.resources.desc_delete_budget_confirm
import sainggik.shared.generated.resources.desc_empty_budget_category
import sainggik.shared.generated.resources.desc_error_delete_budget
import sainggik.shared.generated.resources.desc_error_load_budget
import sainggik.shared.generated.resources.desc_error_load_categories
import sainggik.shared.generated.resources.desc_error_save_budget
import sainggik.shared.generated.resources.desc_error_update_budget
import sainggik.shared.generated.resources.title_delete_budget_confirm
import sainggik.shared.generated.resources.title_empty_budget_category
import sainggik.shared.generated.resources.title_error_delete_budget
import sainggik.shared.generated.resources.title_error_load_budget
import sainggik.shared.generated.resources.title_error_load_categories
import sainggik.shared.generated.resources.title_error_save_budget
import sainggik.shared.generated.resources.title_error_update_budget

@Composable
internal fun BudgetManageRoute(
    budgetId: Long?,
    onBudgetManageDestination: OnBudgetManageDestination,
    modifier: Modifier = Modifier,
    viewModel: BudgetManageViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var datePickerField by remember { mutableStateOf<DateRangeField?>(null) }
    var showEmptyCategorySheet by remember { mutableStateOf(false) }
    var deleteBudgetSheet by remember {
        mutableStateOf<BudgetManageSideEffect.ShowDeleteBudgetConfirmationBottomSheet?>(null)
    }
    var errorSheetType by remember { mutableStateOf<ErrorType?>(null) }

    LaunchedEffect(budgetId) {
        viewModel.onIntent(
            intent = BudgetManageIntent.Init(budgetId = budgetId),
        )
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            BudgetManageSideEffect.NavigateBack -> {
                onBudgetManageDestination.invoke(BudgetManageDestination.NavigateBack)
            }

            BudgetManageSideEffect.NavigateToAddCategory -> {
                onBudgetManageDestination.invoke(BudgetManageDestination.NavigateToAddCategory)
            }

            is BudgetManageSideEffect.NavigateToRecordIncome -> {
                onBudgetManageDestination.invoke(
                    BudgetManageDestination.NavigateToRecordIncome(
                        initialDateRaw = sideEffect.initialDateRaw,
                    ),
                )
            }

            is BudgetManageSideEffect.ShowDateRangeBottomSheet -> {
                datePickerField = sideEffect.initialField
            }

            BudgetManageSideEffect.ShowEmptyCategoryBottomSheet -> {
                showEmptyCategorySheet = true
            }

            is BudgetManageSideEffect.ShowDeleteBudgetConfirmationBottomSheet -> {
                deleteBudgetSheet = sideEffect
            }

            is BudgetManageSideEffect.ShowErrorBottomSheet -> {
                errorSheetType = sideEffect.type
            }
        }
    }

    BudgetManageScreen(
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
                    intent = BudgetManageIntent.OnDateRangeApplied(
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
                viewModel.onIntent(intent = BudgetManageIntent.OnAddCategoryClick)
            },
            secondaryButtonText = stringResource(Res.string.button_later),
            onDismiss = {
                showEmptyCategorySheet = false
                viewModel.onIntent(intent = BudgetManageIntent.OnBackClick)
            },
        )
    }

    deleteBudgetSheet?.let { deleteInfo ->
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            icon = SainggikIcon.Delete,
            title = stringResource(Res.string.title_delete_budget_confirm),
            description = stringResource(
                Res.string.desc_delete_budget_confirm,
                deleteInfo.categoryName,
                deleteInfo.startDateLabel,
                deleteInfo.endDateLabel,
            ),
            primaryButtonText = stringResource(Res.string.button_delete_budget),
            primaryButtonColors = SainggikButtonDefaults.destructiveColors(),
            onPrimaryClick = {
                deleteBudgetSheet = null
                viewModel.onIntent(intent = BudgetManageIntent.OnConfirmDeleteBudget)
            },
            secondaryButtonText = stringResource(Res.string.button_cancel),
            onDismiss = {
                deleteBudgetSheet = null
            },
        )
    }

    errorSheetType?.let { type ->
        val title = when (type) {
            ErrorType.LOAD_CATEGORIES -> stringResource(Res.string.title_error_load_categories)
            ErrorType.LOAD_BUDGET -> stringResource(Res.string.title_error_load_budget)
            ErrorType.SAVE_BUDGET -> stringResource(Res.string.title_error_save_budget)
            ErrorType.UPDATE_BUDGET -> stringResource(Res.string.title_error_update_budget)
            ErrorType.DELETE_BUDGET -> stringResource(Res.string.title_error_delete_budget)
        }
        val description = when (type) {
            ErrorType.LOAD_CATEGORIES -> stringResource(Res.string.desc_error_load_categories)
            ErrorType.LOAD_BUDGET -> stringResource(Res.string.desc_error_load_budget)
            ErrorType.SAVE_BUDGET -> stringResource(Res.string.desc_error_save_budget)
            ErrorType.UPDATE_BUDGET -> stringResource(Res.string.desc_error_update_budget)
            ErrorType.DELETE_BUDGET -> stringResource(Res.string.desc_error_delete_budget)
        }

        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            title = title,
            description = description,
            primaryButtonText = stringResource(Res.string.button_understand),
            onPrimaryClick = {
                errorSheetType = null
            },
            onDismiss = {
                errorSheetType = null
            },
        )
    }
}
