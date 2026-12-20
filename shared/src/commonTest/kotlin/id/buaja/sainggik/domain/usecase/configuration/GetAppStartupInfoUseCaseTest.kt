package id.buaja.sainggik.domain.usecase.configuration

import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.mock
import id.buaja.sainggik.core.utils.AppInfo
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.configuration.AppStartupInfo
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class GetAppStartupInfoUseCaseTest {
    private val appInfo = mock<AppInfo>()
    private val configurationRepository = mock<ConfigurationRepository>()

    private val getAppStartupInfoUseCase by lazy {
        GetAppStartupInfoUseCase(
            appInfo = appInfo,
            configurationRepository = configurationRepository
        )
    }

    @Test
    fun `when onboarding not completed shouldShowOnboarding is true`() = runTest {
        every { appInfo.versionName } returns "1.0.0"
        every { appInfo.buildNumber } returns 1L
        everySuspend { configurationRepository.isOnboardingCompleted() } returns false

        val result = getAppStartupInfoUseCase()

        assertEquals(
            Result.Success(
                AppStartupInfo(
                    versionName = "1.0.0",
                    buildNumber = 1L,
                    versionLabel = "v1.0.0 (1)",
                    shouldShowOnboarding = true
                )
            ),
            result
        )
    }

    @Test
    fun `when onboarding completed shouldShowOnboarding is false`() = runTest {
        every { appInfo.versionName } returns "1.0.0"
        every { appInfo.buildNumber } returns 1L
        everySuspend { configurationRepository.isOnboardingCompleted() } returns true

        val result = getAppStartupInfoUseCase()

        assertEquals(
            Result.Success(
                AppStartupInfo(
                    versionName = "1.0.0",
                    buildNumber = 1L,
                    versionLabel = "v1.0.0 (1)",
                    shouldShowOnboarding = false
                )
            ),
            result
        )
    }
}
