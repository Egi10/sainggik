package id.buaja.sainggik.feature.setting

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.core.ui.rememberNotificationPermissionRequester
import id.buaja.sainggik.domain.model.configuration.SettingMenuId
import id.buaja.sainggik.feature.setting.component.SettingPaydayBottomSheet
import id.buaja.sainggik.feature.setting.component.SettingResetConfirmBottomSheet
import id.buaja.sainggik.feature.setting.contract.SettingIntent
import id.buaja.sainggik.feature.setting.contract.SettingSideEffect
import id.buaja.sainggik.feature.setting.contract.SettingState
import id.buaja.sainggik.feature.setting.navigation.OnSettingDestination
import id.buaja.sainggik.feature.setting.navigation.SettingDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_understand
import sainggik.shared.generated.resources.desc_setting_about_info
import sainggik.shared.generated.resources.desc_setting_backup_info
import sainggik.shared.generated.resources.desc_setting_error
import sainggik.shared.generated.resources.desc_setting_reminder_permission
import sainggik.shared.generated.resources.desc_setting_reminder_saved
import sainggik.shared.generated.resources.label_setting_reset_success
import sainggik.shared.generated.resources.title_setting_about
import sainggik.shared.generated.resources.title_setting_backup
import sainggik.shared.generated.resources.title_setting_daily_reminder
import sainggik.shared.generated.resources.title_setting_error
import sainggik.shared.generated.resources.title_setting_reminder_permission
import sainggik.shared.generated.resources.title_setting_reset_success

@Composable
fun SettingRoute(
    onSettingDestination: OnSettingDestination,
    modifier: Modifier = Modifier,
    viewModel: SettingViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val requestNotificationPermission = rememberNotificationPermissionRequester { granted ->
        if (granted) {
            viewModel.onIntent(
                SettingIntent.OnToggleMenu(
                    id = SettingMenuId.DAILY_REMINDER,
                    checked = true,
                ),
            )
        } else {
            viewModel.onIntent(SettingIntent.OnReminderPermissionDenied)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.onIntent(SettingIntent.Init)
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            SettingSideEffect.NavigateBack -> {
                onSettingDestination.invoke(SettingDestination.NavigateBack)
            }

            SettingSideEffect.NavigateToManageCategory -> {
                onSettingDestination.invoke(SettingDestination.NavigateToManageCategory)
            }

            is SettingSideEffect.ShowError -> {
                errorMessage = sideEffect.message
            }
        }
    }

    SettingScreen(
        modifier = modifier,
        state = state,
        onIntent = { intent ->
            if (
                intent is SettingIntent.OnToggleMenu &&
                intent.id == SettingMenuId.DAILY_REMINDER &&
                intent.checked
            ) {
                requestNotificationPermission()
            } else {
                viewModel.onIntent(intent)
            }
        },
    )

    when (val sheet = state.activeSheet) {
        SettingState.SettingSheet.None -> Unit

        is SettingState.SettingSheet.PaydayPicker -> {
            SettingPaydayBottomSheet(
                paydayOptions = state.paydayOptions,
                selectedPayday = sheet.selectedPayday,
                onSelectPayday = { day ->
                    viewModel.onIntent(SettingIntent.OnSelectPaydayOption(day))
                },
                onSaveClick = {
                    viewModel.onIntent(SettingIntent.OnSavePaydayClick)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }

        SettingState.SettingSheet.ResetConfirm -> {
            SettingResetConfirmBottomSheet(
                isResetting = state.isResetting,
                onConfirmResetClick = {
                    viewModel.onIntent(SettingIntent.OnConfirmResetClick)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }

        SettingState.SettingSheet.ResetSuccess -> {
            FeedbackBottomSheet(
                type = FeedbackBottomSheetType.Success,
                title = stringResource(Res.string.title_setting_reset_success),
                description = stringResource(Res.string.label_setting_reset_success),
                primaryButtonText = stringResource(Res.string.button_understand),
                onPrimaryClick = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }

        SettingState.SettingSheet.ReminderPreferenceSaved -> {
            FeedbackBottomSheet(
                type = FeedbackBottomSheetType.Info,
                title = stringResource(Res.string.title_setting_daily_reminder),
                description = stringResource(Res.string.desc_setting_reminder_saved),
                primaryButtonText = stringResource(Res.string.button_understand),
                onPrimaryClick = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }

        SettingState.SettingSheet.ReminderPermissionDenied -> {
            FeedbackBottomSheet(
                type = FeedbackBottomSheetType.Warning,
                title = stringResource(Res.string.title_setting_reminder_permission),
                description = stringResource(Res.string.desc_setting_reminder_permission),
                primaryButtonText = stringResource(Res.string.button_understand),
                onPrimaryClick = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }

        SettingState.SettingSheet.BackupInfo -> {
            FeedbackBottomSheet(
                type = FeedbackBottomSheetType.Info,
                title = stringResource(Res.string.title_setting_backup),
                description = stringResource(Res.string.desc_setting_backup_info),
                primaryButtonText = stringResource(Res.string.button_understand),
                onPrimaryClick = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }

        SettingState.SettingSheet.AboutInfo -> {
            FeedbackBottomSheet(
                type = FeedbackBottomSheetType.Info,
                title = stringResource(Res.string.title_setting_about),
                description = stringResource(
                    Res.string.desc_setting_about_info,
                    state.versionName.ifBlank { "-" },
                    state.buildNumber,
                ),
                primaryButtonText = stringResource(Res.string.button_understand),
                onPrimaryClick = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
                onDismiss = {
                    viewModel.onIntent(SettingIntent.OnDismissSheet)
                },
            )
        }
    }

    errorMessage?.let { message ->
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            title = stringResource(Res.string.title_setting_error),
            description = message.ifBlank {
                stringResource(Res.string.desc_setting_error)
            },
            primaryButtonText = stringResource(Res.string.button_understand),
            onPrimaryClick = {
                errorMessage = null
            },
            onDismiss = {
                errorMessage = null
            },
        )
    }
}
