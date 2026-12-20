package id.buaja.sainggik.domain.usecase.configuration

import id.buaja.sainggik.core.utils.AppInfo
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.configuration.AppStartupInfo
import id.buaja.sainggik.domain.repository.ConfigurationRepository

class GetAppStartupInfoUseCase(
    private val appInfo: AppInfo,
    private val configurationRepository: ConfigurationRepository
) {
    suspend operator fun invoke(): Result<AppStartupInfo> {
        return executeWithResult {
            val isOnboardingCompleted = configurationRepository.isOnboardingCompleted()

            AppStartupInfo(
                versionName = appInfo.versionName,
                buildNumber = appInfo.buildNumber,
                versionLabel = "v${appInfo.versionName} (${appInfo.buildNumber})",
                shouldShowOnboarding = !isOnboardingCompleted
            )
        }
    }
}