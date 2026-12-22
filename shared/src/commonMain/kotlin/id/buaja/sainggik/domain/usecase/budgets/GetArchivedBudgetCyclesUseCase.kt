package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.datetime.SainggikMonthNames
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.model.budgets.BudgetHistoryArchive
import id.buaja.sainggik.domain.model.budgets.BudgetHistoryCycleOption
import id.buaja.sainggik.domain.repository.BudgetsRepository
import kotlinx.datetime.LocalDate

class GetArchivedBudgetCyclesUseCase(
    private val budgetsRepository: BudgetsRepository,
) {
    suspend operator fun invoke(
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Result<BudgetHistoryArchive> {
        return executeWithResult {
            val referenceDateStr = DateTimeHelper.formatDate(
                date = referenceDate,
                outputFormat = DateTimeHelper.Formats.DATE,
            )

            val archivedCycles = budgetsRepository.getArchivedBudgetCycles(
                referenceDate = referenceDateStr,
            )

            if (archivedCycles.isEmpty()) {
                return@executeWithResult BudgetHistoryArchive(
                    activePeriod = null,
                    cycles = emptyList(),
                )
            }

            val activePeriod = budgetsRepository.getLatestActiveBudgetPeriod(
                referenceDate = referenceDateStr,
            )

            val cycleOptions = archivedCycles.map { cycle ->
                BudgetHistoryCycleOption(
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
                )
            }

            BudgetHistoryArchive(
                activePeriod = activePeriod,
                cycles = cycleOptions,
            )
        }
    }
}

internal fun formatBudgetPeriodLabel(
    rawStartDate: String,
    rawEndDate: String,
): String {
    val startLocalDate = DateTimeHelper.parseToLocalDateOrNull(
        date = rawStartDate,
        format = DateTimeHelper.Formats.DATE,
    )
    val endLocalDate = DateTimeHelper.parseToLocalDateOrNull(
        date = rawEndDate,
        format = DateTimeHelper.Formats.DATE,
    )

    if (startLocalDate == null || endLocalDate == null) {
        return "$rawStartDate – $rawEndDate"
    }

    val startLabel = if (startLocalDate.year == endLocalDate.year) {
        DateTimeHelper.formatDate(
            date = startLocalDate,
            outputFormat = DateTimeHelper.Formats.DAY_MONT,
        )
    } else {
        DateTimeHelper.formatDate(
            date = startLocalDate,
            outputFormat = DateTimeHelper.Formats.DATE_SHORT,
        )
    }
    val endLabel = DateTimeHelper.formatDate(
        date = endLocalDate,
        outputFormat = DateTimeHelper.Formats.DATE_SHORT,
    )

    return "$startLabel – $endLabel"
}

internal fun formatBudgetShortMonthLabel(
    rawStartDate: String,
    rawEndDate: String,
): String {
    val startLocalDate = DateTimeHelper.parseToLocalDateOrNull(
        date = rawStartDate,
        format = DateTimeHelper.Formats.DATE,
    )
    val endLocalDate = DateTimeHelper.parseToLocalDateOrNull(
        date = rawEndDate,
        format = DateTimeHelper.Formats.DATE,
    )

    if (startLocalDate == null || endLocalDate == null) {
        return "$rawStartDate–$rawEndDate"
    }

    val monthNames = SainggikMonthNames.INDONESIAN_ABBREVIATED.names
    val startMonth = monthNames[startLocalDate.month.ordinal]
    val endMonth = monthNames[endLocalDate.month.ordinal]

    return if (startMonth == endMonth) {
        startMonth
    } else {
        "$startMonth–$endMonth"
    }
}

internal fun parseBudgetCycleYear(
    rawStartDate: String,
    rawEndDate: String,
): Int {
    return DateTimeHelper.parseToLocalDateOrNull(
        date = rawEndDate,
        format = DateTimeHelper.Formats.DATE,
    )?.year ?: DateTimeHelper.parseToLocalDateOrNull(
        date = rawStartDate,
        format = DateTimeHelper.Formats.DATE,
    )?.year ?: DateTimeHelper.getCurrentLocalDate().year
}
