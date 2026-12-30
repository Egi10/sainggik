package id.buaja.sainggik.feature.budget.manage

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
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikDestructiveButton
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.AmountInputCard
import id.buaja.sainggik.core.ui.AmountPreset
import id.buaja.sainggik.core.ui.BottomActionBar
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageIntent
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState.IncomeCapacityStatus
import id.buaja.sainggik.feature.budget.manage.section.BudgetCycleSection
import id.buaja.sainggik.feature.budget.manage.section.BudgetIncomeCapacitySection
import id.buaja.sainggik.feature.budget.manage.section.BudgetReminderSection
import id.buaja.sainggik.feature.budget.manage.section.ExpenseCategorySection
import id.buaja.sainggik.feature.budget.manage.section.LockedExpenseCategorySection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_delete
import sainggik.shared.generated.resources.button_save_budget_limit
import sainggik.shared.generated.resources.button_save_changes
import sainggik.shared.generated.resources.error_budget_exceeds_remaining
import sainggik.shared.generated.resources.error_budget_income_exhausted
import sainggik.shared.generated.resources.error_budget_no_income
import sainggik.shared.generated.resources.label_budget_limit
import sainggik.shared.generated.resources.label_budget_max_limit
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.title_manage_budget_add
import sainggik.shared.generated.resources.title_manage_budget_edit

@Composable
internal fun BudgetManageScreen(
    state: BudgetManageState,
    onIntent: (BudgetManageIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val bottomErrorText = when (state.capacityStatus) {
        IncomeCapacityStatus.EXCEEDS_REMAINING -> stringResource(
            Res.string.error_budget_exceeds_remaining,
            formatCurrency(
                amount = state.remainingAvailableForBudget,
                locale = AppLocale.INDONESIA,
            ),
        )

        IncomeCapacityStatus.EXHAUSTED -> stringResource(
            Res.string.error_budget_income_exhausted,
            formatCurrency(
                amount = 0L,
                locale = AppLocale.INDONESIA,
            ),
        )

        IncomeCapacityStatus.NO_INCOME -> stringResource(
            Res.string.error_budget_no_income,
        )

        IncomeCapacityStatus.LOADING,
        IncomeCapacityStatus.AVAILABLE,
        -> null
    }

    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        topBar = {
            SainggikTopBar(
                modifier = Modifier
                    .statusBarsPadding(),
                title = if (state.isEditMode) {
                    stringResource(Res.string.title_manage_budget_edit)
                } else {
                    stringResource(Res.string.title_manage_budget_add)
                },
                mode = SainggikTopBarMode.CLOSE,
                navigationContentDescription = stringResource(Res.string.label_close),
                onNavigationClick = {
                    onIntent(BudgetManageIntent.OnBackClick)
                },
            )
        },
        bottomBar = {
            BottomActionBar(
                buttonText = if (state.isEditMode) {
                    stringResource(Res.string.button_save_changes)
                } else {
                    stringResource(Res.string.button_save_budget_limit)
                },
                enabled = state.isSubmitEnabled,
                errorText = bottomErrorText,
                leadingAction = if (state.isEditMode) {
                    {
                        SainggikDestructiveButton(
                            text = stringResource(Res.string.button_delete),
                            leadingIcon = SainggikIcon.Delete,
                            enabled = !state.isSubmitting,
                            size = SainggikButtonSize.Large,
                            colors = SainggikButtonDefaults.destructiveColors(
                                containerColor = SainggikTheme.colors.errorContainer,
                                contentColor = SainggikTheme.colors.error,
                            ),
                            contentPadding = PaddingValues(
                                horizontal = 20.dp,
                                vertical = 12.dp,
                            ),
                            onClick = {
                                onIntent(BudgetManageIntent.OnDeleteClick)
                            },
                        )
                    }
                } else {
                    null
                },
                onClick = {
                    onIntent(BudgetManageIntent.OnSubmitClick)
                },
            )
        },
    ) { innerPadding ->
        BudgetManageContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
                .verticalScroll(state = rememberScrollState())
                .padding(
                    horizontal = SainggikTheme.spacing.pageMargin,
                    vertical = SainggikTheme.spacing.gutterSm,
                ),
            state = state,
            onIntent = onIntent
        )
    }
}

