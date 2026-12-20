package id.buaja.sainggik.domain.usecase.configuration

import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class SaveOnboardingConfigurationUseCaseTest {
    private val configurationRepository = mock<ConfigurationRepository>()

    private val saveOnboardingConfigurationUseCase by lazy {
        SaveOnboardingConfigurationUseCase(
            configurationRepository = configurationRepository,
        )
    }

    @Test
    fun `when save onboarding configuration should trim name and persist all fields`() = runTest {
        everySuspend { configurationRepository.setPayday(day = 26) } returns Unit
        everySuspend { configurationRepository.setUserName(name = "Raka") } returns Unit
        everySuspend { configurationRepository.setOnboardingCompleted(completed = true) } returns Unit

        val result = saveOnboardingConfigurationUseCase(
            payday = 26,
            name = "  Raka  ",
        )

        assertEquals(Result.Success(Unit), result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationRepository.setPayday(day = 26)
            configurationRepository.setUserName(name = "Raka")
            configurationRepository.setOnboardingCompleted(completed = true)
        }
    }
}
