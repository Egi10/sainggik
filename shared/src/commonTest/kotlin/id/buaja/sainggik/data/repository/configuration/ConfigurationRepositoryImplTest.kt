package id.buaja.sainggik.data.repository.configuration

import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.data.source.configuration.ConfigurationLocalDataSource
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ConfigurationRepositoryImplTest {
    private val configurationLocalDataSource = mock<ConfigurationLocalDataSource>()

    private val configurationRepositoryImpl by lazy {
        ConfigurationRepositoryImpl(
            configurationLocalDataSource = configurationLocalDataSource,
        )
    }

    @Test
    fun `when onboarding not completed should return false`() = runTest {
        everySuspend {
            configurationLocalDataSource.isOnboardingCompleted()
        } returns false

        val result = configurationRepositoryImpl.isOnboardingCompleted()

        assertFalse(result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationLocalDataSource.isOnboardingCompleted()
        }
    }

    @Test
    fun `when onboarding completed should return true`() = runTest {
        everySuspend {
            configurationLocalDataSource.isOnboardingCompleted()
        } returns true

        val result = configurationRepositoryImpl.isOnboardingCompleted()

        assertTrue(result)
    }

    @Test
    fun `when set onboarding completed should delegate to local data source`() = runTest {
        everySuspend {
            configurationLocalDataSource.setOnboardingCompleted(completed = true)
        } returns Unit

        configurationRepositoryImpl.setOnboardingCompleted(completed = true)

        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationLocalDataSource.setOnboardingCompleted(completed = true)
        }
    }

    @Test
    fun `when get and set payday should delegate to local data source`() = runTest {
        everySuspend { configurationLocalDataSource.getPayday() } returns 26
        everySuspend { configurationLocalDataSource.setPayday(day = 26) } returns Unit

        configurationRepositoryImpl.setPayday(day = 26)
        val result = configurationRepositoryImpl.getPayday()

        assertEquals(26, result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationLocalDataSource.setPayday(day = 26)
            configurationLocalDataSource.getPayday()
        }
    }

    @Test
    fun `when get and set user name should delegate to local data source`() = runTest {
        everySuspend { configurationLocalDataSource.getUserName() } returns "Raka"
        everySuspend { configurationLocalDataSource.setUserName(name = "Raka") } returns Unit

        configurationRepositoryImpl.setUserName(name = "Raka")
        val result = configurationRepositoryImpl.getUserName()

        assertEquals("Raka", result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationLocalDataSource.setUserName(name = "Raka")
            configurationLocalDataSource.getUserName()
        }
    }

    @Test
    fun `when get and set daily reminder enabled should delegate to local data source`() = runTest {
        everySuspend { configurationLocalDataSource.isDailyReminderEnabled() } returns true
        everySuspend {
            configurationLocalDataSource.setDailyReminderEnabled(enabled = true)
        } returns Unit

        configurationRepositoryImpl.setDailyReminderEnabled(enabled = true)
        val result = configurationRepositoryImpl.isDailyReminderEnabled()

        assertTrue(result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationLocalDataSource.setDailyReminderEnabled(enabled = true)
            configurationLocalDataSource.isDailyReminderEnabled()
        }
    }

    @Test
    fun `when get and set balance hidden should delegate to local data source`() = runTest {
        everySuspend { configurationLocalDataSource.isBalanceHidden() } returns true
        everySuspend {
            configurationLocalDataSource.setBalanceHidden(hidden = true)
        } returns Unit

        configurationRepositoryImpl.setBalanceHidden(hidden = true)
        val result = configurationRepositoryImpl.isBalanceHidden()

        assertTrue(result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationLocalDataSource.setBalanceHidden(hidden = true)
            configurationLocalDataSource.isBalanceHidden()
        }
    }
}
