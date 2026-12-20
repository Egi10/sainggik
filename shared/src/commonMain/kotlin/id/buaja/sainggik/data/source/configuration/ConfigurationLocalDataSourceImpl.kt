package id.buaja.sainggik.data.source.configuration

import id.buaja.sainggik.core.preferences.AppPreferences
import id.buaja.sainggik.core.utils.DispatcherProvider
import kotlinx.coroutines.withContext

class ConfigurationLocalDataSourceImpl(
    private val appPreferences: AppPreferences,
    private val dispatcherProvider: DispatcherProvider
) : ConfigurationLocalDataSource {

    override suspend fun isOnboardingCompleted(): Boolean = withContext(dispatcherProvider.io) {
        appPreferences.getBoolean(
            key = KEY_ONBOARDING_COMPLETED,
            defaultValue = false
        )
    }

    override suspend fun setOnboardingCompleted(
        completed: Boolean
    ) = withContext(dispatcherProvider.io) {
        appPreferences.putBoolean(
            key = KEY_ONBOARDING_COMPLETED,
            value = completed
        )
    }

    private companion object {
        const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
    }
}
