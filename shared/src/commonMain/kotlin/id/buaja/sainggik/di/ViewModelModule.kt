package id.buaja.sainggik.di

import id.buaja.sainggik.feature.activity.detail.ActivityDetailViewModel
import id.buaja.sainggik.feature.activity.main.ActivityViewModel
import id.buaja.sainggik.feature.activity.manage.ActivityManageViewModel
import id.buaja.sainggik.feature.budget.bulk.BudgetBulkManageViewModel
import id.buaja.sainggik.feature.budget.history.BudgetHistoryViewModel
import id.buaja.sainggik.feature.budget.main.BudgetViewModel
import id.buaja.sainggik.feature.budget.manage.BudgetManageViewModel
import id.buaja.sainggik.feature.category.CategoryViewModel
import id.buaja.sainggik.feature.home.HomeViewModel
import id.buaja.sainggik.feature.onboarding.OnboardingViewModel
import id.buaja.sainggik.feature.report.ReportViewModel
import id.buaja.sainggik.feature.setting.SettingViewModel
import id.buaja.sainggik.feature.splash.SplashViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::SplashViewModel)
    viewModelOf(::OnboardingViewModel)

    viewModelOf(::HomeViewModel)
    viewModelOf(::ActivityViewModel)
    viewModelOf(::ActivityDetailViewModel)
    viewModelOf(::ActivityManageViewModel)
    viewModelOf(::BudgetViewModel)
    viewModelOf(::BudgetManageViewModel)
    viewModelOf(::BudgetBulkManageViewModel)
    viewModelOf(::BudgetHistoryViewModel)
    viewModelOf(::ReportViewModel)
    viewModelOf(::SettingViewModel)
    viewModelOf(::CategoryViewModel)
}
