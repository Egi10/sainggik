package id.buaja.sainggik.domain.usecase.configuration

import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.repository.ConfigurationRepository

class SetOnboardingCompletedUseCase(
    private val configurationRepository: ConfigurationRepository
) {
    suspend operator fun invoke(completed: Boolean = true): Result<Unit> {
        return executeWithResult {
            configurationRepository.setOnboardingCompleted(
                completed = completed
            )
        }
    }
}
