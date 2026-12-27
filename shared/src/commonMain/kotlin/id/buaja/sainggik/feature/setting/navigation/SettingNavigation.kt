package id.buaja.sainggik.feature.setting.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import id.buaja.sainggik.feature.root.extensions.animatedComposable
import id.buaja.sainggik.feature.setting.SettingRoute
import kotlinx.serialization.Serializable

typealias OnSettingDestination = (SettingDestination) -> Unit

sealed interface SettingDestination {
    data object NavigateBack : SettingDestination
    data object NavigateToManageCategory : SettingDestination
}

@Serializable
data object SettingRoute

fun NavHostController.navigateToSetting() {
    navigate(route = SettingRoute) {
        launchSingleTop = true
    }
}

fun NavGraphBuilder.settingScreen(
    onSettingDestination: OnSettingDestination,
) {
    animatedComposable<SettingRoute> {
        SettingRoute(
            onSettingDestination = onSettingDestination,
        )
    }
}
