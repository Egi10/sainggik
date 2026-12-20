package id.buaja.sainggik.domain.repository

interface ConfigurationRepository {
    suspend fun isOnboardingCompleted(): Boolean
    suspend fun setOnboardingCompleted(completed: Boolean)
    suspend fun getPayday(): Int
    suspend fun setPayday(day: Int)
    suspend fun getUserName(): String
    suspend fun setUserName(name: String)
}
