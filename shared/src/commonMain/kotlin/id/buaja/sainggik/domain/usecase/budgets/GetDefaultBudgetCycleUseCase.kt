package id.buaja.sainggik.domain.usecase.budgets

import id.buaja.sainggik.core.datetime.CyclePeriod
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.executeWithResult
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.datetime.LocalDate

class GetDefaultBudgetCycleUseCase(
    private val configurationRepository: ConfigurationRepository,
) {
    suspend operator fun invoke(
        referenceDate: LocalDate = DateTimeHelper.getCurrentLocalDate(),
    ): Result<CyclePeriod> {
        return executeWithResult {
            val payday = configurationRepository.getPayday()
            DateTimeHelper.getActiveCyclePeriod(
                payday = payday,
                referenceDate = referenceDate,
            )
        }
    }
}
