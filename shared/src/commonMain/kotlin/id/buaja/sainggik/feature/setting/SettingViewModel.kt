package id.buaja.sainggik.feature.setting

import id.buaja.sainggik.core.notification.DailyReminderScheduler
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.model.configuration.SettingMenuId
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import id.buaja.sainggik.domain.usecase.configuration.GetSettingMenusUseCase
import id.buaja.sainggik.domain.usecase.configuration.ResetLocalDataUseCase
import id.buaja.sainggik.feature.setting.contract.SettingIntent
import id.buaja.sainggik.feature.setting.contract.SettingSideEffect
import id.buaja.sainggik.feature.setting.contract.SettingState

class SettingViewModel(
    private val getSettingMenusUseCase: GetSettingMenusUseCase,
    private val configurationRepository: ConfigurationRepository,
    private val resetLocalDataUseCase: ResetLocalDataUseCase,
    private val dailyReminderScheduler: DailyReminderScheduler,
) : BaseViewModel<SettingState, SettingSideEffect>(
    initialState = SettingState(),
) {
    fun onIntent(intent: SettingIntent) {
        when (intent) {
            SettingIntent.Init -> loadSettings()

            SettingIntent.OnBackClick -> {
                sideEffect { SettingSideEffect.NavigateBack }
            }

            is SettingIntent.OnMenuClick -> handleMenuClick(intent.id)

            is SettingIntent.OnToggleMenu -> handleMenuToggle(
                id = intent.id,
                checked = intent.checked,
            )

            SettingIntent.OnReminderPermissionDenied -> {
                updateState {
                    copy(activeSheet = SettingState.SettingSheet.ReminderPermissionDenied)
                }
            }

            is SettingIntent.OnSelectPaydayOption -> {
                updateState {
                    if (activeSheet is SettingState.SettingSheet.PaydayPicker) {
                        copy(
                            activeSheet = SettingState.SettingSheet.PaydayPicker(
                                selectedPayday = intent.day,
                            ),
                        )
                    } else {
                        this
                    }
                }
            }

            SettingIntent.OnSavePaydayClick -> savePayday()

            SettingIntent.OnResetDataClick -> {
                updateState {
                    copy(activeSheet = SettingState.SettingSheet.ResetConfirm)
                }
            }

            SettingIntent.OnConfirmResetClick -> resetLocalData()

            SettingIntent.OnDismissSheet -> {
                updateState {
                    copy(activeSheet = SettingState.SettingSheet.None)
                }
            }
        }
    }

    private fun handleMenuClick(id: SettingMenuId) {
        when (id) {
            SettingMenuId.PAYDAY_CYCLE -> {
                updateState {
                    copy(
                        activeSheet = SettingState.SettingSheet.PaydayPicker(
                            selectedPayday = payday,
                        ),
                    )
                }
            }

            SettingMenuId.MANAGE_CATEGORY -> {
                sideEffect { SettingSideEffect.NavigateToManageCategory }
            }

            SettingMenuId.BACKUP_DATA -> {
                updateState {
                    copy(activeSheet = SettingState.SettingSheet.BackupInfo)
                }
            }

            SettingMenuId.ABOUT_APP -> {
                updateState {
                    copy(activeSheet = SettingState.SettingSheet.AboutInfo)
                }
            }

            SettingMenuId.DAILY_REMINDER,
            SettingMenuId.HIDE_BALANCE -> Unit
        }
    }

    private fun handleMenuToggle(
        id: SettingMenuId,
        checked: Boolean,
    ) = intent {
        when (id) {
            SettingMenuId.DAILY_REMINDER -> {
                configurationRepository.setDailyReminderEnabled(enabled = checked)
                if (checked) {
                    dailyReminderScheduler.scheduleDailyReminder()
                } else {
                    dailyReminderScheduler.cancelDailyReminder()
                }
                refreshMenus(
                    activeSheet = if (checked) {
                        SettingState.SettingSheet.ReminderPreferenceSaved
                    } else {
                        SettingState.SettingSheet.None
                    },
                )
            }

            SettingMenuId.HIDE_BALANCE -> {
                configurationRepository.setBalanceHidden(hidden = checked)
                refreshMenus()
            }

            SettingMenuId.PAYDAY_CYCLE,
            SettingMenuId.MANAGE_CATEGORY,
            SettingMenuId.BACKUP_DATA,
            SettingMenuId.ABOUT_APP -> Unit
        }
    }

    private fun loadSettings() = intent {
        refreshMenus()
    }

    private suspend fun refreshMenus(
        activeSheet: SettingState.SettingSheet? = null,
    ) {
        getSettingMenusUseCase.invoke()
            .onSuccess { config ->
                updateState {
                    copy(
                        sections = config.sections,
                        payday = config.payday,
                        versionName = config.versionName,
                        buildNumber = config.buildNumber,
                        activeSheet = activeSheet ?: this.activeSheet,
                    )
                }
            }
            .onError { throwable ->
                sideEffect {
                    SettingSideEffect.ShowError(
                        message = throwable.message ?: "",
                    )
                }
            }
    }

    private fun savePayday() = intent {
        val pickerSheet = state.activeSheet as? SettingState.SettingSheet.PaydayPicker
            ?: return@intent

        configurationRepository.setPayday(day = pickerSheet.selectedPayday)
        refreshMenus(
            activeSheet = SettingState.SettingSheet.None,
        )
    }

    private fun resetLocalData() = intent {
        if (state.isResetting) return@intent

        reduce {
            state.copy(isResetting = true)
        }

        resetLocalDataUseCase.invoke()
            .onSuccess {
                reduce {
                    state.copy(
                        isResetting = false,
                        activeSheet = SettingState.SettingSheet.ResetSuccess,
                    )
                }
            }
            .onError { throwable ->
                reduce {
                    state.copy(
                        isResetting = false,
                        activeSheet = SettingState.SettingSheet.None,
                    )
                }
                postSideEffect(
                    SettingSideEffect.ShowError(
                        message = throwable.message ?: "",
                    ),
                )
            }
    }
}
