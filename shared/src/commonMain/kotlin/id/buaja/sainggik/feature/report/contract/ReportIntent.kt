package id.buaja.sainggik.feature.report.contract

typealias OnReportIntent = (ReportIntent) -> Unit

sealed interface ReportIntent {
    data object Init : ReportIntent
    data object OnRetryClick : ReportIntent
    data object OnOpenCyclePickerClick : ReportIntent
    data class OnSelectPickerYear(val year: Int) : ReportIntent
    data class OnSelectCycle(val cycleId: String) : ReportIntent
    data object OnSetupBudgetClick : ReportIntent
}
