package id.buaja.sainggik.domain.repository

interface ConfigurationRepository {
    suspend fun isOnboardingCompleted(): Boolean
    suspend fun setOnboardingCompleted(completed: Boolean)
}
