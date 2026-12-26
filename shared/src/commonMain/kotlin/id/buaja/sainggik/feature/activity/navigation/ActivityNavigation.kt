package id.buaja.sainggik.feature.activity.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import id.buaja.sainggik.feature.activity.main.ActivityRoute
import id.buaja.sainggik.feature.activity.manage.ActivityManageRoute
import id.buaja.sainggik.feature.root.extensions.animatedComposable
import kotlinx.serialization.Serializable

@Serializable
data object ActivityRoute

@Serializable
data class ActivityManageRoute(
    val transactionId: Long? = null,
)

fun NavGraphBuilder.activityScreen(
    onActivityDestination: OnActivityDestination = {},
) {
    composable<ActivityRoute> {
        ActivityRoute(
            onActivityDestination = onActivityDestination,
        )
    }
}

fun NavGraphBuilder.activityManageScreen(
    onActivityManageDestination: OnActivityManageDestination,
) {
    animatedComposable<ActivityManageRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<ActivityManageRoute>()
        ActivityManageRoute(
            transactionId = route.transactionId,
            onActivityManageDestination = onActivityManageDestination,
        )
    }
}

fun NavController.navigateToActivityManage(
    transactionId: Long? = null,
    navOptions: NavOptions? = null,
) {
    navigate(
        route = ActivityManageRoute(transactionId = transactionId),
        navOptions = navOptions,
    )
}
