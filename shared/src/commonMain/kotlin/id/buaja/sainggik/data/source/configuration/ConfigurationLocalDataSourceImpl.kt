package id.buaja.sainggik.data.source.configuration

import id.buaja.sainggik.core.preferences.AppPreferences
import id.buaja.sainggik.core.utils.DispatcherProvider
import kotlinx.coroutines.withContext

class ConfigurationLocalDataSourceImpl(
    private val appPreferences: AppPreferences,
    private val dispatcherProvider: DispatcherProvider,
) : ConfigurationLocalDataSource {

    override suspend fun isOnboardingCompleted(): Boolean = withContext(dispatcherProvider.io) {
        appPreferences.getBoolean(
            key = KEY_ONBOARDING_COMPLETED,
            defaultValue = false,
        )
    }

    override suspend fun setOnboardingCompleted(
        completed: Boolean,
    ) = withContext(dispatcherProvider.io) {
        appPreferences.putBoolean(
            key = KEY_ONBOARDING_COMPLETED,
            value = completed,
        )
    }

    override suspend fun getPayday(): Int = withContext(dispatcherProvider.io) {
        appPreferences.getInt(
            key = KEY_PAYDAY,
            defaultValue = DEFAULT_PAYDAY,
        )
    }

    override suspend fun setPayday(day: Int) = withContext(dispatcherProvider.io) {
        appPreferences.putInt(
            key = KEY_PAYDAY,
            value = day,
        )
    }

    override suspend fun getUserName(): String = withContext(dispatcherProvider.io) {
        appPreferences.getString(
            key = KEY_USER_NAME,
            defaultValue = "",
        )
    }

    override suspend fun setUserName(name: String) = withContext(dispatcherProvider.io) {
        appPreferences.putString(
            key = KEY_USER_NAME,
            value = name,
        )
    }

    override suspend fun isDailyReminderEnabled(): Boolean = withContext(dispatcherProvider.io) {
        appPreferences.getBoolean(
            key = KEY_DAILY_REMINDER_ENABLED,
            defaultValue = false,
        )
    }

    override suspend fun setDailyReminderEnabled(
        enabled: Boolean,
    ) = withContext(dispatcherProvider.io) {
        appPreferences.putBoolean(
            key = KEY_DAILY_REMINDER_ENABLED,
            value = enabled,
        )
    }

    override suspend fun isBalanceHidden(): Boolean = withContext(dispatcherProvider.io) {
        appPreferences.getBoolean(
            key = KEY_BALANCE_HIDDEN,
            defaultValue = false,
        )
    }

    override suspend fun setBalanceHidden(
        hidden: Boolean,
    ) = withContext(dispatcherProvider.io) {
        appPreferences.putBoolean(
            key = KEY_BALANCE_HIDDEN,
            value = hidden,
        )
    }

    private companion object {
        const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        const val KEY_PAYDAY = "payday"
        const val KEY_USER_NAME = "user_name"
        const val KEY_DAILY_REMINDER_ENABLED = "daily_reminder_enabled"
        const val KEY_BALANCE_HIDDEN = "balance_hidden"
        const val DEFAULT_PAYDAY = 1
    }
}
