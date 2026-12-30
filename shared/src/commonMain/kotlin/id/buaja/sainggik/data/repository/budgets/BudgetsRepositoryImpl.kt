package id.buaja.sainggik.data.repository.budgets

import id.buaja.sainggik.data.repository.budgets.mapper.asArchivedBudgetCyclesDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetCycleAllocationsDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetCyclesDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetExceedingDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetPeriodRangeDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetSummaryCategoriesDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgets
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetsGroupDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asBudgetsSummaryGroupDomainModel
import id.buaja.sainggik.data.repository.budgets.mapper.asUpdateBudgets
import id.buaja.sainggik.data.source.budgets.BudgetsLocalDataSource
import id.buaja.sainggik.domain.model.budgets.ArchivedBudgetCycle
import id.buaja.sainggik.domain.model.budgets.Budget
import id.buaja.sainggik.domain.model.budgets.BudgetCycleAllocation
import id.buaja.sainggik.domain.model.budgets.BudgetExceeding
import id.buaja.sainggik.domain.model.budgets.BudgetGroup
import id.buaja.sainggik.domain.model.budgets.BudgetPeriodRange
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryGroup
import id.buaja.sainggik.domain.model.budgets.BudgetUpdateParam
import id.buaja.sainggik.domain.model.budgets.BudgetsParam
import id.buaja.sainggik.domain.repository.BudgetsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BudgetsRepositoryImpl(
    private val budgetsLocalDataSource: BudgetsLocalDataSource
) : BudgetsRepository {
    override suspend fun setBudget(param: BudgetsParam): Long {
        return budgetsLocalDataSource.insertBudget(
            budgets = param.asBudgets()
        )
    }

    override fun getAllBudgetsWithCategory(): Flow<List<BudgetGroup>> {
        return budgetsLocalDataSource.getAllBudgetsWithCategory()
            .map {
                it.asBudgetsGroupDomainModel()
            }
    }

    override fun getBudgetSummaries(): Flow<List<BudgetSummaryGroup>> {
        return budgetsLocalDataSource.getBudgetSummaries()
            .map {
                it.asBudgetsSummaryGroupDomainModel()
            }
    }

    override suspend fun getAllBudgetCycles(): List<ArchivedBudgetCycle> {
        return budgetsLocalDataSource.getAllBudgetCycles()
            .asBudgetCyclesDomainModel()
    }

    override suspend fun getArchivedBudgetCycles(referenceDate: String): List<ArchivedBudgetCycle> {
        return budgetsLocalDataSource.getArchivedBudgetCycles(
            referenceDate = referenceDate,
        ).asArchivedBudgetCyclesDomainModel()
    }

    override suspend fun getBudgetSummaryByPeriod(
        startDate: String,
        endDate: String,
    ): List<BudgetSummaryCategory> {
        return budgetsLocalDataSource.getBudgetSummaryByPeriod(
            startDate = startDate,
            endDate = endDate,
        ).asBudgetSummaryCategoriesDomainModel()
    }

    override suspend fun getLatestActiveBudgetPeriod(referenceDate: String): BudgetPeriodRange? {
        return budgetsLocalDataSource.getLatestActiveBudgetPeriod(
            referenceDate = referenceDate,
        )?.asBudgetPeriodRangeDomainModel()
    }

    override suspend fun getBudgetById(id: Long): Budget {
        return budgetsLocalDataSource.getBudgetById(
            id = id
        ).asBudgetDomainModel()
    }

    override suspend fun getOverlappingBudgetCategoryIds(
        startDate: String,
        endDate: String,
    ): Set<Long> {
        return budgetsLocalDataSource.getOverlappingBudgetCategoryIds(
            startDate = startDate,
            endDate = endDate,
        ).toSet()
    }

    override fun getOverlappingBudgetsByPeriod(
        startDate: String,
        endDate: String,
    ): Flow<List<BudgetCycleAllocation>> {
        return budgetsLocalDataSource.getOverlappingBudgetsByPeriod(
            startDate = startDate,
            endDate = endDate,
        ).map {
            it.asBudgetCycleAllocationsDomainModel()
        }
    }

    override suspend fun deleteBudget(id: Long) {
        budgetsLocalDataSource.deleteBudget(
            id = id
        )
    }

    override suspend fun deleteAllBudgets() {
        budgetsLocalDataSource.deleteAllBudgets()
    }

    override suspend fun editBudget(param: BudgetUpdateParam) {
        budgetsLocalDataSource.editBudget(
            budgets = param.asUpdateBudgets()
        )
    }

    override fun getBudgetsExceedingThreshold(threshold: Double): Flow<List<BudgetExceeding>> {
        return budgetsLocalDataSource.getBudgetsExceedingThreshold(
            threshold = threshold
        ).map {
            it.asBudgetExceedingDomainModel()
        }
    }
}