@Composable
private fun BudgetManageContent(
    state: BudgetManageState,
    onIntent: (BudgetManageIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    val availablePresets = state.availableAmountPresets
    val amountPresets = remember(availablePresets) {
        availablePresets.map { preset ->
            AmountPreset(
                label = preset.label,
                amount = preset.amount,
            )
        }
    }

    val maxLimitLabel = if (state.isIncomeCapacityLoaded) {
        stringResource(
            Res.string.label_budget_max_limit,
            formatCurrency(
                amount = state.remainingAvailableForBudget,
                locale = AppLocale.INDONESIA,
            ),
        )
    } else {
        null
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg
        ),
    ) {
        if (state.isEditMode) {
            state.selectedCategory?.let { category ->
                LockedExpenseCategorySection(
                    category = category,
                )
            }
        } else {
            ExpenseCategorySection(
                categories = state.categories,
                selectedCategoryId = state.selectedCategoryId,
                onCategorySelected = { categoryId ->
                    onIntent(BudgetManageIntent.OnCategorySelected(categoryId = categoryId))
                },
            )
        }

        BudgetCycleSection(
            startDateLabel = state.startDateLabel,
            endDateLabel = state.endDateLabel,
            enabled = !state.isEditMode,
            durationDays = state.cycleDurationDays,
            onStartDateClick = {
                onIntent(BudgetManageIntent.OnStartDateClick)
            },
            onEndDateClick = {
                onIntent(BudgetManageIntent.OnEndDateClick)
            },
        )

        BudgetIncomeCapacitySection(
            state = state,
            onUseRemainingClick = {
                onIntent(BudgetManageIntent.OnUseRemainingAmountClick)
            },
            onRecordIncomeClick = {
                onIntent(BudgetManageIntent.OnRecordIncomeClick)
            },
            onAdjustOtherBudgetsClick = {
                onIntent(BudgetManageIntent.OnAdjustOtherBudgetsClick)
            },
        )

        AmountInputCard(
            label = stringResource(Res.string.label_budget_limit),
            amountInput = state.amountInput,
            onAmountChanged = { value ->
                onIntent(BudgetManageIntent.OnAmountChanged(value = value))
            },
            trailingLabel = maxLimitLabel,
            trailingLabelColor = if (state.isAmountLimitError) {
                SainggikTheme.colors.error
            } else {
                SainggikTheme.colors.onSurfaceVariant
            },
            isError = state.isAmountLimitError,
            presets = amountPresets,
            onPresetClick = { amount ->
                onIntent(BudgetManageIntent.OnAmountPresetSelected(amount = amount))
            },
            selectedPresetAmount = state.amountInput.toLongOrNull(),
        )

        BudgetReminderSection(
            selectedThreshold = state.warningThreshold,
            thresholdOptions = state.warningThresholdOptions,
            onThresholdSelected = { threshold ->
                onIntent(BudgetManageIntent.OnWarningThresholdSelected(threshold = threshold))
            },
        )
    }
}

@Preview
@Composable
private fun BudgetManageScreenAddPreview() {
    SainggikTheme {
        BudgetManageScreen(
            state = BudgetManageState(
                categories = listOf(
                    BudgetManageState.Category(
                        id = 1L,
                        name = "Makanan Sehari-hari",
                        iconResourceName = "ic_food",
                        isAlreadyBudgeted = true,
                    ),
                    BudgetManageState.Category(
                        id = 2L,
                        name = "Bensin",
                        iconResourceName = "ic_transport",
                        isAlreadyBudgeted = true,
                    ),
                    BudgetManageState.Category(
                        id = 3L,
                        name = "Belanja",
                        iconResourceName = "ic_shopping",
                    ),
                    BudgetManageState.Category(
                        id = 4L,
                        name = "Tagihan",
                        iconResourceName = "ic_bills",
                    ),
                    BudgetManageState.Category(
                        id = 5L,
                        name = "Hiburan",
                        iconResourceName = "ic_entertainment",
                    ),
                ),
                selectedCategoryId = 3L,
                amountInput = "500000",
                startDateRaw = "2027-01-25",
                startDateLabel = "25 Jan 2027",
                endDateRaw = "2027-02-24",
                endDateLabel = "24 Feb 2027",
                shortRangeLabel = "25 Jan – 24 Feb",
                cycleDurationDays = 31,
                warningThreshold = 80,
                isIncomeCapacityLoaded = true,
                cycleIncome = 5_000_000L,
                otherAllocations = listOf(
                    BudgetManageState.AllocatedBudget(
                        budgetId = 1L,
                        categoryId = 1L,
                        categoryName = "Makanan Sehari-hari",
                        amountLimit = 2_900_000L,
                    ),
                    BudgetManageState.AllocatedBudget(
                        budgetId = 2L,
                        categoryId = 2L,
                        categoryName = "Bensin",
                        amountLimit = 2_000_000L,
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun BudgetManageScreenEditPreview() {
    SainggikTheme {
        BudgetManageScreen(
            state = BudgetManageState(
                budgetId = 10L,
                categories = listOf(
                    BudgetManageState.Category(
                        id = 1L,
                        name = "Makanan Sehari-hari",
                        iconResourceName = "ic_food",
                    ),
                    BudgetManageState.Category(
                        id = 4L,
                        name = "Tagihan",
                        iconResourceName = "ic_bills",
                    ),
                ),
                selectedCategoryId = 4L,
                amountInput = "1200000",
                startDateRaw = "2026-12-26",
                startDateLabel = "26 Des 2026",
                endDateRaw = "2027-01-25",
                endDateLabel = "25 Jan 2027",
                shortRangeLabel = "26 Des – 25 Jan",
                cycleDurationDays = 31,
                warningThreshold = 90,
                isIncomeCapacityLoaded = true,
                cycleIncome = 5_000_000L,
                otherAllocations = listOf(
                    BudgetManageState.AllocatedBudget(
                        budgetId = 1L,
                        categoryId = 1L,
                        categoryName = "Makanan Sehari-hari",
                        amountLimit = 2_000_000L,
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}
