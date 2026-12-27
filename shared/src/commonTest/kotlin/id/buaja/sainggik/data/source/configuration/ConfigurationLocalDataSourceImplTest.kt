package id.buaja.sainggik.data.source.configuration

import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import dev.mokkery.verify
import dev.mokkery.verify.VerifyMode
import id.buaja.sainggik.base.TestDispatcherProvider
import id.buaja.sainggik.core.preferences.AppPreferences
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ConfigurationLocalDataSourceImplTest {
    private val appPreferences = mock<AppPreferences>()

    private val configurationLocalDataSourceImpl by lazy {
        ConfigurationLocalDataSourceImpl(
            appPreferences = appPreferences,
            dispatcherProvider = TestDispatcherProvider(),
        )
    }

    @Test
    fun `when onboarding not completed should return false`() = runTest {
        every {
            appPreferences.getBoolean(
                key = "onboarding_completed",
                defaultValue = false,
            )
        } returns false

        val result = configurationLocalDataSourceImpl.isOnboardingCompleted()

        assertFalse(result)
        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.getBoolean(
                key = "onboarding_completed",
                defaultValue = false,
            )
        }
    }

    @Test
    fun `when onboarding completed should return true`() = runTest {
        every {
            appPreferences.getBoolean(
                key = "onboarding_completed",
                defaultValue = false,
            )
        } returns true

        val result = configurationLocalDataSourceImpl.isOnboardingCompleted()

        assertTrue(result)
    }

    @Test
    fun `when set onboarding completed should persist value`() = runTest {
        every {
            appPreferences.putBoolean(
                key = "onboarding_completed",
                value = true,
            )
        } returns Unit

        configurationLocalDataSourceImpl.setOnboardingCompleted(completed = true)

        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.putBoolean(
                key = "onboarding_completed",
                value = true,
            )
        }
    }

    @Test
    fun `when get and set payday should delegate to preferences`() = runTest {
        every {
            appPreferences.getInt(
                key = "payday",
                defaultValue = 1,
            )
        } returns 26
        every { appPreferences.putInt(key = "payday", value = 26) } returns Unit

        configurationLocalDataSourceImpl.setPayday(day = 26)
        val result = configurationLocalDataSourceImpl.getPayday()

        assertEquals(26, result)
        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.putInt(key = "payday", value = 26)
        }
    }

    @Test
    fun `when get and set user name should delegate to preferences`() = runTest {
        every {
            appPreferences.getString(
                key = "user_name",
                defaultValue = "",
            )
        } returns "Raka"
        every { appPreferences.putString(key = "user_name", value = "Raka") } returns Unit

        configurationLocalDataSourceImpl.setUserName(name = "Raka")
        val result = configurationLocalDataSourceImpl.getUserName()

        assertEquals("Raka", result)
        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.putString(key = "user_name", value = "Raka")
        }
    }

    @Test
    fun `when get and set daily reminder enabled should delegate to preferences`() = runTest {
        every {
            appPreferences.getBoolean(
                key = "daily_reminder_enabled",
                defaultValue = false,
            )
        } returns true
        every {
            appPreferences.putBoolean(
                key = "daily_reminder_enabled",
                value = true,
            )
        } returns Unit

        configurationLocalDataSourceImpl.setDailyReminderEnabled(enabled = true)
        val result = configurationLocalDataSourceImpl.isDailyReminderEnabled()

        assertTrue(result)
        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.putBoolean(key = "daily_reminder_enabled", value = true)
            appPreferences.getBoolean(key = "daily_reminder_enabled", defaultValue = false)
        }
    }

    @Test
    fun `when get and set balance hidden should delegate to preferences`() = runTest {
        every {
            appPreferences.getBoolean(
                key = "balance_hidden",
                defaultValue = false,
            )
        } returns true
        every {
            appPreferences.putBoolean(
                key = "balance_hidden",
                value = true,
            )
        } returns Unit

        configurationLocalDataSourceImpl.setBalanceHidden(hidden = true)
        val result = configurationLocalDataSourceImpl.isBalanceHidden()

        assertTrue(result)
        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.putBoolean(key = "balance_hidden", value = true)
            appPreferences.getBoolean(key = "balance_hidden", defaultValue = false)
        }
    }
}
