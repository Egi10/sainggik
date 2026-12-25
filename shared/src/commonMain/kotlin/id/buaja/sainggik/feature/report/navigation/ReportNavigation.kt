package id.buaja.sainggik.feature.report.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import id.buaja.sainggik.feature.report.ReportRoute
import kotlinx.serialization.Serializable

@Serializable
data object ReportRoute

fun NavGraphBuilder.reportScreen() {
    composable<ReportRoute> {
        ReportRoute()
    }
}
