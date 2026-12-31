package id.buaja.sainggik.feature.budget.manage.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IncomeCapacityAlert
import id.buaja.sainggik.core.ui.IncomeCapacityAlertAction
import id.buaja.sainggik.core.ui.IncomeCapacityBadgeTone
import id.buaja.sainggik.core.ui.IncomeCapacityBreakdownItem
import id.buaja.sainggik.core.ui.IncomeCapacityCard
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState.IncomeCapacityStatus
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_adjust_other_budgets
import sainggik.shared.generated.resources.button_record_income
import sainggik.shared.generated.resources.button_use_remaining_amount
import sainggik.shared.generated.resources.desc_budget_income_after_input
import sainggik.shared.generated.resources.desc_budget_income_current_allocated
import sainggik.shared.generated.resources.desc_budget_income_exceeds_body
import sainggik.shared.generated.resources.desc_budget_income_exceeds_title
import sainggik.shared.generated.resources.desc_budget_income_exhausted_body
import sainggik.shared.generated.resources.desc_budget_income_exhausted_title_add
import sainggik.shared.generated.resources.desc_budget_income_exhausted_title_edit
import sainggik.shared.generated.resources.desc_budget_income_fully_allocated
import sainggik.shared.generated.resources.desc_budget_income_no_income_body
import sainggik.shared.generated.resources.desc_budget_income_no_income_title
import sainggik.shared.generated.resources.desc_budget_income_none_caption
import sainggik.shared.generated.resources.desc_budget_income_shortfall
import sainggik.shared.generated.resources.label_budget_category_title
import sainggik.shared.generated.resources.label_budget_income_capacity
import sainggik.shared.generated.resources.label_budget_income_in_range
import sainggik.shared.generated.resources.label_budget_income_loading
import sainggik.shared.generated.resources.label_budget_income_no_other_allocations
import sainggik.shared.generated.resources.label_budget_income_range
import sainggik.shared.generated.resources.label_budget_income_remaining_available
import sainggik.shared.generated.resources.label_budget_income_remaining_for_budget
import sainggik.shared.generated.resources.label_budget_income_status_available
import sainggik.shared.generated.resources.label_budget_income_status_empty
import sainggik.shared.generated.resources.label_budget_income_status_exceeds
import sainggik.shared.generated.resources.label_budget_income_status_exhausted

