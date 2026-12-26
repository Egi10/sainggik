package id.buaja.sainggik.feature.report.contract

sealed interface ReportSideEffect {
    data object ShowCyclePickerBottomSheet : ReportSideEffect
    data object NavigateToBudget : ReportSideEffect
}
