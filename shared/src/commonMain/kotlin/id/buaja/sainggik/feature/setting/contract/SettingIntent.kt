package id.buaja.sainggik.feature.setting.contract

import id.buaja.sainggik.domain.model.configuration.SettingMenuId

typealias OnSettingIntent = (SettingIntent) -> Unit

sealed interface SettingIntent {
    data object Init : SettingIntent
    data object OnBackClick : SettingIntent
    data class OnMenuClick(val id: SettingMenuId) : SettingIntent
    data class OnToggleMenu(
        val id: SettingMenuId,
        val checked: Boolean,
    ) : SettingIntent
    data object OnReminderPermissionDenied : SettingIntent
    data class OnSelectPaydayOption(val day: Int) : SettingIntent
    data object OnSavePaydayClick : SettingIntent
    data object OnResetDataClick : SettingIntent
    data object OnConfirmResetClick : SettingIntent
    data object OnDismissSheet : SettingIntent
}