@Composable
internal fun BudgetIncomeCapacitySection(
    state: BudgetManageState,
    onUseRemainingClick: () -> Unit,
    onRecordIncomeClick: () -> Unit,
    onAdjustOtherBudgetsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val status = state.capacityStatus
    val isErrorCard = status == IncomeCapacityStatus.EXCEEDS_REMAINING ||
        status == IncomeCapacityStatus.EXHAUSTED ||
        status == IncomeCapacityStatus.NO_INCOME
    val isExhaustedOrEmpty = status == IncomeCapacityStatus.EXHAUSTED ||
        status == IncomeCapacityStatus.NO_INCOME

    val rangeDisplay = remember(state.shortRangeLabel, state.startDateLabel, state.endDateLabel) {
        state.shortRangeLabel.ifBlank {
            "${state.startDateLabel} – ${state.endDateLabel}"
        }
    }
    val cycleIncomeFormatted = remember(state.cycleIncome) {
        formatCurrency(amount = state.cycleIncome, locale = AppLocale.INDONESIA)
    }
    val remainingFormatted = remember(state.remainingAvailableForBudget) {
        formatCurrency(amount = state.remainingAvailableForBudget, locale = AppLocale.INDONESIA)
    }
    val zeroFormatted = remember {
        formatCurrency(amount = 0L, locale = AppLocale.INDONESIA)
    }
    val inputFormatted = remember(state.parsedAmountInput) {
        formatCurrency(amount = state.parsedAmountInput, locale = AppLocale.INDONESIA)
    }
    val shortfallFormatted = remember(state.amountShortfall) {
        formatCurrency(amount = state.amountShortfall, locale = AppLocale.INDONESIA)
    }
    val remainingAfterInputFormatted = remember(state.remainingAfterInput) {
        formatCurrency(amount = state.remainingAfterInput, locale = AppLocale.INDONESIA)
    }

    val subtitle = if (state.startDateLabel.isNotBlank() && state.endDateLabel.isNotBlank()) {
        stringResource(
            Res.string.label_budget_income_range,
            state.startDateLabel,
            state.endDateLabel,
        )
    } else {
        null
    }

    val badgeText = when (status) {
        IncomeCapacityStatus.LOADING -> null
        IncomeCapacityStatus.AVAILABLE -> stringResource(Res.string.label_budget_income_status_available)
        IncomeCapacityStatus.EXCEEDS_REMAINING -> stringResource(Res.string.label_budget_income_status_exceeds)
        IncomeCapacityStatus.EXHAUSTED -> stringResource(Res.string.label_budget_income_status_exhausted)
        IncomeCapacityStatus.NO_INCOME -> stringResource(Res.string.label_budget_income_status_empty)
    }

    val badgeTone = if (status == IncomeCapacityStatus.AVAILABLE) {
        IncomeCapacityBadgeTone.HEALTHY
    } else {
        IncomeCapacityBadgeTone.ERROR
    }

    val breakdownItems = if (state.otherAllocations.isEmpty()) {
        listOf(
            IncomeCapacityBreakdownItem(
                label = stringResource(Res.string.label_budget_income_no_other_allocations),
                value = zeroFormatted,
                valueColor = SainggikTheme.colors.onSurfaceVariant,
            ),
        )
    } else {
        state.otherAllocations.map { allocation ->
            val formattedLimit = remember(allocation.amountLimit) {
                "-${formatCurrency(amount = allocation.amountLimit, locale = AppLocale.INDONESIA)}"
            }
            IncomeCapacityBreakdownItem(
                label = stringResource(
                    Res.string.label_budget_category_title,
                    allocation.categoryName,
                ),
                value = formattedLimit,
            )
        }
    }

    val progressPercent = when (status) {
        IncomeCapacityStatus.EXHAUSTED -> 100
        IncomeCapacityStatus.NO_INCOME -> 0
        else -> state.allocationProgressPercent
    }

    val progressColor = when {
        status == IncomeCapacityStatus.AVAILABLE && state.allocationProgressPercent >= 85 && state.allocationProgressPercent < 100 ->
            SainggikTheme.colors.warning

        else -> SainggikTheme.colors.secondary
    }

    val captionText = when (status) {
        IncomeCapacityStatus.LOADING -> null
        IncomeCapacityStatus.EXCEEDS_REMAINING -> stringResource(
            Res.string.desc_budget_income_shortfall,
            shortfallFormatted,
            inputFormatted,
            remainingFormatted,
        )

        IncomeCapacityStatus.EXHAUSTED -> stringResource(
            Res.string.desc_budget_income_fully_allocated,
        )

        IncomeCapacityStatus.NO_INCOME -> stringResource(
            Res.string.desc_budget_income_none_caption,
            rangeDisplay,
        )

        IncomeCapacityStatus.AVAILABLE -> if (state.parsedAmountInput > 0L) {
            stringResource(
                Res.string.desc_budget_income_after_input,
                state.allocationProgressPercent,
                remainingAfterInputFormatted,
            )
        } else {
            stringResource(
                Res.string.desc_budget_income_current_allocated,
                state.otherAllocatedPercent,
            )
        }
    }

    val alert = when (status) {
        IncomeCapacityStatus.EXCEEDS_REMAINING -> IncomeCapacityAlert(
            title = stringResource(
                Res.string.desc_budget_income_exceeds_title,
                inputFormatted,
                remainingFormatted,
            ),
            message = stringResource(
                Res.string.desc_budget_income_exceeds_body,
                remainingFormatted,
                rangeDisplay,
            ),
            actions = listOf(
                IncomeCapacityAlertAction(
                    text = stringResource(
                        Res.string.button_use_remaining_amount,
                        remainingFormatted,
                    ),
                    leadingIcon = SainggikIcon.CheckCircle,
                    isPrimary = true,
                    onClick = onUseRemainingClick,
                ),
                IncomeCapacityAlertAction(
                    text = stringResource(Res.string.button_record_income),
                    leadingIcon = SainggikIcon.Add,
                    isPrimary = false,
                    onClick = onRecordIncomeClick,
                ),
            ),
        )

        IncomeCapacityStatus.EXHAUSTED -> IncomeCapacityAlert(
            title = if (state.isEditMode) {
                stringResource(Res.string.desc_budget_income_exhausted_title_edit)
            } else {
                stringResource(Res.string.desc_budget_income_exhausted_title_add)
            },
            message = stringResource(
                Res.string.desc_budget_income_exhausted_body,
                rangeDisplay,
            ),
            actions = buildList {
                add(
                    IncomeCapacityAlertAction(
                        text = stringResource(Res.string.button_record_income),
                        leadingIcon = SainggikIcon.Add,
                        isPrimary = true,
                        onClick = onRecordIncomeClick,
                    ),
                )
                if (state.otherAllocations.isNotEmpty()) {
                    add(
                        IncomeCapacityAlertAction(
                            text = stringResource(Res.string.button_adjust_other_budgets),
                            isPrimary = false,
                            useNeutralContentColor = true,
                            onClick = onAdjustOtherBudgetsClick,
                        ),
                    )
                }
            },
        )

        IncomeCapacityStatus.NO_INCOME -> IncomeCapacityAlert(
            title = stringResource(Res.string.desc_budget_income_no_income_title),
            message = stringResource(
                Res.string.desc_budget_income_no_income_body,
                rangeDisplay,
            ),
            actions = listOf(
                IncomeCapacityAlertAction(
                    text = stringResource(Res.string.button_record_income),
                    leadingIcon = SainggikIcon.Add,
                    isPrimary = true,
                    onClick = onRecordIncomeClick,
                ),
            ),
        )

        IncomeCapacityStatus.LOADING,
        IncomeCapacityStatus.AVAILABLE,
        -> null
    }

    IncomeCapacityCard(
        modifier = modifier,
        title = stringResource(Res.string.label_budget_income_capacity),
        subtitle = subtitle,
        badgeText = badgeText,
        badgeTone = badgeTone,
        isLoading = status == IncomeCapacityStatus.LOADING,
        loadingText = stringResource(Res.string.label_budget_income_loading),
        incomeLabel = stringResource(Res.string.label_budget_income_in_range),
        incomeAmount = cycleIncomeFormatted,
        breakdownItems = breakdownItems,
        summaryLabel = if (isExhaustedOrEmpty) {
            stringResource(Res.string.label_budget_income_remaining_for_budget)
        } else {
            stringResource(Res.string.label_budget_income_remaining_available)
        },
        summaryValue = remainingFormatted,
        isSummaryError = state.remainingAvailableForBudget <= 0L,
        progressPercent = progressPercent,
        isError = isErrorCard,
        progressColor = progressColor,
        overflowAllocatedPercent = if (status == IncomeCapacityStatus.EXCEEDS_REMAINING) {
            state.otherAllocatedPercent
        } else {
            null
        },
        captionText = captionText,
        alert = alert,
    )
}

