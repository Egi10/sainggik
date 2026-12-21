package id.buaja.sainggik.domain.usecase.budgets

import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.mock
import id.buaja.sainggik.core.datetime.CyclePeriod
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryCategory
import id.buaja.sainggik.domain.model.budgets.BudgetSummaryGroup
import id.buaja.sainggik.domain.model.budgets.LatestBudgetOverview
import id.buaja.sainggik.domain.repository.BudgetsRepository
import id.buaja.sainggik.domain.repository.ConfigurationRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GetLatestBudgetOverviewUseCaseTest {
    private val budgetsRepository = mock<BudgetsRepository>()
    private val configurationRepository = mock<ConfigurationRepository>()

    private val useCase by lazy {
        GetLatestBudgetOverviewUseCase(
            budgetsRepository = budgetsRepository,
            configurationRepository = configurationRepository,
        )
    }

    @Test
    fun `when budgets are empty should return Empty overview with active cycle`() = runTest {
        everySuspend { configurationRepository.getPayday() } returns 26
        every { budgetsRepository.getBudgetSummaries() } returns flowOf(emptyList())

        useCase(referenceDate = LocalDate(2026, 12, 28)).test {
            assertEquals(Result.Loading, awaitItem())
            val overview = assertIs<Result.Success<LatestBudgetOverview>>(awaitItem()).data
            val emptyOverview = assertIs<LatestBudgetOverview.Empty>(overview)

            assertEquals(
                CyclePeriod(
                    startDate = LocalDate(2026, 12, 26),
                    endDate = LocalDate(2027, 1, 25),
                ),
                emptyOverview.activeCycle,
            )
            awaitComplete()
        }
    }

    @Test
    fun `when active cycle budgets exist should return Active overview sorted by usage`() = runTest {
        everySuspend { configurationRepository.getPayday() } returns 26
        every { budgetsRepository.getBudgetSummaries() } returns flowOf(
            listOf(
                BudgetSummaryGroup(
                    startDate = "26 Nov",
                    endDate = "25 Des 2026",
                    rawStartDate = "2026-11-26",
                    rawEndDate = "2026-12-25",
                    categories = listOf(
                        BudgetSummaryCategory(
                            budgetId = 1,
                            categoryId = 1,
                            name = "Makanan & Minuman",
                            iconResourceName = "ic_food",
                            budgetAmount = 1_000_000.0,
                            remainingAmount = 100_000.0,
                            spentAmount = 900_000.0,
                            progress = 90,
                        ),
                    ),
                ),
                BudgetSummaryGroup(
                    startDate = "26 Des 2026",
                    endDate = "25 Jan 2027",
                    rawStartDate = "2026-12-26",
                    rawEndDate = "2027-01-25",
                    categories = listOf(
                        BudgetSummaryCategory(
                            budgetId = 2,
                            categoryId = 5,
                            name = "Hiburan",
                            iconResourceName = "ic_entertainment",
                            budgetAmount = 800_000.0,
                            remainingAmount = 440_000.0,
                            spentAmount = 360_000.0,
                            progress = 45,
                        ),
                        BudgetSummaryCategory(
                            budgetId = 3,
                            categoryId = 1,
                            name = "Makanan & Minuman",
                            iconResourceName = "ic_food",
                            budgetAmount = 1_500_000.0,
                            remainingAmount = 225_000.0,
                            spentAmount = 1_275_000.0,
                            progress = 85,
                        ),
                        BudgetSummaryCategory(
                            budgetId = 4,
                            categoryId = 4,
                            name = "Tagihan",
                            iconResourceName = "ic_bills",
                            budgetAmount = 1_200_000.0,
                            remainingAmount = 300_000.0,
                            spentAmount = 900_000.0,
                            progress = 75,
                        ),
                        BudgetSummaryCategory(
                            budgetId = 5,
                            categoryId = 3,
                            name = "Belanja",
                            iconResourceName = "ic_shopping",
                            budgetAmount = 1_500_000.0,
                            remainingAmount = 465_000.0,
                            spentAmount = 1_035_000.0,
                            progress = 69,
                        ),
                        BudgetSummaryCategory(
                            budgetId = 6,
                            categoryId = 2,
                            name = "Transportasi",
                            iconResourceName = "ic_transport",
                            budgetAmount = 1_000_000.0,
                            remainingAmount = 520_000.0,
                            spentAmount = 480_000.0,
                            progress = 48,
                        ),
                    ),
                ),
            ),
        )

        useCase(referenceDate = LocalDate(2026, 12, 28)).test {
            assertEquals(Result.Loading, awaitItem())
            val overview = assertIs<Result.Success<LatestBudgetOverview>>(awaitItem()).data
            val activeOverview = assertIs<LatestBudgetOverview.Active>(overview)

            assertEquals(6_000_000.0, activeOverview.totalLimit)
            assertEquals(4_050_000.0, activeOverview.totalSpent)
            assertEquals(1_950_000.0, activeOverview.totalRemaining)
            assertEquals(68, activeOverview.usedPercentage)
            assertEquals(1, activeOverview.warningCategoryCount)
            assertEquals(
                listOf("Makanan & Minuman", "Tagihan", "Belanja", "Transportasi", "Hiburan"),
                activeOverview.categories.map { it.name },
            )
            awaitComplete()
        }
    }

    @Test
    fun `when latest budget period has expired should return ExpiredCycle overview`() = runTest {
        everySuspend { configurationRepository.getPayday() } returns 27
        every { budgetsRepository.getBudgetSummaries() } returns flowOf(
            listOf(
                BudgetSummaryGroup(
                    startDate = "25 Nov",
                    endDate = "26 Des 2026",
                    rawStartDate = "2026-11-25",
                    rawEndDate = "2026-12-26",
                    categories = listOf(
                        BudgetSummaryCategory(
                            budgetId = 2,
                            categoryId = 1,
                            name = "Makanan & Minuman",
                            budgetAmount = 6_000_000.0,
                            remainingAmount = 380_000.0,
                            spentAmount = 5_620_000.0,
                            progress = 94,
                        ),
                    ),
                ),
            ),
        )

        useCase(referenceDate = LocalDate(2026, 12, 27)).test {
            assertEquals(Result.Loading, awaitItem())
            val overview = assertIs<Result.Success<LatestBudgetOverview>>(awaitItem()).data
            val expiredOverview = assertIs<LatestBudgetOverview.ExpiredCycle>(overview)

            assertEquals(
                CyclePeriod(
                    startDate = LocalDate(2026, 12, 27),
                    endDate = LocalDate(2027, 1, 26),
                ),
                expiredOverview.activeCycle,
            )
            assertEquals(LocalDate(2026, 12, 27), expiredOverview.referenceDate)
            assertEquals("25 Nov – 26 Des 2026", expiredOverview.previousPeriodLabel)
            assertEquals(5_620_000.0, expiredOverview.previousTotalSpent)
            assertEquals(380_000.0, expiredOverview.previousTotalRemaining)
            assertEquals(1, expiredOverview.previousCategories.size)
            awaitComplete()
        }
    }
}
