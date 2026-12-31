package id.buaja.sainggik.feature.budget.bulk

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.BottomActionBar
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageIntent
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.BulkMode
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.IncomeCapacityStatus
import id.buaja.sainggik.feature.budget.bulk.section.AllCategoriesBudgetedSection
import id.buaja.sainggik.feature.budget.bulk.section.BulkCategorySelectionSection
import id.buaja.sainggik.feature.budget.bulk.section.BulkIncomeCapacitySection
import id.buaja.sainggik.feature.budget.manage.section.BudgetCycleSection
import id.buaja.sainggik.feature.budget.manage.section.BudgetReminderSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_save_budget_limit
import sainggik.shared.generated.resources.button_save_n_budgets
import sainggik.shared.generated.resources.desc_budget_bulk_reminder
import sainggik.shared.generated.resources.error_budget_bulk_reduce
import sainggik.shared.generated.resources.error_budget_bulk_zero_item
import sainggik.shared.generated.resources.error_budget_income_exhausted
import sainggik.shared.generated.resources.error_budget_no_income
import sainggik.shared.generated.resources.label_budget_bulk_badge
import sainggik.shared.generated.resources.label_budget_bulk_cycle_title
import sainggik.shared.generated.resources.label_budget_bulk_reminder_title
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.title_budget_bulk_manage

