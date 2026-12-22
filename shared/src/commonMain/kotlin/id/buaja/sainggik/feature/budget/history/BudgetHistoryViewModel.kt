package id.buaja.sainggik.feature.budget.history

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.budgets.BudgetComparisonSource
import id.buaja.sainggik.domain.usecase.budgets.GetArchivedBudgetCyclesUseCase
import id.buaja.sainggik.domain.usecase.budgets.GetBudgetHistoryUseCase
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryIntent
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistorySideEffect
import id.buaja.sainggik.feature.budget.history.contract.BudgetHistoryState
import id.buaja.sainggik.feature.budget.history.contract.toUiCycle
import id.buaja.sainggik.feature.budget.history.contract.toUiCycleOption
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class BudgetHistoryViewModel(
    private val getArchivedBudgetCyclesUseCase: GetArchivedBudgetCyclesUseCase,
    private val getBudgetHistoryUseCase: GetBudgetHistoryUseCase,
) : BaseViewModel<BudgetHistoryState, BudgetHistorySideEffect>(
    initialState = BudgetHistoryState.Loading,
) {
    private var loadJob: Job? = null
    private var detailJob: Job? = null

    fun onIntent(intent: BudgetHistoryIntent) {
        when (intent) {
            BudgetHistoryIntent.Init -> {
                loadHistory()
            }

            BudgetHistoryIntent.OnBackClick -> {
                sideEffect { BudgetHistorySideEffect.NavigateBack }
            }

            BudgetHistoryIntent.OnRetryClick -> {
                loadHistory()
            }

            BudgetHistoryIntent.OnPreviousCycleClick -> {
                stepCycle(delta = 1)
            }

            BudgetHistoryIntent.OnNextCycleClick -> {
                stepCycle(delta = -1)
            }

            BudgetHistoryIntent.OnOpenCyclePickerClick -> {
                openCyclePicker()
            }

            is BudgetHistoryIntent.OnSelectPickerYear -> {
                selectPickerYear(year = intent.year)
            }

            is BudgetHistoryIntent.OnSelectCycle -> {
                selectCycle(cycleId = intent.cycleId)
            }
        }
    }

    private fun loadHistory() {
        loadJob?.cancel()
        detailJob?.cancel()
        loadJob = viewModelScope.launch {
            updateState { BudgetHistoryState.Loading }

            when (val archiveResult = getArchivedBudgetCyclesUseCase.invoke()) {
                is Result.Error -> {
                    updateState {
                        BudgetHistoryState.Error(
                            message = archiveResult.exception.message ?: "",
                        )
                    }
                }

                is Result.Success -> {
                    val archive = archiveResult.data
                    val cycleOptions = archive.cycles.map { it.toUiCycleOption() }
                    if (cycleOptions.isEmpty()) {
                        updateState { BudgetHistoryState.Empty }
                        return@launch
                    }

                    val activePeriod = archive.activePeriod?.let {
                        BudgetHistoryState.Content.PeriodRange(
                            startDate = it.startDate,
                            endDate = it.endDate,
                        )
                    }

                    loadCycleDetail(
                        targetIndex = 0,
                        cycles = cycleOptions,
                        activePeriod = activePeriod,
                    )
                }

                Result.Loading -> Unit
            }
        }
    }

    private fun openCyclePicker() = intent {
        val content = state as? BudgetHistoryState.Content ?: return@intent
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

        postSideEffect(BudgetHistorySideEffect.ShowCyclePickerBottomSheet)
    }

    private fun selectPickerYear(year: Int) {
        updateState {
            val content = this as? BudgetHistoryState.Content ?: return@updateState this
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

    private fun stepCycle(delta: Int) = intent {
        val content = state as? BudgetHistoryState.Content ?: return@intent
        val nextIndex = (content.selectedIndex + delta).coerceIn(0, content.cycles.lastIndex)
        if (nextIndex == content.selectedIndex) return@intent

        val nextYear = content.cycles[nextIndex].year
        reduce {
            content.copy(
                selectedIndex = nextIndex,
                selectedPickerYear = nextYear,
                pickerCycles = filterCyclesByYear(
                    cycles = content.cycles,
                    year = nextYear,
                ),
            )
        }

        loadCycleDetail(
            targetIndex = nextIndex,
            cycles = content.cycles,
            activePeriod = content.activePeriod,
        )
    }

    private fun selectCycle(cycleId: String) = intent {
        val content = state as? BudgetHistoryState.Content ?: return@intent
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
            activePeriod = content.activePeriod,
        )
    }

    private fun loadCycleDetail(
        targetIndex: Int,
        cycles: List<BudgetHistoryState.Content.CycleOption>,
        activePeriod: BudgetHistoryState.Content.PeriodRange?,
    ) {
        val targetOption = cycles.getOrNull(targetIndex) ?: return
        val comparisonTarget = resolveComparisonTarget(
            selectedIndex = targetIndex,
            cycles = cycles,
            activePeriod = activePeriod,
        )

        detailJob?.cancel()
        detailJob = viewModelScope.launch {
            when (
                val result = getBudgetHistoryUseCase.invoke(
                    startDate = targetOption.rawStartDate,
                    endDate = targetOption.rawEndDate,
                    compareStartDate = comparisonTarget?.startDate,
                    compareEndDate = comparisonTarget?.endDate,
                    comparisonSource = comparisonTarget?.source,
                )
            ) {
                is Result.Success -> {
                    val cycle = result.data.toUiCycle()
                    val selectedYear = targetOption.year
                    updateState {
                        val content = this as? BudgetHistoryState.Content
                        if ((content != null) && (content.selectedIndex != targetIndex)) {
                            return@updateState content
                        }

                        val pickerYears = content?.pickerYears ?: cycles
                            .asSequence()
                            .map { it.year }
                            .distinct()
                            .sortedDescending()
                            .toList()

                        BudgetHistoryState.Content(
                            cycles = cycles,
                            selectedIndex = targetIndex,
                            selectedCycle = cycle,
                            activePeriod = activePeriod,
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
                        BudgetHistoryState.Error(
                            message = result.exception.message ?: "",
                        )
                    }
                }

                Result.Loading -> Unit
            }
        }
    }

    private fun resolveComparisonTarget(
        selectedIndex: Int,
        cycles: List<BudgetHistoryState.Content.CycleOption>,
        activePeriod: BudgetHistoryState.Content.PeriodRange?,
    ): ComparisonTarget? {
        return when {
            selectedIndex == 0 && activePeriod != null -> {
                ComparisonTarget(
                    startDate = activePeriod.startDate,
                    endDate = activePeriod.endDate,
                    source = BudgetComparisonSource.ACTIVE_CYCLE,
                )
            }

            selectedIndex + 1 < cycles.size -> {
                val olderCycle = cycles[selectedIndex + 1]
                ComparisonTarget(
                    startDate = olderCycle.rawStartDate,
                    endDate = olderCycle.rawEndDate,
                    source = BudgetComparisonSource.PREVIOUS_CYCLE,
                )
            }

            selectedIndex - 1 >= 0 -> {
                val newerCycle = cycles[selectedIndex - 1]
                ComparisonTarget(
                    startDate = newerCycle.rawStartDate,
                    endDate = newerCycle.rawEndDate,
                    source = BudgetComparisonSource.NEXT_CYCLE,
                )
            }

            else -> null
        }
    }

    private fun filterCyclesByYear(
        cycles: List<BudgetHistoryState.Content.CycleOption>,
        year: Int?,
    ): List<BudgetHistoryState.Content.CycleOption> {
        return if (year == null) {
            cycles
        } else {
            cycles.filter { it.year == year }
        }
    }

    private data class ComparisonTarget(
        val startDate: String,
        val endDate: String,
        val source: BudgetComparisonSource,
    )
}
