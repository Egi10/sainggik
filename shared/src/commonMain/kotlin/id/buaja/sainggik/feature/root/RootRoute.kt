package id.buaja.sainggik.feature.root

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.buaja.sainggik.core.designsystem.components.SainggikNavigationBar
import id.buaja.sainggik.core.designsystem.components.SainggikNavigationBarDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikNavigationBarMenu
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.feature.root.extensions.NAV_TRANSITION_DURATION_MS
import id.buaja.sainggik.feature.root.navigation.BottomNavDestination
import id.buaja.sainggik.feature.root.navigation.RootNavHost
import id.buaja.sainggik.feature.root.navigation.navigateToBottomNavTab

@Composable
internal fun RootRoute(
    navController: NavHostController = rememberNavController()
) {
    val currentDestination by navController.currentBackStackEntryAsState()
    val currentRoute = currentDestination?.destination?.route

    val currentParentRoute = remember(currentRoute) {
        currentRoute?.extractParentRoute()
    }

    val shouldShowBottomBar = remember(currentParentRoute) {
        currentParentRoute in BOTTOM_BAR_ROUTES
    }

    val density = LocalDensity.current
    val navBarInsetBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val estimatedBottomBarHeight = SainggikNavigationBarDefaults.MinHeight + navBarInsetBottom + 1.dp
    var measuredBottomBarHeight by remember { mutableStateOf(0.dp) }
    val bottomBarPadding = if (measuredBottomBarHeight > 0.dp) {
        measuredBottomBarHeight
    } else {
        estimatedBottomBarHeight
    }

    val bottomBarSlideSpec = tween<IntOffset>(
        durationMillis = NAV_TRANSITION_DURATION_MS,
        easing = FastOutSlowInEasing,
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = SainggikTheme.colors.background),
    ) {
        RootNavHost(
            modifier = Modifier.fillMaxSize(),
            navHostController = navController,
            bottomBarPadding = bottomBarPadding,
        )

        AnimatedVisibility(
            modifier = Modifier.align(Alignment.BottomCenter),
            visible = shouldShowBottomBar,
            enter = slideInVertically(
                animationSpec = bottomBarSlideSpec,
                initialOffsetY = { fullHeight -> fullHeight },
            ),
            exit = slideOutVertically(
                animationSpec = bottomBarSlideSpec,
                targetOffsetY = { fullHeight -> fullHeight },
            ),
        ) {
            BottomNavigationBar(
                modifier = Modifier.onSizeChanged { size ->
                    val heightDp = with(density) { size.height.toDp() }
                    if (heightDp > 0.dp && heightDp != measuredBottomBarHeight) {
                        measuredBottomBarHeight = heightDp
                    }
                },
                currentRoute = currentParentRoute,
                navController = navController,
            )
        }
    }
}

@Composable
private fun BottomNavigationBar(
    currentRoute: String?,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val menu = BottomNavDestination.entries.map { destination ->
        SainggikNavigationBarMenu(
            icon = destination.icon,
            label = destination.text,
            destination = destination.route
        )
    }

    val selectedMenu = menu.find {
        val routeName = it.destination::class.simpleName
        routeName == currentRoute
    } ?: menu.firstOrNull()

    SainggikNavigationBar(
        modifier = modifier,
        items = menu,
        selected = selectedMenu,
        onItemClick = {
            navigateToDestination(
                navController = navController,
                destination = it.destination,
                currentRoute = currentRoute
            )
        }
    )
}

private fun String.extractParentRoute(): String? {
    return runCatching {
        this.substringBefore("?")        // Remove query parameters
            .substringBefore("/")        // Remove nested paths
            .substringAfterLast(".")     // Get last part of class path
    }.getOrNull()
}

private fun navigateToDestination(
    navController: NavHostController,
    destination: Any,
    currentRoute: String?
) {
    val routeName = destination::class.simpleName

    if (currentRoute != routeName) {
        navController.navigateToBottomNavTab(destination = destination)
    }
}

private val BOTTOM_BAR_ROUTES = BottomNavDestination.entries
    .map { it.route::class.simpleName }
    .toSet()
