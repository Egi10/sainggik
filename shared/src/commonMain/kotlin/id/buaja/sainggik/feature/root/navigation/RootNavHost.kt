package id.buaja.sainggik.feature.root.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import id.buaja.sainggik.feature.activity.navigation.ActivityDestination
import id.buaja.sainggik.feature.activity.navigation.ActivityDetailDestination
import id.buaja.sainggik.feature.activity.navigation.ActivityManageDestination
import id.buaja.sainggik.feature.activity.navigation.ActivityRoute
import id.buaja.sainggik.feature.activity.navigation.activityDetailScreen
import id.buaja.sainggik.feature.activity.navigation.activityManageScreen
import id.buaja.sainggik.feature.activity.navigation.activityScreen
import id.buaja.sainggik.feature.activity.navigation.navigateToActivityDetail
import id.buaja.sainggik.feature.activity.navigation.navigateToActivityManage
import id.buaja.sainggik.feature.budget.navigation.BudgetDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetHistoryDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetManageDestination
import id.buaja.sainggik.feature.budget.navigation.BudgetRoute
import id.buaja.sainggik.feature.budget.navigation.budgetHistoryScreen
import id.buaja.sainggik.feature.budget.navigation.budgetManageScreen
import id.buaja.sainggik.feature.budget.navigation.budgetScreen
import id.buaja.sainggik.feature.budget.navigation.navigateToBudgetHistory
import id.buaja.sainggik.feature.budget.navigation.navigateToBudgetManage
import id.buaja.sainggik.feature.category.navigation.CategoryDestination
import id.buaja.sainggik.feature.category.navigation.categoryScreen
import id.buaja.sainggik.feature.category.navigation.navigateToCategory
import id.buaja.sainggik.feature.home.navigation.HomeBaseRoute
import id.buaja.sainggik.feature.home.navigation.HomeDestination
import id.buaja.sainggik.feature.home.navigation.homeSection
import id.buaja.sainggik.feature.onboarding.navigation.OnboardingDestination
import id.buaja.sainggik.feature.onboarding.navigation.OnboardingRoute
import id.buaja.sainggik.feature.onboarding.navigation.onboardingScreen
import id.buaja.sainggik.feature.planning.budget.manage.navigation.ManageBudgetDestination
import id.buaja.sainggik.feature.planning.budget.manage.navigation.navigateToManageBudget
import id.buaja.sainggik.feature.planning.main.navigation.PlanningDestination
import id.buaja.sainggik.feature.planning.main.navigation.planningSection
import id.buaja.sainggik.feature.report.navigation.ReportDestination
import id.buaja.sainggik.feature.report.navigation.ReportRoute
import id.buaja.sainggik.feature.report.navigation.reportScreen
import id.buaja.sainggik.feature.saving.navigation.SavingDestination
import id.buaja.sainggik.feature.saving.navigation.navigateToSavingHistory
import id.buaja.sainggik.feature.saving.navigation.savingSection
import id.buaja.sainggik.feature.setting.navigation.SettingDestination
import id.buaja.sainggik.feature.setting.navigation.navigateToSetting
import id.buaja.sainggik.feature.setting.navigation.settingScreen
import id.buaja.sainggik.feature.splash.navigation.SplashDestination
import id.buaja.sainggik.feature.splash.navigation.SplashRoute
import id.buaja.sainggik.feature.splash.navigation.splashScreen
import id.buaja.sainggik.feature.transactions.main.navigation.TransactionsDestination
import id.buaja.sainggik.feature.transactions.main.navigation.transactionsSection
import id.buaja.sainggik.feature.transactions.manage.navigation.ManageTransactionsDestination
import id.buaja.sainggik.feature.transactions.manage.navigation.navigateToManageTransaction

@Composable
fun RootNavHost(
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navHostController,
        startDestination = SplashRoute,
        enterTransition = { fadeIn() },
        exitTransition = { fadeOut() },
        popEnterTransition = { fadeIn() },
        popExitTransition = { fadeOut() },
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
                        navHostController.navigate(ActivityRoute) {
                            popUpTo(navHostController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }

                    HomeDestination.NavigateToBudget -> {
                        navHostController.navigate(BudgetRoute) {
                            popUpTo(navHostController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }

                    HomeDestination.NavigateToBudgetHistory -> {
                        navHostController.navigateToBudgetHistory()
                    }

                    HomeDestination.NavigateToReport -> {
                        navHostController.navigate(ReportRoute) {
                            popUpTo(navHostController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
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
            onBudgetDestination = {
                when (it) {
                    BudgetDestination.NavigateToAddBudget -> {
                        navHostController.navigateToBudgetManage()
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
            onReportDestination = {
                when (it) {
                    ReportDestination.NavigateToBudget -> {
                        navHostController.navigate(BudgetRoute) {
                            popUpTo(navHostController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            },
        )

        transactionsSection(
            onTransactionsDestination = {
                when (it) {
                    TransactionsDestination.NavigateToAddTransaction -> {
                        navHostController.navigateToManageTransaction()
                    }

                    is TransactionsDestination.NavigateToEditTransaction -> {
                        navHostController.navigateToManageTransaction(
                            transactionId = it.transactionId
                        )
                    }
                }
            },
            onManageTransactionsDestination = {
                when (it) {
                    ManageTransactionsDestination.NavigationBack -> {
                        navHostController.popBackStack()
                    }
                }
            }
        )

        savingSection(
            onSavingDestination = {
                when (it) {
                    is SavingDestination.NavigateToDetail -> {
                        navHostController.navigateToSavingHistory()
                    }
                }
            }
        )

        planningSection(
            onPlanningDestination = {
                when (it) {
                    is PlanningDestination.NavigationToManageBudget -> {
                        navHostController.navigateToManageBudget(
                            budgetId = it.budgetId
                        )
                    }
                }
            },
            onManageBudgetDestination = {
                when (it) {
                    ManageBudgetDestination.NavigationBack -> {
                        navHostController.popBackStack()
                    }
                }
            }
        )
    }
}