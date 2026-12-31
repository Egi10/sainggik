package id.buaja.sainggik.feature.root.navigation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.navOptions
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.navigation.ActivityDestination
import id.buaja.sainggik.feature.activity.navigation.ActivityDetailDestination
import id.buaja.sainggik.feature.activity.navigation.ActivityManageDestination
import id.buaja.sainggik.feature.activity.navigation.ActivityRoute
import id.buaja.sainggik.feature.activity.navigation.activityDetailScreen
import id.buaja.sainggik.feature.activity.navigation.activityManageScreen
import id.buaja.sainggik.feature.activity.navigation.activityScreen
import id.buaja.sainggik.feature.activity.navigation.navigateToActivityDetail
import id.buaja.sainggik.feature.activity.navigation.navigateToActivityManage
import id.buaja.sainggik.feature.budget.navigation.BudgetBulkManageDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetBulkManageRoute
import id.buaja.sainggik.feature.budget.navigation.BudgetDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetHistoryDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetManageDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetRoute
import id.buaja.sainggik.feature.budget.navigation.budgetBulkManageScreen
import id.buaja.sainggik.feature.budget.navigation.budgetHistoryScreen
import id.buaja.sainggik.feature.budget.navigation.budgetManageScreen
import id.buaja.sainggik.feature.budget.navigation.budgetScreen
import id.buaja.sainggik.feature.budget.navigation.navigateToBudgetBulkManage
import id.buaja.sainggik.feature.budget.navigation.navigateToBudgetHistory
import id.buaja.sainggik.feature.budget.navigation.navigateToBudgetManage
import id.buaja.sainggik.feature.category.navigation.CategoryDestination
import id.buaja.sainggik.feature.category.navigation.categoryScreen
import id.buaja.sainggik.feature.category.navigation.navigateToCategory
import id.buaja.sainggik.feature.home.navigation.HomeBaseRoute
import id.buaja.sainggik.feature.home.navigation.HomeDestination
import id.buaja.sainggik.feature.home.navigation.HomeRoute
import id.buaja.sainggik.feature.home.navigation.homeSection
import id.buaja.sainggik.feature.onboarding.navigation.OnboardingDestination
import id.buaja.sainggik.feature.onboarding.navigation.OnboardingRoute
import id.buaja.sainggik.feature.onboarding.navigation.onboardingScreen
import id.buaja.sainggik.feature.report.navigation.ReportDestination
import id.buaja.sainggik.feature.report.navigation.ReportRoute
import id.buaja.sainggik.feature.report.navigation.reportScreen
import id.buaja.sainggik.feature.setting.navigation.SettingDestination
import id.buaja.sainggik.feature.setting.navigation.navigateToSetting
import id.buaja.sainggik.feature.setting.navigation.settingScreen
import id.buaja.sainggik.feature.splash.navigation.SplashDestination
import id.buaja.sainggik.feature.splash.navigation.SplashRoute
import id.buaja.sainggik.feature.splash.navigation.splashScreen

private const val TAB_FADE_DURATION_MS = 180

