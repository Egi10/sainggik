package id.buaja.sainggik.data.source.budgets

import id.buaja.sainggik.data.Budgets
import id.buaja.sainggik.data.GetBudgetsExceedingThreshold
import id.buaja.sainggik.data.SelectAllBudgetCycles
import id.buaja.sainggik.data.SelectAllBudgetsWithCategory
import id.buaja.sainggik.data.SelectArchivedBudgetCycles
import id.buaja.sainggik.data.SelectBudgetSummary
import id.buaja.sainggik.data.SelectBudgetSummaryByPeriod
import id.buaja.sainggik.data.SelectLatestActiveBudgetPeriod
import id.buaja.sainggik.data.SelectOverlappingBudgetsByPeriod
import kotlinx.coroutines.flow.Flow

interface BudgetsLocalDataSource {
    suspend fun insertBudget(budgets: Budgets): Long
    fun getAllBudgetsWithCategory(): Flow<List<SelectAllBudgetsWithCategory>>
    fun getBudgetSummaries(): Flow<List<SelectBudgetSummary>>
    suspend fun getAllBudgetCycles(): List<SelectAllBudgetCycles>
    suspend fun getArchivedBudgetCycles(referenceDate: String): List<SelectArchivedBudgetCycles>
    suspend fun getBudgetSummaryByPeriod(
        startDate: String,
        endDate: String,
    ): List<SelectBudgetSummaryByPeriod>
    suspend fun getLatestActiveBudgetPeriod(referenceDate: String): SelectLatestActiveBudgetPeriod?
    suspend fun getBudgetById(id: Long): Budgets
    suspend fun getOverlappingBudgetCategoryIds(
        startDate: String,
        endDate: String,
    ): List<Long>
    fun getOverlappingBudgetsByPeriod(
        startDate: String,
        endDate: String,
    ): Flow<List<SelectOverlappingBudgetsByPeriod>>
    suspend fun deleteBudget(id: Long): Long
    suspend fun deleteAllBudgets(): Long
    suspend fun editBudget(budgets: Budgets): Long
    fun getBudgetsExceedingThreshold(threshold: Double): Flow<List<GetBudgetsExceedingThreshold>>
}
