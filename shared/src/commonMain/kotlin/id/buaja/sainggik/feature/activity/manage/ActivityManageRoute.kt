package id.buaja.sainggik.feature.activity.manage

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.ui.DatePickerBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageSideEffect
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.activity.navigation.ActivityManageDestination
import id.buaja.sainggik.feature.activity.navigation.OnActivityManageDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_cancel
import sainggik.shared.generated.resources.button_delete_transaction
import sainggik.shared.generated.resources.button_understand
import sainggik.shared.generated.resources.desc_delete_transaction_confirm
import sainggik.shared.generated.resources.desc_error_delete_transaction
import sainggik.shared.generated.resources.desc_error_load_categories
import sainggik.shared.generated.resources.desc_error_load_transaction
import sainggik.shared.generated.resources.desc_error_save_transaction
import sainggik.shared.generated.resources.desc_error_update_transaction
import sainggik.shared.generated.resources.title_delete_transaction_confirm
import sainggik.shared.generated.resources.title_error_delete_transaction
import sainggik.shared.generated.resources.title_error_load_categories
import sainggik.shared.generated.resources.title_error_load_transaction
import sainggik.shared.generated.resources.title_error_save_transaction
import sainggik.shared.generated.resources.title_error_update_transaction
import sainggik.shared.generated.resources.title_select_income_date
import sainggik.shared.generated.resources.title_select_transaction_date

@Composable
internal fun ActivityManageRoute(
    transactionId: Long?,
    onActivityManageDestination: OnActivityManageDestination,
    modifier: Modifier = Modifier,
    initialType: TypeCategory? = null,
    initialDateRaw: String? = null,
    viewModel: ActivityManageViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var showDatePickerSheet by remember { mutableStateOf(false) }
    var deleteConfirmationSheet by remember {
        mutableStateOf<ActivityManageSideEffect.ShowDeleteConfirmationBottomSheet?>(null)
    }
    var errorSheetType by remember { mutableStateOf<ErrorType?>(null) }

    LaunchedEffect(transactionId, initialType, initialDateRaw) {
        viewModel.onIntent(
            intent = ActivityManageIntent.Init(
                transactionId = transactionId,
                initialType = initialType,
                initialDateRaw = initialDateRaw,
            ),
        )
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            ActivityManageSideEffect.NavigateBack -> {
                onActivityManageDestination.invoke(ActivityManageDestination.NavigateBack)
            }

            ActivityManageSideEffect.NavigateToAddCategory -> {
                onActivityManageDestination.invoke(ActivityManageDestination.NavigateToAddCategory)
            }

            ActivityManageSideEffect.ShowDatePickerBottomSheet -> {
                showDatePickerSheet = true
            }

            is ActivityManageSideEffect.ShowDeleteConfirmationBottomSheet -> {
                deleteConfirmationSheet = sideEffect
            }

            is ActivityManageSideEffect.ShowErrorBottomSheet -> {
                errorSheetType = sideEffect.type
            }
        }
    }

    ActivityManageScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    if (showDatePickerSheet) {
        DatePickerBottomSheet(
            initialDateRaw = state.dateRaw,
            title = if (state.isIncome) {
                stringResource(Res.string.title_select_income_date)
            } else {
                stringResource(Res.string.title_select_transaction_date)
            },
            onDismiss = {
                showDatePickerSheet = false
            },
            onApply = { dateRaw ->
                showDatePickerSheet = false
                viewModel.onIntent(
                    intent = ActivityManageIntent.OnDateSelected(dateRaw = dateRaw),
                )
            },
        )
    }

    deleteConfirmationSheet?.let { deleteInfo ->
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            icon = SainggikIcon.Delete,
            title = stringResource(Res.string.title_delete_transaction_confirm),
            description = stringResource(
                Res.string.desc_delete_transaction_confirm,
                deleteInfo.categoryName,
                deleteInfo.dateLabel,
            ),
            primaryButtonText = stringResource(Res.string.button_delete_transaction),
            primaryButtonColors = SainggikButtonDefaults.destructiveColors(),
            onPrimaryClick = {
                deleteConfirmationSheet = null
                viewModel.onIntent(intent = ActivityManageIntent.OnConfirmDeleteTransaction)
            },
            secondaryButtonText = stringResource(Res.string.button_cancel),
            onDismiss = {
                deleteConfirmationSheet = null
            },
        )
    }

    errorSheetType?.let { type ->
        val title = when (type) {
            ErrorType.LOAD_CATEGORIES -> stringResource(Res.string.title_error_load_categories)
            ErrorType.LOAD_TRANSACTION -> stringResource(Res.string.title_error_load_transaction)
            ErrorType.SAVE_TRANSACTION -> stringResource(Res.string.title_error_save_transaction)
            ErrorType.UPDATE_TRANSACTION -> stringResource(Res.string.title_error_update_transaction)
            ErrorType.DELETE_TRANSACTION -> stringResource(Res.string.title_error_delete_transaction)
        }
        val description = when (type) {
            ErrorType.LOAD_CATEGORIES -> stringResource(Res.string.desc_error_load_categories)
            ErrorType.LOAD_TRANSACTION -> stringResource(Res.string.desc_error_load_transaction)
            ErrorType.SAVE_TRANSACTION -> stringResource(Res.string.desc_error_save_transaction)
            ErrorType.UPDATE_TRANSACTION -> stringResource(Res.string.desc_error_update_transaction)
            ErrorType.DELETE_TRANSACTION -> stringResource(Res.string.desc_error_delete_transaction)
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