@Preview
@Composable
private fun BudgetIncomeCapacityExceedsPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BudgetIncomeCapacitySection(
                state = BudgetManageState(
                    startDateRaw = "2027-01-25",
                    startDateLabel = "25 Jan 2027",
                    endDateRaw = "2027-02-24",
                    endDateLabel = "24 Feb 2027",
                    shortRangeLabel = "25 Jan – 24 Feb",
                    amountInput = "500000",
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
                onUseRemainingClick = {},
                onRecordIncomeClick = {},
                onAdjustOtherBudgetsClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun BudgetIncomeCapacityExhaustedPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BudgetIncomeCapacitySection(
                state = BudgetManageState(
                    startDateRaw = "2027-01-25",
                    startDateLabel = "25 Jan 2027",
                    endDateRaw = "2027-02-24",
                    endDateLabel = "24 Feb 2027",
                    shortRangeLabel = "25 Jan – 24 Feb",
                    amountInput = "500000",
                    isIncomeCapacityLoaded = true,
                    cycleIncome = 5_000_000L,
                    otherAllocations = listOf(
                        BudgetManageState.AllocatedBudget(
                            budgetId = 1L,
                            categoryId = 1L,
                            categoryName = "Makanan Sehari-hari",
                            amountLimit = 3_000_000L,
                        ),
                        BudgetManageState.AllocatedBudget(
                            budgetId = 2L,
                            categoryId = 2L,
                            categoryName = "Bensin",
                            amountLimit = 2_000_000L,
                        ),
                    ),
                ),
                onUseRemainingClick = {},
                onRecordIncomeClick = {},
                onAdjustOtherBudgetsClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun BudgetIncomeCapacityAvailablePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BudgetIncomeCapacitySection(
                state = BudgetManageState(
                    startDateRaw = "2027-01-25",
                    startDateLabel = "25 Jan 2027",
                    endDateRaw = "2027-02-24",
                    endDateLabel = "24 Feb 2027",
                    shortRangeLabel = "25 Jan – 24 Feb",
                    amountInput = "500000",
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
                onUseRemainingClick = {},
                onRecordIncomeClick = {},
                onAdjustOtherBudgetsClick = {},
            )
        }
    }
}
