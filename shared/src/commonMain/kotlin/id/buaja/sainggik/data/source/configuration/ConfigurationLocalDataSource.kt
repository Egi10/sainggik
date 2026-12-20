package id.buaja.sainggik.data.source.configuration

interface ConfigurationLocalDataSource {
    suspend fun isOnboardingCompleted(): Boolean
    suspend fun setOnboardingCompleted(completed: Boolean)
}
