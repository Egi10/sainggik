package id.buaja.sainggik.feature.report.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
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
    bottomBarPadding: Dp = 0.dp,
    onReportDestination: OnReportDestination,
) {
    composable<ReportRoute> {
        ReportRoute(
            modifier = Modifier.padding(bottom = bottomBarPadding),
            onReportDestination = onReportDestination,
        )
    }
}
