package id.buaja.sainggik.feature.root.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Activity
import id.buaja.sainggik.core.designsystem.icon.collection.Analytics
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Home
import id.buaja.sainggik.feature.activity.navigation.ActivityRoute
import id.buaja.sainggik.feature.budget.navigation.BudgetRoute
import id.buaja.sainggik.feature.home.navigation.HomeRoute
import id.buaja.sainggik.feature.report.navigation.ReportRoute

enum class BottomNavDestination(
    val text: String,
    val icon: ImageVector,
    val route: Any
) {
    HOME(
        text = "Beranda",
        icon = SainggikIcon.Home,
        route = HomeRoute
    ),
    ACTIVITY(
        text = "Aktivitas",
        icon = SainggikIcon.Activity,
        route = ActivityRoute
    ),
    BUDGET(
        text = "Budget",
        icon = SainggikIcon.Budget,
        route = BudgetRoute
    ),
    REPORT(
        text = "Laporan",
        icon = SainggikIcon.Analytics,
        route = ReportRoute
    )
}