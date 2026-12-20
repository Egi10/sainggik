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

class SetOnboardingCompletedUseCaseTest {
    private val configurationRepository = mock<ConfigurationRepository>()

    private val setOnboardingCompletedUseCase by lazy {
        SetOnboardingCompletedUseCase(
            configurationRepository = configurationRepository
        )
    }

    @Test
    fun `when set onboarding completed should return success`() = runTest {
        everySuspend {
            configurationRepository.setOnboardingCompleted(completed = true)
        } returns Unit

        val result = setOnboardingCompletedUseCase()

        assertEquals(Result.Success(Unit), result)
        verifySuspend(mode = VerifyMode.exactly(1)) {
            configurationRepository.setOnboardingCompleted(completed = true)
        }
    }
}
