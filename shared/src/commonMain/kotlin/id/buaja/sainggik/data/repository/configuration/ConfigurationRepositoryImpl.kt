package id.buaja.sainggik.data.repository.configuration

import id.buaja.sainggik.data.source.configuration.ConfigurationLocalDataSource
import id.buaja.sainggik.domain.repository.ConfigurationRepository

class ConfigurationRepositoryImpl(
    private val configurationLocalDataSource: ConfigurationLocalDataSource,
) : ConfigurationRepository {

    override suspend fun isOnboardingCompleted(): Boolean {
        return configurationLocalDataSource.isOnboardingCompleted()
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        configurationLocalDataSource.setOnboardingCompleted(
            completed = completed,
        )
    }

    override suspend fun getPayday(): Int {
        return configurationLocalDataSource.getPayday()
    }

    override suspend fun setPayday(day: Int) {
        configurationLocalDataSource.setPayday(day = day)
    }

    override suspend fun getUserName(): String {
        return configurationLocalDataSource.getUserName()
    }

    override suspend fun setUserName(name: String) {
        configurationLocalDataSource.setUserName(name = name)
    }

    override suspend fun isDailyReminderEnabled(): Boolean {
        return configurationLocalDataSource.isDailyReminderEnabled()
    }

    override suspend fun setDailyReminderEnabled(enabled: Boolean) {
        configurationLocalDataSource.setDailyReminderEnabled(enabled = enabled)
    }

    override suspend fun isBalanceHidden(): Boolean {
        return configurationLocalDataSource.isBalanceHidden()
    }

    override suspend fun setBalanceHidden(hidden: Boolean) {
        configurationLocalDataSource.setBalanceHidden(hidden = hidden)
    }
}
