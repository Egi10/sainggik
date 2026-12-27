package id.buaja.sainggik.domain.usecase.configuration

import id.buaja.sainggik.core.utils.AppInfo
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.configuration.SettingMenuBadge
import id.buaja.sainggik.domain.model.configuration.SettingMenuConfig
import id.buaja.sainggik.domain.model.configuration.SettingMenuId
import id.buaja.sainggik.domain.model.configuration.SettingMenuItem
import id.buaja.sainggik.domain.model.configuration.SettingMenuSection
import id.buaja.sainggik.domain.model.configuration.SettingMenuValue
import id.buaja.sainggik.domain.model.configuration.SettingSectionId
import id.buaja.sainggik.domain.repository.ConfigurationRepository

class GetSettingMenusUseCase(
    private val configurationRepository: ConfigurationRepository,
    private val appInfo: AppInfo,
) {
    suspend operator fun invoke(): Result<SettingMenuConfig> {
        return executeWithResult {
            val payday = configurationRepository.getPayday()
            val isDailyReminderEnabled = configurationRepository.isDailyReminderEnabled()
            val isBalanceHidden = configurationRepository.isBalanceHidden()

            val sections = listOf(
                SettingMenuSection(
                    id = SettingSectionId.CYCLE_AND_CATEGORY,
                    items = listOf(
                        SettingMenuItem.Navigation(
                            id = SettingMenuId.PAYDAY_CYCLE,
                            value = SettingMenuValue.PaydayCycle(day = payday),
                        ),
                        SettingMenuItem.Navigation(
                            id = SettingMenuId.MANAGE_CATEGORY,
                        ),
                    ),
                ),
                SettingMenuSection(
                    id = SettingSectionId.PREFERENCES_AND_NOTIFICATIONS,
                    items = listOf(
                        SettingMenuItem.Toggle(
                            id = SettingMenuId.DAILY_REMINDER,
                            checked = isDailyReminderEnabled,
                        ),
                        SettingMenuItem.Toggle(
                            id = SettingMenuId.HIDE_BALANCE,
                            checked = isBalanceHidden,
                        ),
                    ),
                ),
                SettingMenuSection(
                    id = SettingSectionId.DATA_AND_APP,
                    items = listOf(
                        SettingMenuItem.Navigation(
                            id = SettingMenuId.BACKUP_DATA,
                            badge = SettingMenuBadge.COMING_SOON,
                            showChevron = false,
                        ),
                        SettingMenuItem.Navigation(
                            id = SettingMenuId.ABOUT_APP,
                            value = SettingMenuValue.AppVersion(
                                versionName = appInfo.versionName,
                                buildNumber = appInfo.buildNumber,
                            ),
                            showChevron = false,
                        ),
                    ),
                ),
            )

            SettingMenuConfig(
                payday = payday,
                versionName = appInfo.versionName,
                buildNumber = appInfo.buildNumber,
                sections = sections,
            )
        }
    }
}
