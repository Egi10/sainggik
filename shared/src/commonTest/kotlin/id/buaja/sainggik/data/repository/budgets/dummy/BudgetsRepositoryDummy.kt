package id.buaja.sainggik.data.repository.budgets.dummy

import id.buaja.sainggik.data.Budgets
import id.buaja.sainggik.data.SelectAllBudgetsWithCategory
import id.buaja.sainggik.domain.model.budgets.BudgetCategory
import id.buaja.sainggik.domain.model.budgets.BudgetGroup
import id.buaja.sainggik.domain.model.budgets.BudgetsParam

internal object BudgetsRepositoryDummy {
    val dummyBudgets = Budgets(
        id = 0L,
        category_id = 101L,
        start_date = "2025-06-01",
        end_date = "2025-06-30",
        amount_limit = 1_500_000.0,
        created_at = "",
        updated_at = "",
        warning_threshold = 80L,
    )

    val dummyBudgetsParam = BudgetsParam(
        categoryId = 101L,
        startDate = "2025-06-01",
        endDate = "2025-06-30",
        amountLimit = 1_500_000.0,
        warningThreshold = 80,
    )

    val dummySelectAllBudgetsWithCategoryList = listOf(
        SelectAllBudgetsWithCategory(
            id = 1L,
            category_id = 101L,
            start_date = "2025-06-01",
            end_date = "2025-06-30",
            amount_limit = 1_500_000.0,
            created_at = "2025-06-01T08:00:00",
            category_name = "Makanan & Minuman",
        ),
        SelectAllBudgetsWithCategory(
            id = 2L,
            category_id = 102L,
            start_date = "2025-07-01",
            end_date = "2025-07-31",
            amount_limit = 2_000_000.0,
            created_at = "2025-07-01T08:00:00",
            category_name = "Transportasi",
        ),
    )

    val expectedBudgetGroups = listOf(
        BudgetGroup(
            startDate = "01 Jun",
            endDate = "30 Jun 2025",
            rawStartDate = "2025-06-01",
            categories = listOf(
                BudgetCategory(
                    budgetId = 1L,
                    categoryId = 101L,
                    name = "Makanan & Minuman",
                    budgetAmount = 1_500_000.0,
                ),
            ),
        ),
        BudgetGroup(
            startDate = "01 Jul",
            endDate = "31 Jul 2025",
            rawStartDate = "2025-07-01",
            categories = listOf(
                BudgetCategory(
                    budgetId = 2L,
                    categoryId = 102L,
                    name = "Transportasi",
                    budgetAmount = 2_000_000.0,
                ),
            ),
        ),
    )
}
