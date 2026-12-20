package id.buaja.sainggik.domain.usecase.configuration

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.repository.ConfigurationRepository

class SaveOnboardingConfigurationUseCase(
    private val configurationRepository: ConfigurationRepository,
) {
    suspend operator fun invoke(
        payday: Int,
        name: String,
    ): Result<Unit> {
        return executeWithResult {
            configurationRepository.setPayday(day = payday)
            configurationRepository.setUserName(name = name.trim())
            configurationRepository.setOnboardingCompleted(completed = true)
        }
    }
}
