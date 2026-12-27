package id.buaja.sainggik.domain.model.configuration

enum class SettingSectionId {
    CYCLE_AND_CATEGORY,
    PREFERENCES_AND_NOTIFICATIONS,
    DATA_AND_APP,
}

enum class SettingMenuId {
    PAYDAY_CYCLE,
    MANAGE_CATEGORY,
    DAILY_REMINDER,
    HIDE_BALANCE,
    BACKUP_DATA,
    ABOUT_APP,
}

enum class SettingMenuBadge {
    COMING_SOON,
}

sealed interface SettingMenuValue {
    data object None : SettingMenuValue
    data class PaydayCycle(val day: Int) : SettingMenuValue
    data class AppVersion(
        val versionName: String,
        val buildNumber: Long,
    ) : SettingMenuValue
}

sealed interface SettingMenuItem {
    val id: SettingMenuId

    data class Navigation(
        override val id: SettingMenuId,
        val value: SettingMenuValue = SettingMenuValue.None,
        val badge: SettingMenuBadge? = null,
        val showChevron: Boolean = true,
    ) : SettingMenuItem

    data class Toggle(
        override val id: SettingMenuId,
        val checked: Boolean,
    ) : SettingMenuItem
}

data class SettingMenuSection(
    val id: SettingSectionId,
    val items: List<SettingMenuItem>,
)

data class SettingMenuConfig(
    val payday: Int,
    val versionName: String,
    val buildNumber: Long,
    val sections: List<SettingMenuSection>,
)
