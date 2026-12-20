package id.buaja.sainggik.domain.model.configuration

data class AppStartupInfo(
    val versionName: String,
    val buildNumber: Long,
    val versionLabel: String,
    val shouldShowOnboarding: Boolean,
)