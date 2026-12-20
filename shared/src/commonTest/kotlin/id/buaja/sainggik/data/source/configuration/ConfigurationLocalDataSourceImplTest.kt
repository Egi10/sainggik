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
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ConfigurationLocalDataSourceImplTest {
    private val appPreferences = mock<AppPreferences>()

    private val configurationLocalDataSourceImpl by lazy {
        ConfigurationLocalDataSourceImpl(
            appPreferences = appPreferences,
            dispatcherProvider = TestDispatcherProvider()
        )
    }

    @Test
    fun `when onboarding not completed should return false`() = runTest {
        every {
            appPreferences.getBoolean(
                key = "onboarding_completed",
                defaultValue = false
            )
        } returns false

        val result = configurationLocalDataSourceImpl.isOnboardingCompleted()

        assertFalse(result)
        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.getBoolean(
                key = "onboarding_completed",
                defaultValue = false
            )
        }
    }

    @Test
    fun `when onboarding completed should return true`() = runTest {
        every {
            appPreferences.getBoolean(
                key = "onboarding_completed",
                defaultValue = false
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
                value = true
            )
        } returns Unit

        configurationLocalDataSourceImpl.setOnboardingCompleted(completed = true)

        verify(mode = VerifyMode.exactly(1)) {
            appPreferences.putBoolean(
                key = "onboarding_completed",
                value = true
            )
        }
    }
}
