package id.buaja.sainggik.domain.usecase.report

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.report.ReportArchive
import id.buaja.sainggik.domain.model.report.ReportCycleOption
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.usecase.budgets.formatBudgetPeriodLabel
import id.buaja.sainggik.domain.usecase.budgets.formatBudgetShortMonthLabel
import id.buaja.sainggik.domain.usecase.budgets.parseBudgetCycleYear
import kotlinx.datetime.LocalDate

class GetReportCyclesUseCase(
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Result<ReportArchive> {
        return executeWithResult {
            val allCycles = budgetsRepository.getAllBudgetCycles()
            if (allCycles.isEmpty()) {
                return@executeWithResult ReportArchive(
                    cycles = emptyList(),
                )
            }

            val referenceDateStr = DateTimeHelper.formatDate(
                date = referenceDate,
                outputFormat = DateTimeHelper.Formats.DATE,
            )
            val activePeriod = budgetsRepository.getLatestActiveBudgetPeriod(
                referenceDate = referenceDateStr,
            )

            val cycleOptions = allCycles.map { cycle ->
                val isActive = if (activePeriod != null) {
                    cycle.rawStartDate == activePeriod.startDate &&
                        cycle.rawEndDate == activePeriod.endDate
                } else {
                    cycle.rawEndDate >= referenceDateStr
                }

                ReportCycleOption(
                    periodLabel = formatBudgetPeriodLabel(
                        rawStartDate = cycle.rawStartDate,
                        rawEndDate = cycle.rawEndDate,
                    ),
                    shortMonthLabel = formatBudgetShortMonthLabel(
                        rawStartDate = cycle.rawStartDate,
                        rawEndDate = cycle.rawEndDate,
                    ),
                    rawStartDate = cycle.rawStartDate,
                    rawEndDate = cycle.rawEndDate,
                    year = parseBudgetCycleYear(
                        rawStartDate = cycle.rawStartDate,
                        rawEndDate = cycle.rawEndDate,
                    ),
                    totalSpent = cycle.totalSpent,
                    totalLimit = cycle.totalLimit,
                    totalRemaining = cycle.totalLimit - cycle.totalSpent,
                    isActive = isActive,
                )
            }

            ReportArchive(
                cycles = cycleOptions,
            )
        }
    }
}
