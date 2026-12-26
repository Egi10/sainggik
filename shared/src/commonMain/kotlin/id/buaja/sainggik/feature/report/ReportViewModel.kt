package id.buaja.sainggik.feature.report

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.usecase.report.GetReportCyclesUseCase
import id.buaja.sainggik.domain.usecase.report.GetReportDetailUseCase
import id.buaja.sainggik.feature.report.contract.ReportIntent
import id.buaja.sainggik.feature.report.contract.ReportSideEffect
import id.buaja.sainggik.feature.report.contract.ReportState
import id.buaja.sainggik.feature.report.contract.toUiCycleDetail
import id.buaja.sainggik.feature.report.contract.toUiCycleOption
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class ReportViewModel(
    private val getReportCyclesUseCase: GetReportCyclesUseCase,
    private val getReportDetailUseCase: GetReportDetailUseCase,
) : BaseViewModel<ReportState, ReportSideEffect>(
    initialState = ReportState.Loading,
) {
    private var loadJob: Job? = null
    private var detailJob: Job? = null

    fun onIntent(intent: ReportIntent) {
        when (intent) {
            ReportIntent.Init -> {
                loadReport()
            }

            ReportIntent.OnRetryClick -> {
                loadReport()
            }

            ReportIntent.OnOpenCyclePickerClick -> {
                openCyclePicker()
            }

            is ReportIntent.OnSelectPickerYear -> {
                selectPickerYear(year = intent.year)
            }

            is ReportIntent.OnSelectCycle -> {
                selectCycle(cycleId = intent.cycleId)
            }

            ReportIntent.OnSetupBudgetClick -> {
                sideEffect { ReportSideEffect.NavigateToBudget }
            }
        }
    }

    private fun loadReport() {
        val currentSelectedId = (container.stateFlow.value as? ReportState.Content)
            ?.selectedCycleOption?.id
        val showLoading = container.stateFlow.value !is ReportState.Content

        loadJob?.cancel()
        detailJob?.cancel()
        loadJob = viewModelScope.launch {
            if (showLoading) {
                updateState { ReportState.Loading }
            }

            when (val cyclesResult = getReportCyclesUseCase.invoke()) {
                is Result.Error -> {
                    updateState {
                        ReportState.Error(
                            message = cyclesResult.exception.message ?: "",
                        )
                    }
                }

                is Result.Success -> {
                    val cycles = cyclesResult.data.cycles.map { it.toUiCycleOption() }
                    if (cycles.isEmpty()) {
                        updateState { ReportState.Empty }
                        return@launch
                    }

                    val targetIndex = currentSelectedId
                        ?.let { id -> cycles.indexOfFirst { it.id == id } }
                        ?.takeIf { it >= 0 }
                        ?: 0

                    loadCycleDetail(
                        targetIndex = targetIndex,
                        cycles = cycles,
                    )
                }

                Result.Loading -> Unit
            }
        }
    }

    private fun openCyclePicker() = intent {
        val content = state as? ReportState.Content ?: return@intent
        val selectedYear = content.selectedCycleOption.year

        reduce {
            content.copy(
                selectedPickerYear = selectedYear,
                pickerCycles = filterCyclesByYear(
                    cycles = content.cycles,
                    year = selectedYear,
                ),
            )
        }

        postSideEffect(ReportSideEffect.ShowCyclePickerBottomSheet)
    }

    private fun selectPickerYear(year: Int) {
        updateState {
            val content = this as? ReportState.Content ?: return@updateState this
            if (year !in content.pickerYears) return@updateState content
            content.copy(
                selectedPickerYear = year,
                pickerCycles = filterCyclesByYear(
                    cycles = content.cycles,
                    year = year,
                ),
            )
        }
    }

    private fun selectCycle(cycleId: String) = intent {
        val content = state as? ReportState.Content ?: return@intent
        val targetIndex = content.cycles.indexOfFirst { it.id == cycleId }
        if (targetIndex < 0 || targetIndex == content.selectedIndex) return@intent

        val targetYear = content.cycles[targetIndex].year
        reduce {
            content.copy(
                selectedIndex = targetIndex,
                selectedPickerYear = targetYear,
                pickerCycles = filterCyclesByYear(
                    cycles = content.cycles,
                    year = targetYear,
                ),
            )
        }

        loadCycleDetail(
            targetIndex = targetIndex,
            cycles = content.cycles,
        )
    }

    private fun loadCycleDetail(
        targetIndex: Int,
        cycles: List<ReportState.Content.CycleOption>,
    ) {
        val targetOption = cycles.getOrNull(targetIndex) ?: return
        val previousOption = cycles.getOrNull(targetIndex + 1)

        detailJob?.cancel()
        detailJob = viewModelScope.launch {
            when (
                val result = getReportDetailUseCase.invoke(
                    startDate = targetOption.rawStartDate,
                    endDate = targetOption.rawEndDate,
                    isActive = targetOption.isActive,
                    compareStartDate = previousOption?.rawStartDate,
                    compareEndDate = previousOption?.rawEndDate,
                )
            ) {
                is Result.Success -> {
                    val detail = result.data.toUiCycleDetail()
                    val selectedYear = targetOption.year
                    updateState {
                        val content = this as? ReportState.Content
                        if (content != null && content.selectedIndex != targetIndex &&
                            content.cycles == cycles
                        ) {
                            return@updateState content
                        }

                        val pickerYears = cycles
                            .asSequence()
                            .map { it.year }
                            .distinct()
                            .sortedDescending()
                            .toList()

                        ReportState.Content(
                            cycles = cycles,
                            selectedIndex = targetIndex,
                            detail = detail,
                            pickerYears = pickerYears,
                            selectedPickerYear = selectedYear,
                            pickerCycles = filterCyclesByYear(
                                cycles = cycles,
                                year = selectedYear,
                            ),
                        )
                    }
                }

                is Result.Error -> {
                    updateState {
                        ReportState.Error(
                            message = result.exception.message ?: "",
                        )
                    }
                }

                Result.Loading -> Unit
            }
        }
    }

    private fun filterCyclesByYear(
        cycles: List<ReportState.Content.CycleOption>,
        year: Int?,
    ): List<ReportState.Content.CycleOption> {
        return if (year == null) {
            cycles
        } else {
            cycles.filter { it.year == year }
        }
    }
}
