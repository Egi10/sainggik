package id.buaja.sainggik.di

import id.buaja.sainggik.feature.activity.detail.ActivityDetailViewModel
import id.buaja.sainggik.feature.activity.main.ActivityViewModel
import id.buaja.sainggik.feature.activity.manage.ActivityManageViewModel
import id.buaja.sainggik.feature.budget.history.BudgetHistoryViewModel
import id.buaja.sainggik.feature.budget.main.BudgetViewModel
import id.buaja.sainggik.feature.budget.manage.BudgetManageViewModel
import id.buaja.sainggik.feature.category.CategoryManageViewModel
import id.buaja.sainggik.feature.home.HomeViewModel
import id.buaja.sainggik.feature.onboarding.OnboardingViewModel
import id.buaja.sainggik.feature.planning.budget.list.ListBudgetViewModel
import id.buaja.sainggik.feature.planning.budget.manage.ManageBudgetViewModel
import id.buaja.sainggik.feature.planning.category.CategoryViewModel
import id.buaja.sainggik.feature.planning.main.PlanningViewModel
import id.buaja.sainggik.feature.planning.summary.BudgetSummaryViewModel
import id.buaja.sainggik.feature.report.ReportViewModel
import id.buaja.sainggik.feature.saving.main.SavingViewModel
import id.buaja.sainggik.feature.setting.SettingViewModel
import id.buaja.sainggik.feature.splash.SplashViewModel
import id.buaja.sainggik.feature.transactions.main.TransactionsViewModel
import id.buaja.sainggik.feature.transactions.manage.ManageTransactionViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::SplashViewModel)
    viewModelOf(::OnboardingViewModel)

    viewModelOf(::SavingViewModel)
    viewModelOf(::PlanningViewModel)
    viewModelOf(::CategoryViewModel)

    viewModelOf(::TransactionsViewModel)
    viewModelOf(::ManageTransactionViewModel)

    viewModelOf(::ManageBudgetViewModel)
    viewModelOf(::BudgetSummaryViewModel)
    viewModelOf(::ListBudgetViewModel)

    viewModelOf(::HomeViewModel)
    viewModelOf(::ActivityViewModel)
    viewModelOf(::ActivityDetailViewModel)
    viewModelOf(::ActivityManageViewModel)
    viewModelOf(::BudgetViewModel)
    viewModelOf(::BudgetManageViewModel)
    viewModelOf(::BudgetHistoryViewModel)
    viewModelOf(::ReportViewModel)
    viewModelOf(::SettingViewModel)
    viewModelOf(::CategoryManageViewModel)
}