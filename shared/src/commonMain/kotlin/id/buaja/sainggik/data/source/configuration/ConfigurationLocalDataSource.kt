package id.buaja.sainggik.data.source.configuration

interface ConfigurationLocalDataSource {
    suspend fun isOnboardingCompleted(): Boolean
    suspend fun setOnboardingCompleted(completed: Boolean)
    suspend fun getPayday(): Int
    suspend fun setPayday(day: Int)
    suspend fun getUserName(): String
    suspend fun setUserName(name: String)
    suspend fun isDailyReminderEnabled(): Boolean
    suspend fun setDailyReminderEnabled(enabled: Boolean)
    suspend fun isBalanceHidden(): Boolean
    suspend fun setBalanceHidden(hidden: Boolean)
}
