package id.buaja.sainggik.domain.usecase.configuration

import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.mock
import id.buaja.sainggik.core.utils.AppInfo
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.configuration.SettingMenuBadge
import id.buaja.sainggik.domain.model.configuration.SettingMenuId
import id.buaja.sainggik.domain.model.configuration.SettingMenuItem
import id.buaja.sainggik.domain.model.configuration.SettingMenuValue
import id.buaja.sainggik.domain.model.configuration.SettingSectionId
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GetSettingMenusUseCaseTest {
    private val configurationRepository = mock<ConfigurationRepository>()
    private val appInfo = mock<AppInfo>()

    private val useCase by lazy {
        GetSettingMenusUseCase(
            configurationRepository = configurationRepository,
            appInfo = appInfo,
        )
    }

    @Test
    fun `when invoke succeeds should return configured setting sections`() = runTest {
        everySuspend { configurationRepository.getPayday() } returns 26
        everySuspend { configurationRepository.isDailyReminderEnabled() } returns true
        everySuspend { configurationRepository.isBalanceHidden() } returns false
        every { appInfo.versionName } returns "0.9.5"
        every { appInfo.buildNumber } returns 2L

        val result = useCase.invoke()

        assertIs<Result.Success<*>>(result)
        val config = (result as Result.Success).data
        assertEquals(26, config.payday)
        assertEquals("0.9.5", config.versionName)
        assertEquals(2L, config.buildNumber)
        assertEquals(3, config.sections.size)

        assertEquals(SettingSectionId.CYCLE_AND_CATEGORY, config.sections[0].id)
        val paydayItem = config.sections[0].items[0] as SettingMenuItem.Navigation
        assertEquals(SettingMenuId.PAYDAY_CYCLE, paydayItem.id)
        assertEquals(SettingMenuValue.PaydayCycle(day = 26), paydayItem.value)

        assertEquals(SettingSectionId.PREFERENCES_AND_NOTIFICATIONS, config.sections[1].id)
        val reminderItem = config.sections[1].items[0] as SettingMenuItem.Toggle
        val hideBalanceItem = config.sections[1].items[1] as SettingMenuItem.Toggle
        assertEquals(true, reminderItem.checked)
        assertEquals(false, hideBalanceItem.checked)

        assertEquals(SettingSectionId.DATA_AND_APP, config.sections[2].id)
        val backupItem = config.sections[2].items[0] as SettingMenuItem.Navigation
        val aboutItem = config.sections[2].items[1] as SettingMenuItem.Navigation
        assertEquals(SettingMenuBadge.COMING_SOON, backupItem.badge)
        assertEquals(
            SettingMenuValue.AppVersion(versionName = "0.9.5", buildNumber = 2L),
            aboutItem.value,
        )
    }
}