internal fun NavController.navigateToBottomNavTab(destination: Any) {
    navigate(destination) {
        popUpTo<HomeRoute> {
            saveState = true
            inclusive = false
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun RootNavHost(
    navHostController: NavHostController,
    modifier: Modifier = Modifier,
    bottomBarPadding: Dp = 0.dp,
) {
    NavHost(
        navController = navHostController,
        startDestination = SplashRoute,
        enterTransition = {
            fadeIn(
                animationSpec = tween(
                    durationMillis = TAB_FADE_DURATION_MS,
                    easing = FastOutSlowInEasing,
                ),
            )
        },
        exitTransition = {
            fadeOut(
                animationSpec = tween(
                    durationMillis = TAB_FADE_DURATION_MS,
                    easing = FastOutSlowInEasing,
                ),
            )
        },
        popEnterTransition = {
            fadeIn(
                animationSpec = tween(
                    durationMillis = TAB_FADE_DURATION_MS,
                    easing = FastOutSlowInEasing,
                ),
            )
        },
        popExitTransition = {
            fadeOut(
                animationSpec = tween(
                    durationMillis = TAB_FADE_DURATION_MS,
                    easing = FastOutSlowInEasing,
                ),
            )
        },
        modifier = modifier
    ) {
        splashScreen(
            onSplashDestination = {
                when (it) {
                    SplashDestination.NavigateToOnboarding -> {
                        navHostController.navigate(OnboardingRoute) {
                            popUpTo(SplashRoute) {
                                inclusive = true
                            }
                        }
                    }

                    SplashDestination.NavigateToHome -> {
                        navHostController.navigate(HomeBaseRoute) {
                            popUpTo(SplashRoute) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        )

        onboardingScreen(
            onOnboardingDestination = {
                when (it) {
                    OnboardingDestination.NavigateToHome -> {
                        navHostController.navigate(HomeBaseRoute) {
                            popUpTo(OnboardingRoute) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        )

        homeSection(
            bottomBarPadding = bottomBarPadding,
            onHomeDestination = { destination ->
                when (destination) {
                    HomeDestination.NavigateToAddTransaction -> {
                        navHostController.navigateToActivityManage()
                    }

                    is HomeDestination.NavigateToTransactionDetail -> {
                        navHostController.navigateToActivityDetail(
                            transactionId = destination.transactionId,
                        )
                    }

                    HomeDestination.NavigateToActivity -> {
                        navHostController.navigateToBottomNavTab(ActivityRoute)
                    }

                    HomeDestination.NavigateToBudget -> {
                        navHostController.navigateToBottomNavTab(BudgetRoute)
                    }

                    HomeDestination.NavigateToBudgetHistory -> {
                        navHostController.navigateToBudgetHistory()
                    }

                    HomeDestination.NavigateToReport -> {
                        navHostController.navigateToBottomNavTab(ReportRoute)
                    }

                    HomeDestination.NavigateToSettings -> {
                        navHostController.navigateToSetting()
                    }
                }
            },
            settingDestination = {
                settingScreen(
                    onSettingDestination = { destination ->
                        when (destination) {
                            SettingDestination.NavigateBack -> {
                                navHostController.popBackStack()
                            }

                            SettingDestination.NavigateToManageCategory -> {
                                navHostController.navigateToCategory()
                            }
                        }
                    },
                )
            },
        )

        activityScreen(
            bottomBarPadding = bottomBarPadding,
            onActivityDestination = {
                when (it) {
                    ActivityDestination.NavigateToAddTransaction -> {
                        navHostController.navigateToActivityManage()
                    }

                    is ActivityDestination.NavigateToTransactionDetail -> {
                        navHostController.navigateToActivityDetail(
                            transactionId = it.transactionId,
                        )
                    }
                }
            },
        )

        activityDetailScreen(
            onActivityDetailDestination = {
                when (it) {
                    ActivityDetailDestination.NavigateBack -> {
                        navHostController.popBackStack()
                    }

                    is ActivityDetailDestination.NavigateToEditTransaction -> {
                        navHostController.navigateToActivityManage(
                            transactionId = it.transactionId,
                        )
                    }
                }
            },
        )

        activityManageScreen(
            onActivityManageDestination = {
                when (it) {
                    ActivityManageDestination.NavigateBack -> {
                        navHostController.popBackStack()
                    }

                    ActivityManageDestination.NavigateToAddCategory -> {
                        navHostController.navigateToCategory()
                    }
                }
            },
        )

        budgetScreen(
            bottomBarPadding = bottomBarPadding,
            onBudgetDestination = {
                when (it) {
                    BudgetDestination.NavigateToAddBudget -> {
                        navHostController.navigateToBudgetManage()
                    }

                    BudgetDestination.NavigateToBulkAddBudget -> {
                        navHostController.navigateToBudgetBulkManage()
                    }

                    is BudgetDestination.NavigateToEditBudget -> {
                        navHostController.navigateToBudgetManage(
                            budgetId = it.budgetId,
                        )
                    }

                    BudgetDestination.NavigateToHistory -> {
                        navHostController.navigateToBudgetHistory()
                    }

                    BudgetDestination.NavigateToManageCategory -> {
                        navHostController.navigateToCategory()
                    }
                }
            },
        )

        budgetManageScreen(
            onBudgetManageDestination = {
                when (it) {
                    BudgetManageDestination.NavigateBack -> {
                        navHostController.popBackStack()
                    }

                    BudgetManageDestination.NavigateToAddCategory -> {
                        navHostController.popBackStack()
                        navHostController.navigateToCategory()
                    }

                    is BudgetManageDestination.NavigateToRecordIncome -> {
                        navHostController.navigateToActivityManage(
                            initialType = TypeCategory.INCOME.name,
                            initialDateRaw = it.initialDateRaw,
                        )
                    }
                }
            },
        )

        budgetBulkManageScreen(
            onDestination = {
                when (it) {
                    BudgetBulkManageDestination.NavigateBack -> {
                        if (navHostController.currentDestination?.hasRoute<BudgetBulkManageRoute>() == true) {
                            navHostController.popBackStack()
                        }
                    }

                    BudgetBulkManageDestination.NavigateToAddCategory -> {
                        navHostController.navigateToCategory()
                    }

                    is BudgetBulkManageDestination.NavigateToRecordIncome -> {
                        navHostController.navigateToActivityManage(
                            initialType = TypeCategory.INCOME.name,
                            initialDateRaw = it.initialDateRaw,
                            navOptions = navOptions {
                                launchSingleTop = true
                            },
                        )
                    }
                }
            },
        )

        categoryScreen(
            onCategoryDestination = { destination ->
                when (destination) {
                    CategoryDestination.NavigateBack -> {
                        navHostController.popBackStack()
                    }
                }
            },
        )

        budgetHistoryScreen(
            onBudgetHistoryDestination = {
                when (it) {
                    BudgetHistoryDestination.NavigateBack -> {
                        navHostController.popBackStack()
                    }
                }
            },
        )

        reportScreen(
            bottomBarPadding = bottomBarPadding,
            onReportDestination = {
                when (it) {
                    ReportDestination.NavigateToBudget -> {
                        navHostController.navigateToBottomNavTab(BudgetRoute)
                    }
                }
            },
        )
    }
}
