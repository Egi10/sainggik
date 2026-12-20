package id.buaja.sainggik.data.repository.configuration

import id.buaja.sainggik.data.source.configuration.ConfigurationLocalDataSource
import id.buaja.sainggik.domain.repository.ConfigurationRepository

class ConfigurationRepositoryImpl(
    private val configurationLocalDataSource: ConfigurationLocalDataSource
) : ConfigurationRepository {

    override suspend fun isOnboardingCompleted(): Boolean {
        return configurationLocalDataSource.isOnboardingCompleted()
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        configurationLocalDataSource.setOnboardingCompleted(
            completed = completed
        )
    }
}
