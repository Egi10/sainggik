package id.buaja.sainggik.feature.setting.contract

import androidx.compose.runtime.Immutable
import id.buaja.sainggik.domain.model.configuration.SettingMenuSection

@Immutable
data class SettingState(
    val sections: List<SettingMenuSection> = emptyList(),
    val payday: Int = DEFAULT_PAYDAY,
    val versionName: String = "",
    val buildNumber: Long = 0L,
    val paydayOptions: List<Int> = PAYDAY_OPTIONS,
    val activeSheet: SettingSheet = SettingSheet.None,
    val isResetting: Boolean = false,
) {
    sealed interface SettingSheet {
        data object None : SettingSheet
        data class PaydayPicker(val selectedPayday: Int) : SettingSheet
        data object ResetConfirm : SettingSheet
        data object ResetSuccess : SettingSheet
        data object ReminderPreferenceSaved : SettingSheet
        data object ReminderPermissionDenied : SettingSheet
        data object BackupInfo : SettingSheet
        data object AboutInfo : SettingSheet
    }

    companion object {
        const val DEFAULT_PAYDAY = 1
        val PAYDAY_OPTIONS = listOf(1, 5, 10, 15, 20, 25, 26, 28)
    }
}
