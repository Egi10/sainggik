package id.buaja.sainggik.feature.activity.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import id.buaja.sainggik.feature.activity.ActivityRoute
import kotlinx.serialization.Serializable

@Serializable
data object ActivityRoute

fun NavGraphBuilder.activityScreen() {
    composable<ActivityRoute> {
        ActivityRoute()
    }
}
