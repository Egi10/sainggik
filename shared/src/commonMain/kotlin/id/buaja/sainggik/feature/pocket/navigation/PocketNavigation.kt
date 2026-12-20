package id.buaja.sainggik.feature.pocket.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import id.buaja.sainggik.feature.pocket.PocketRoute
import kotlinx.serialization.Serializable

@Serializable
data object PocketRoute

fun NavGraphBuilder.pocketScreen() {
    composable<PocketRoute> {
        PocketRoute()
    }
}
