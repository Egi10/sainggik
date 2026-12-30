package id.buaja.sainggik.feature.activity.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.detail.ActivityDetailRoute
import id.buaja.sainggik.feature.activity.main.ActivityRoute
import id.buaja.sainggik.feature.activity.manage.ActivityManageRoute
import id.buaja.sainggik.feature.root.extensions.animatedComposable
import kotlinx.serialization.Serializable

@Serializable
data object ActivityRoute

@Serializable
data class ActivityDetailRoute(
    val transactionId: Long,
)

@Serializable
data class ActivityManageRoute(
    val transactionId: Long? = null,
    val initialType: String? = null,
    val initialDateRaw: String? = null,
)

fun NavGraphBuilder.activityScreen(
    bottomBarPadding: Dp = 0.dp,
    onActivityDestination: OnActivityDestination = {},
) {
    composable<ActivityRoute> {
        ActivityRoute(
            modifier = Modifier.padding(bottom = bottomBarPadding),
            onActivityDestination = onActivityDestination,
        )
    }
}

fun NavGraphBuilder.activityDetailScreen(
    onActivityDetailDestination: OnActivityDetailDestination,
) {
    animatedComposable<ActivityDetailRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<ActivityDetailRoute>()
        ActivityDetailRoute(
            transactionId = route.transactionId,
            onActivityDetailDestination = onActivityDetailDestination,
        )
    }
}

fun NavGraphBuilder.activityManageScreen(
    onActivityManageDestination: OnActivityManageDestination,
) {
    animatedComposable<ActivityManageRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<ActivityManageRoute>()
        val initialType = route.initialType?.let { typeName ->
            runCatching { TypeCategory.valueOf(typeName) }.getOrNull()
        }
        ActivityManageRoute(
            transactionId = route.transactionId,
            initialType = initialType,
            initialDateRaw = route.initialDateRaw,
            onActivityManageDestination = onActivityManageDestination,
        )
    }
}

fun NavController.navigateToActivityDetail(
    transactionId: Long,
    navOptions: NavOptions? = null,
) {
    navigate(
        route = ActivityDetailRoute(transactionId = transactionId),
        navOptions = navOptions,
    )
}

fun NavController.navigateToActivityManage(
    transactionId: Long? = null,
    initialType: String? = null,
    initialDateRaw: String? = null,
    navOptions: NavOptions? = null,
) {
    navigate(
        route = ActivityManageRoute(
            transactionId = transactionId,
            initialType = initialType,
            initialDateRaw = initialDateRaw,
        ),
        navOptions = navOptions,
    )
}
