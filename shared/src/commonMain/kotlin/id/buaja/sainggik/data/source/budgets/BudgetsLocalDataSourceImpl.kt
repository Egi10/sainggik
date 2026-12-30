package id.buaja.sainggik.data.source.budgets

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import id.buaja.sainggik.core.utils.DispatcherProvider
import id.buaja.sainggik.data.Budgets
import id.buaja.sainggik.data.BudgetsQueries
import id.buaja.sainggik.data.GetBudgetsExceedingThreshold
import id.buaja.sainggik.data.SelectAllBudgetCycles
import id.buaja.sainggik.data.SelectAllBudgetsWithCategory
import id.buaja.sainggik.data.SelectArchivedBudgetCycles
import id.buaja.sainggik.data.SelectBudgetSummary
import id.buaja.sainggik.data.SelectBudgetSummaryByPeriod
import id.buaja.sainggik.data.SelectLatestActiveBudgetPeriod
import id.buaja.sainggik.data.SelectOverlappingBudgetsByPeriod
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class BudgetsLocalDataSourceImpl(
    private val budgetsQueries: BudgetsQueries,
    private val dispatcherProvider: DispatcherProvider
) : BudgetsLocalDataSource {
    override suspend fun insertBudget(budgets: Budgets): Long = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.insertBudget(
            id = null,
            category_id = budgets.category_id,
            start_date = budgets.start_date,
            end_date = budgets.end_date,
            amount_limit = budgets.amount_limit,
            created_at = budgets.created_at,
            updated_at = budgets.updated_at,
            warning_threshold = budgets.warning_threshold,
        )
    }

    override fun getAllBudgetsWithCategory(): Flow<List<SelectAllBudgetsWithCategory>> {
        return budgetsQueries.selectAllBudgetsWithCategory()
            .asFlow()
            .mapToList(context = dispatcherProvider.io)
    }

    override fun getBudgetSummaries(): Flow<List<SelectBudgetSummary>> {
        return budgetsQueries.selectBudgetSummary()
            .asFlow()
            .mapToList(context = dispatcherProvider.io)
    }

    override suspend fun getAllBudgetCycles(): List<SelectAllBudgetCycles> =
        withContext(dispatcherProvider.io) {
            return@withContext budgetsQueries.selectAllBudgetCycles().executeAsList()
        }

    override suspend fun getArchivedBudgetCycles(
        referenceDate: String,
    ): List<SelectArchivedBudgetCycles> = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.selectArchivedBudgetCycles(
            referenceDate = referenceDate,
        ).executeAsList()
    }

    override suspend fun getBudgetSummaryByPeriod(
        startDate: String,
        endDate: String,
    ): List<SelectBudgetSummaryByPeriod> = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.selectBudgetSummaryByPeriod(
            startDate = startDate,
            endDate = endDate,
        ).executeAsList()
    }

    override suspend fun getLatestActiveBudgetPeriod(
        referenceDate: String,
    ): SelectLatestActiveBudgetPeriod? = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.selectLatestActiveBudgetPeriod(
            referenceDate = referenceDate,
        ).executeAsOneOrNull()
    }

    override suspend fun getBudgetById(id: Long): Budgets = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.selectBudgetById(
            budgetId = id
        ).executeAsOne()
    }

    override suspend fun getOverlappingBudgetCategoryIds(
        startDate: String,
        endDate: String,
    ): List<Long> = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.selectOverlappingBudgetCategoryIds(
            startDate = startDate,
            endDate = endDate,
        ).executeAsList()
    }

    override fun getOverlappingBudgetsByPeriod(
        startDate: String,
        endDate: String,
    ): Flow<List<SelectOverlappingBudgetsByPeriod>> {
        return budgetsQueries.selectOverlappingBudgetsByPeriod(
            startDate = startDate,
            endDate = endDate,
        ).asFlow().mapToList(context = dispatcherProvider.io)
    }

    override suspend fun deleteBudget(id: Long): Long = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.deleteBudget(
            id = id
        )
    }

    override suspend fun deleteAllBudgets(): Long = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.deleteAllBudgets()
    }

    override suspend fun editBudget(budgets: Budgets): Long = withContext(dispatcherProvider.io) {
        return@withContext budgetsQueries.updateBudget(
            categoryId = budgets.category_id,
            startDate = budgets.start_date,
            endDate = budgets.end_date,
            amountLimit = budgets.amount_limit,
            warningThreshold = budgets.warning_threshold,
            updatedAt = budgets.updated_at,
            id = budgets.id,
        )
    }

    override fun getBudgetsExceedingThreshold(threshold: Double): Flow<List<GetBudgetsExceedingThreshold>> {
        return budgetsQueries.getBudgetsExceedingThreshold(
            thresholdPercent = threshold
        ).asFlow().mapToList(dispatcherProvider.io)
    }
}