@Composable
internal fun BudgetBulkManageScreen(
    state: BudgetBulkManageState,
    onIntent: (BudgetBulkManageIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val mode = state.mode
    val shortfallFormatted = remember(state.amountShortfall) {
        formatCurrency(
            amount = state.amountShortfall,
            locale = AppLocale.INDONESIA,
        )
    }

    val bottomErrorText = when (mode) {
        is BulkMode.Editable -> when {
            mode.capacityStatus == IncomeCapacityStatus.EXCEEDS_AVAILABLE -> stringResource(
                Res.string.error_budget_bulk_reduce,
                shortfallFormatted,
            )

            mode.capacityStatus == IncomeCapacityStatus.EXHAUSTED -> stringResource(
                Res.string.error_budget_income_exhausted,
                formatCurrency(amount = 0L, locale = AppLocale.INDONESIA),
            )

            mode.capacityStatus == IncomeCapacityStatus.NO_INCOME -> stringResource(
                Res.string.error_budget_no_income,
            )

            state.selectedCount > 0 && state.hasZeroAmountSelectedItem -> stringResource(
                Res.string.error_budget_bulk_zero_item,
            )

            else -> null
        }

        BulkMode.Loading,
        is BulkMode.AllBudgeted,
            -> null
    }

    val saveButtonText = if (state.selectedCount > 0) {
        stringResource(
            Res.string.button_save_n_budgets,
            state.selectedCount,
        )
    } else {
        stringResource(Res.string.button_save_budget_limit)
    }

    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        topBar = {
            SainggikTopBar(
                modifier = Modifier
                    .statusBarsPadding(),
                title = stringResource(Res.string.title_budget_bulk_manage),
                mode = SainggikTopBarMode.CLOSE,
                navigationContentDescription = stringResource(Res.string.label_close),
                onNavigationClick = {
                    onIntent(BudgetBulkManageIntent.OnBackClick)
                },
                trailingContent = {
                    StatusBadge(
                        text = stringResource(Res.string.label_budget_bulk_badge),
                        containerColor = SainggikTheme.colors.primaryContainer,
                        contentColor = SainggikTheme.colors.onPrimaryContainer,
                        contentPadding = PaddingValues(
                            horizontal = 10.dp,
                            vertical = 4.dp,
                        ),
                    )
                },
            )
        },
        bottomBar = {
            if (mode !is BulkMode.AllBudgeted) {
                BottomActionBar(
                    buttonText = saveButtonText,
                    enabled = state.isSubmitEnabled,
                    errorText = bottomErrorText,
                    onClick = {
                        onIntent(BudgetBulkManageIntent.OnSubmitClick)
                    },
                )
            }
        },
    ) { innerPadding ->
        BudgetBulkManageContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
                .verticalScroll(state = rememberScrollState())
                .padding(
                    horizontal = SainggikTheme.spacing.pageMargin,
                    vertical = SainggikTheme.spacing.gutterSm,
                ),
            state = state,
            mode = mode,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun BudgetBulkManageContent(
    state: BudgetBulkManageState,
    mode: BulkMode,
    onIntent: (BudgetBulkManageIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg
        ),
    ) {
        BudgetCycleSection(
            title = stringResource(Res.string.label_budget_bulk_cycle_title),
            startDateLabel = state.startDateLabel,
            endDateLabel = state.endDateLabel,
            enabled = true,
            durationDays = state.cycleDurationDays,
            onStartDateClick = {
                onIntent(BudgetBulkManageIntent.OnStartDateClick)
            },
            onEndDateClick = {
                onIntent(BudgetBulkManageIntent.OnEndDateClick)
            },
        )

        BulkIncomeCapacitySection(
            state = state,
            mode = mode,
            onRecordIncomeClick = {
                onIntent(BudgetBulkManageIntent.OnRecordIncomeClick)
            },
        )

        if (mode is BulkMode.AllBudgeted) {
            AllCategoriesBudgetedSection(
                totalCategoryCount = mode.totalCategories,
                onBackToListClick = {
                    onIntent(BudgetBulkManageIntent.OnBackClick)
                },
                onAddCategoryClick = {
                    onIntent(BudgetBulkManageIntent.OnAddCategoryClick)
                },
            )
        }

        BulkCategorySelectionSection(
            state = state,
            mode = mode,
            onToggleSelectAll = {
                onIntent(BudgetBulkManageIntent.OnToggleSelectAll)
            },
            onToggleCategory = { categoryId ->
                onIntent(BudgetBulkManageIntent.OnToggleCategory(categoryId = categoryId))
            },
            onAmountChanged = { categoryId, value ->
                onIntent(
                    BudgetBulkManageIntent.OnAmountChanged(
                        categoryId = categoryId,
                        value = value,
                    ),
                )
            },
        )

        if (mode !is BulkMode.AllBudgeted) {
            BudgetReminderSection(
                selectedThreshold = state.warningThreshold,
                thresholdOptions = state.warningThresholdOptions,
                title = stringResource(Res.string.label_budget_bulk_reminder_title),
                description = stringResource(Res.string.desc_budget_bulk_reminder),
                onThresholdSelected = { threshold ->
                    onIntent(BudgetBulkManageIntent.OnWarningThresholdSelected(threshold = threshold))
                },
            )
        }
    }
}

@Preview
@Composable
private fun BudgetBulkManageSufficientPreview() {
    SainggikTheme {
        BudgetBulkManageScreen(
            state = BudgetBulkManageState(
                startDateRaw = "2027-01-25",
                startDateLabel = "25 Jan 2027",
                endDateRaw = "2027-02-24",
                endDateLabel = "24 Feb 2027",
                shortRangeLabel = "25 Jan – 24 Feb 2027",
                cycleDurationDays = 31,
                isIncomeCapacityLoaded = true,
                cycleIncome = 5_000_000L,
                items = listOf(
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 1L,
                        name = "Makanan Sehari-hari",
                        iconResourceName = "ic_food",
                        isSelected = true,
                        amountInput = "2000000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 2L,
                        name = "Bensin & Transportasi",
                        iconResourceName = "ic_transport",
                        isSelected = true,
                        amountInput = "1000000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 3L,
                        name = "Tagihan & Utilitas",
                        iconResourceName = "ic_bills",
                        isSelected = true,
                        amountInput = "1200000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 4L,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 5L,
                        name = "Hiburan",
                        iconResourceName = "ic_entertainment",
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetBulkManagePartialBudgetedPreview() {
    SainggikTheme {
        BudgetBulkManageScreen(
            state = BudgetBulkManageState(
                startDateRaw = "2027-01-25",
                startDateLabel = "25 Jan 2027",
                endDateRaw = "2027-02-24",
                endDateLabel = "24 Feb 2027",
                shortRangeLabel = "25 Jan – 24 Feb 2027",
                cycleDurationDays = 31,
                isIncomeCapacityLoaded = true,
                cycleIncome = 5_000_000L,
                budgetedCategoryIds = setOf(1L, 2L),
                existingAllocations = listOf(
                    BudgetBulkManageState.AllocatedBudget(
                        10L,
                        1L,
                        "Makanan Sehari-hari",
                        1_500_000L
                    ),
                    BudgetBulkManageState.AllocatedBudget(
                        11L,
                        2L,
                        "Bensin & Transportasi",
                        1_000_000L
                    ),
                ),
                items = listOf(
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 1L,
                        name = "Makanan Sehari-hari",
                        iconResourceName = "ic_food",
                        isAlreadyBudgeted = true,
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 2L,
                        name = "Bensin & Transportasi",
                        iconResourceName = "ic_transport",
                        isAlreadyBudgeted = true,
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 3L,
                        name = "Tagihan & Utilitas",
                        iconResourceName = "ic_bills",
                        isSelected = true,
                        amountInput = "1200000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 4L,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 5L,
                        name = "Hiburan",
                        iconResourceName = "ic_entertainment",
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetBulkManageAllBudgetedPreview() {
    SainggikTheme {
        BudgetBulkManageScreen(
            state = BudgetBulkManageState(
                startDateRaw = "2027-01-25",
                startDateLabel = "25 Jan 2027",
                endDateRaw = "2027-02-24",
                endDateLabel = "24 Feb 2027",
                shortRangeLabel = "25 Jan – 24 Feb 2027",
                cycleDurationDays = 31,
                isIncomeCapacityLoaded = true,
                cycleIncome = 5_000_000L,
                budgetedCategoryIds = setOf(1L, 2L, 3L, 4L, 5L),
                existingAllocations = listOf(
                    BudgetBulkManageState.AllocatedBudget(
                        10L,
                        1L,
                        "Makanan Sehari-hari",
                        1_500_000L
                    ),
                    BudgetBulkManageState.AllocatedBudget(
                        11L,
                        2L,
                        "Bensin & Transportasi",
                        1_000_000L
                    ),
                    BudgetBulkManageState.AllocatedBudget(
                        12L,
                        3L,
                        "Tagihan & Utilitas",
                        1_200_000L
                    ),
                    BudgetBulkManageState.AllocatedBudget(13L, 4L, "Belanja", 500_000L),
                    BudgetBulkManageState.AllocatedBudget(14L, 5L, "Hiburan", 300_000L),
                ),
                items = listOf(
                    BudgetBulkManageState.CategoryBudgetItem(
                        1L,
                        "Makanan Sehari-hari",
                        "ic_food",
                        isAlreadyBudgeted = true
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        2L,
                        "Bensin & Transportasi",
                        "ic_transport",
                        isAlreadyBudgeted = true
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        3L,
                        "Tagihan & Utilitas",
                        "ic_bills",
                        isAlreadyBudgeted = true
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        4L,
                        "Belanja",
                        "ic_shopping",
                        isAlreadyBudgeted = true
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        5L,
                        "Hiburan",
                        "ic_entertainment",
                        isAlreadyBudgeted = true
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetBulkManageExceededPreview() {
    SainggikTheme {
        BudgetBulkManageScreen(
            state = BudgetBulkManageState(
                startDateRaw = "2027-01-25",
                startDateLabel = "25 Jan 2027",
                endDateRaw = "2027-02-24",
                endDateLabel = "24 Feb 2027",
                shortRangeLabel = "25 Jan – 24 Feb 2027",
                cycleDurationDays = 31,
                isIncomeCapacityLoaded = true,
                cycleIncome = 5_000_000L,
                items = listOf(
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 1L,
                        name = "Makanan Sehari-hari",
                        iconResourceName = "ic_food",
                        isSelected = true,
                        amountInput = "2500000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 2L,
                        name = "Bensin & Transportasi",
                        iconResourceName = "ic_transport",
                        isSelected = true,
                        amountInput = "1200000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 3L,
                        name = "Tagihan & Utilitas",
                        iconResourceName = "ic_bills",
                        isSelected = true,
                        amountInput = "1200000",
                    ),
                    BudgetBulkManageState.CategoryBudgetItem(
                        categoryId = 4L,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                        isSelected = true,
                        amountInput = "800000",
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}
