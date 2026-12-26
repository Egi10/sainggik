package id.buaja.sainggik.feature.report.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import id.buaja.sainggik.feature.report.ReportRoute
import kotlinx.serialization.Serializable

typealias OnReportDestination = (ReportDestination) -> Unit

sealed interface ReportDestination {
    data object NavigateToBudget : ReportDestination
}

@Serializable
data object ReportRoute

fun NavGraphBuilder.reportScreen(
    onReportDestination: OnReportDestination,
) {
    composable<ReportRoute> {
        ReportRoute(
            onReportDestination = onReportDestination,
        )
    }
}
