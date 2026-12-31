package id.buaja.sainggik.feature.budget.bulk.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IncomeCapacityAlert
import id.buaja.sainggik.core.ui.IncomeCapacityAlertAction
import id.buaja.sainggik.core.ui.IncomeCapacityBadgeTone
import id.buaja.sainggik.core.ui.IncomeCapacityBreakdownItem
import id.buaja.sainggik.core.ui.IncomeCapacityCard
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.BulkMode
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState.IncomeCapacityStatus
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_record_income
import sainggik.shared.generated.resources.desc_budget_bulk_after_selection
import sainggik.shared.generated.resources.desc_budget_bulk_exceeds_body
import sainggik.shared.generated.resources.desc_budget_bulk_exceeds_title
import sainggik.shared.generated.resources.desc_budget_income_exhausted_body
import sainggik.shared.generated.resources.desc_budget_income_exhausted_title_add
import sainggik.shared.generated.resources.desc_budget_income_fully_allocated
import sainggik.shared.generated.resources.desc_budget_income_no_income_body
import sainggik.shared.generated.resources.desc_budget_income_no_income_title
import sainggik.shared.generated.resources.desc_budget_income_none_caption
import sainggik.shared.generated.resources.label_budget_bulk_filled_badge
import sainggik.shared.generated.resources.label_budget_bulk_remaining_unallocated
import sainggik.shared.generated.resources.label_budget_bulk_shortfall
import sainggik.shared.generated.resources.label_budget_bulk_status_insufficient
import sainggik.shared.generated.resources.label_budget_bulk_status_sufficient
import sainggik.shared.generated.resources.label_budget_bulk_total_existing
import sainggik.shared.generated.resources.label_budget_bulk_total_new_selected
import sainggik.shared.generated.resources.label_budget_bulk_total_selected
import sainggik.shared.generated.resources.label_budget_income_capacity
import sainggik.shared.generated.resources.label_budget_income_in_range
import sainggik.shared.generated.resources.label_budget_income_loading
import sainggik.shared.generated.resources.label_budget_income_range
import sainggik.shared.generated.resources.label_budget_income_range_single
import sainggik.shared.generated.resources.label_budget_income_remaining_available
import sainggik.shared.generated.resources.label_budget_income_remaining_for_budget
import sainggik.shared.generated.resources.label_budget_income_status_empty
import sainggik.shared.generated.resources.label_budget_income_status_exhausted

@Composable
internal fun BulkIncomeCapacitySection(
    state: BudgetBulkManageState,
    mode: BulkMode,
    onRecordIncomeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rangeDisplay = remember(state.shortRangeLabel, state.startDateLabel, state.endDateLabel) {
        state.shortRangeLabel.ifBlank {
            "${state.startDateLabel} – ${state.endDateLabel}"
        }
    }
    val cycleIncomeFormatted = remember(state.cycleIncome) {
        formatCurrency(amount = state.cycleIncome, locale = AppLocale.INDONESIA)
    }
    val existingFormatted = remember(state.totalExistingAllocated) {
        "-${formatCurrency(amount = state.totalExistingAllocated, locale = AppLocale.INDONESIA)}"
    }
    val selectedTotalFormatted = remember(state.totalSelectedAmount) {
        formatCurrency(amount = state.totalSelectedAmount, locale = AppLocale.INDONESIA)
    }
    val remainingFormatted = remember(state.remainingAfterSelection) {
        formatCurrency(amount = state.remainingAfterSelection, locale = AppLocale.INDONESIA)
    }
    val shortfallFormatted = remember(state.amountShortfall) {
        formatCurrency(amount = state.amountShortfall, locale = AppLocale.INDONESIA)
    }
    val shortfallSignedFormatted = remember(shortfallFormatted) {
        "-$shortfallFormatted"
    }
    val zeroFormatted = remember {
        formatCurrency(amount = 0L, locale = AppLocale.INDONESIA)
    }

    val subtitle = when {
        state.shortRangeLabel.isNotBlank() -> stringResource(
            Res.string.label_budget_income_range_single,
            state.shortRangeLabel,
        )

        state.startDateLabel.isNotBlank() && state.endDateLabel.isNotBlank() -> stringResource(
            Res.string.label_budget_income_range,
            state.startDateLabel,
            state.endDateLabel,
        )

        else -> null
    }

    val recordIncomeAlert = @Composable { title: String, message: String ->
        IncomeCapacityAlert(
            title = title,
            message = message,
            actions = listOf(
                IncomeCapacityAlertAction(
                    text = stringResource(Res.string.button_record_income),
                    leadingIcon = SainggikIcon.Add,
                    isPrimary = true,
                    onClick = onRecordIncomeClick,
                ),
            ),
        )
    }

    val breakdownItems = buildList {
        if (state.existingAllocations.isNotEmpty()) {
            add(
                IncomeCapacityBreakdownItem(
                    label = stringResource(
                        Res.string.label_budget_bulk_total_existing,
                        state.existingAllocations.size,
                    ),
                    value = existingFormatted,
                ),
            )
        }
        if (mode is BulkMode.Editable) {
            val selectedLabelRes = if (state.existingAllocations.isNotEmpty()) {
                Res.string.label_budget_bulk_total_new_selected
            } else {
                Res.string.label_budget_bulk_total_selected
            }
            add(
                IncomeCapacityBreakdownItem(
                    label = stringResource(selectedLabelRes, state.selectedCount),
                    value = selectedTotalFormatted,
                    valueColor = if (mode.capacityStatus == IncomeCapacityStatus.EXCEEDS_AVAILABLE) {
                        SainggikTheme.colors.error
                    } else {
                        SainggikTheme.colors.primary
                    },
                ),
            )
        }
    }

    when (mode) {
        BulkMode.Loading -> {
            IncomeCapacityCard(
                modifier = modifier,
                title = stringResource(Res.string.label_budget_income_capacity),
                subtitle = subtitle,
                badgeText = null,
                badgeTone = IncomeCapacityBadgeTone.HEALTHY,
                isLoading = true,
                loadingText = stringResource(Res.string.label_budget_income_loading),
                incomeLabel = stringResource(Res.string.label_budget_income_in_range),
                incomeAmount = cycleIncomeFormatted,
                breakdownItems = emptyList(),
                summaryLabel = stringResource(Res.string.label_budget_income_remaining_available),
                summaryValue = zeroFormatted,
                isSummaryError = false,
                progressPercent = 0,
            )
        }

        is BulkMode.AllBudgeted -> {
            val isErrorCard = mode.hasNoIncome
            IncomeCapacityCard(
                modifier = modifier,
                title = stringResource(Res.string.label_budget_income_capacity),
                subtitle = subtitle,
                badgeText = if (mode.hasNoIncome) {
                    stringResource(Res.string.label_budget_income_status_empty)
                } else {
                    stringResource(
                        Res.string.label_budget_bulk_filled_badge,
                        mode.budgetedCount,
                        mode.totalCategories,
                    )
                },
                badgeTone = if (mode.hasNoIncome) {
                    IncomeCapacityBadgeTone.ERROR
                } else {
                    IncomeCapacityBadgeTone.HEALTHY
                },
                isLoading = false,
                loadingText = stringResource(Res.string.label_budget_income_loading),
                incomeLabel = stringResource(Res.string.label_budget_income_in_range),
                incomeAmount = cycleIncomeFormatted,
                breakdownItems = breakdownItems,
                summaryLabel = stringResource(Res.string.label_budget_bulk_remaining_unallocated),
                summaryValue = remainingFormatted,
                isSummaryError = isErrorCard,
                progressPercent = if (mode.hasNoIncome) 0 else state.existingAllocatedPercent,
                isError = isErrorCard,
                progressColor = SainggikTheme.colors.primary,
                existingProgressPercent = if (mode.hasNoIncome) 0 else state.existingAllocatedPercent,
                alert = if (mode.hasNoIncome) {
                    recordIncomeAlert(
                        stringResource(Res.string.desc_budget_income_no_income_title),
                        stringResource(Res.string.desc_budget_income_no_income_body, rangeDisplay),
                    )
                } else {
                    null
                },
            )
        }

        is BulkMode.Editable -> {
            val status = mode.capacityStatus
            val isErrorCard = status != IncomeCapacityStatus.SUFFICIENT

            val badgeText = when (status) {
                IncomeCapacityStatus.SUFFICIENT -> stringResource(Res.string.label_budget_bulk_status_sufficient)
                IncomeCapacityStatus.EXCEEDS_AVAILABLE -> stringResource(Res.string.label_budget_bulk_status_insufficient)
                IncomeCapacityStatus.EXHAUSTED -> stringResource(Res.string.label_budget_income_status_exhausted)
                IncomeCapacityStatus.NO_INCOME -> stringResource(Res.string.label_budget_income_status_empty)
            }

            val summaryLabel = when (status) {
                IncomeCapacityStatus.EXCEEDS_AVAILABLE -> stringResource(Res.string.label_budget_bulk_shortfall)
                IncomeCapacityStatus.EXHAUSTED,
                IncomeCapacityStatus.NO_INCOME,
                    -> stringResource(Res.string.label_budget_income_remaining_for_budget)

                IncomeCapacityStatus.SUFFICIENT -> stringResource(Res.string.label_budget_income_remaining_available)
            }

            val summaryValue = when (status) {
                IncomeCapacityStatus.EXCEEDS_AVAILABLE -> shortfallSignedFormatted
                IncomeCapacityStatus.EXHAUSTED,
                IncomeCapacityStatus.NO_INCOME,
                    -> zeroFormatted

                IncomeCapacityStatus.SUFFICIENT -> remainingFormatted
            }

            val progressPercent = when (status) {
                IncomeCapacityStatus.EXCEEDS_AVAILABLE,
                IncomeCapacityStatus.EXHAUSTED,
                    -> 100

                IncomeCapacityStatus.NO_INCOME -> 0
                IncomeCapacityStatus.SUFFICIENT -> state.allocationProgressPercent
            }

            val captionText = when (status) {
                IncomeCapacityStatus.EXCEEDS_AVAILABLE -> null
                IncomeCapacityStatus.EXHAUSTED -> stringResource(Res.string.desc_budget_income_fully_allocated)
                IncomeCapacityStatus.NO_INCOME -> stringResource(
                    Res.string.desc_budget_income_none_caption,
                    rangeDisplay,
                )

                IncomeCapacityStatus.SUFFICIENT -> if (
                    mode.hasAlreadyBudgeted && state.totalSelectedAmount == 0L
                ) {
                    stringResource(
                        Res.string.desc_budget_bulk_after_selection,
                        state.allocationProgressPercent,
                    )
                } else {
                    null
                }
            }

            val alert = when (status) {
                IncomeCapacityStatus.EXCEEDS_AVAILABLE -> recordIncomeAlert(
                    stringResource(Res.string.desc_budget_bulk_exceeds_title, shortfallFormatted),
                    stringResource(Res.string.desc_budget_bulk_exceeds_body),
                )

                IncomeCapacityStatus.EXHAUSTED -> recordIncomeAlert(
                    stringResource(Res.string.desc_budget_income_exhausted_title_add),
                    stringResource(Res.string.desc_budget_income_exhausted_body, rangeDisplay),
                )

                IncomeCapacityStatus.NO_INCOME -> recordIncomeAlert(
                    stringResource(Res.string.desc_budget_income_no_income_title),
                    stringResource(Res.string.desc_budget_income_no_income_body, rangeDisplay),
                )

                IncomeCapacityStatus.SUFFICIENT -> null
            }

            IncomeCapacityCard(
                modifier = modifier,
                title = stringResource(Res.string.label_budget_income_capacity),
                subtitle = subtitle,
                badgeText = badgeText,
                badgeTone = if (isErrorCard) {
                    IncomeCapacityBadgeTone.ERROR
                } else {
                    IncomeCapacityBadgeTone.HEALTHY
                },
                isLoading = false,
                loadingText = stringResource(Res.string.label_budget_income_loading),
                incomeLabel = stringResource(Res.string.label_budget_income_in_range),
                incomeAmount = cycleIncomeFormatted,
                breakdownItems = breakdownItems,
                summaryLabel = summaryLabel,
                summaryValue = summaryValue,
                isSummaryError = isErrorCard || state.remainingAfterSelection <= 0L,
                progressPercent = progressPercent,
                isError = isErrorCard,
                progressColor = SainggikTheme.colors.primary,
                existingProgressPercent = if (!isErrorCard) state.existingAllocatedPercent else 0,
                captionText = captionText,
                alert = alert,
            )
        }
    }
}

@Preview
@Composable
private fun BulkIncomeCapacitySufficientPreview() {
    val state = BudgetBulkManageState(
        startDateRaw = "2027-01-25",
        startDateLabel = "25 Jan 2027",
        endDateRaw = "2027-02-24",
        endDateLabel = "24 Feb 2027",
        shortRangeLabel = "25 Jan – 24 Feb 2027",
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
                name = "Transportasi",
                iconResourceName = "ic_transport",
                isSelected = true,
                amountInput = "1200000",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkIncomeCapacitySection(
                state = state,
                mode = state.mode,
                onRecordIncomeClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun BulkIncomeCapacityPartialBudgetedPreview() {
    val state = BudgetBulkManageState(
        startDateRaw = "2027-01-25",
        startDateLabel = "25 Jan 2027",
        endDateRaw = "2027-02-24",
        endDateLabel = "24 Feb 2027",
        shortRangeLabel = "25 Jan – 24 Feb 2027",
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        budgetedCategoryIds = setOf(1L, 2L),
        existingAllocations = listOf(
            BudgetBulkManageState.AllocatedBudget(10L, 1L, "Makanan", 1_500_000L),
            BudgetBulkManageState.AllocatedBudget(11L, 2L, "Transportasi", 1_000_000L),
        ),
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                1L,
                "Makanan",
                "ic_food",
                isAlreadyBudgeted = true,
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                2L,
                "Transportasi",
                "ic_transport",
                isAlreadyBudgeted = true,
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 3L,
                name = "Tagihan",
                iconResourceName = "ic_bills",
                isSelected = true,
                amountInput = "1200000",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkIncomeCapacitySection(
                state = state,
                mode = state.mode,
                onRecordIncomeClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun BulkIncomeCapacityAllBudgetedPreview() {
    val state = BudgetBulkManageState(
        startDateRaw = "2027-01-25",
        startDateLabel = "25 Jan 2027",
        endDateRaw = "2027-02-24",
        endDateLabel = "24 Feb 2027",
        shortRangeLabel = "25 Jan – 24 Feb 2027",
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        budgetedCategoryIds = setOf(1L, 2L, 3L),
        existingAllocations = listOf(
            BudgetBulkManageState.AllocatedBudget(10L, 1L, "Makanan", 1_500_000L),
            BudgetBulkManageState.AllocatedBudget(11L, 2L, "Transportasi", 1_000_000L),
            BudgetBulkManageState.AllocatedBudget(12L, 3L, "Tagihan", 2_000_000L),
        ),
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                1L,
                "Makanan",
                "ic_food",
                isAlreadyBudgeted = true,
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                2L,
                "Transportasi",
                "ic_transport",
                isAlreadyBudgeted = true,
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                3L,
                "Tagihan",
                "ic_bills",
                isAlreadyBudgeted = true,
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkIncomeCapacitySection(
                state = state,
                mode = state.mode,
                onRecordIncomeClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun BulkIncomeCapacityExceededPreview() {
    val state = BudgetBulkManageState(
        startDateRaw = "2027-01-25",
        startDateLabel = "25 Jan 2027",
        endDateRaw = "2027-02-24",
        endDateLabel = "24 Feb 2027",
        shortRangeLabel = "25 Jan – 24 Feb 2027",
        isIncomeCapacityLoaded = true,
        cycleIncome = 5_000_000L,
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 1L,
                name = "Makanan",
                iconResourceName = "ic_food",
                isSelected = true,
                amountInput = "3500000",
            ),
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 2L,
                name = "Transportasi",
                iconResourceName = "ic_transport",
                isSelected = true,
                amountInput = "2200000",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkIncomeCapacitySection(
                state = state,
                mode = state.mode,
                onRecordIncomeClick = {},
            )
        }
    }
}

@Preview
@Composable
private fun BulkIncomeCapacityNoIncomePreview() {
    val state = BudgetBulkManageState(
        startDateRaw = "2027-01-25",
        startDateLabel = "25 Jan 2027",
        endDateRaw = "2027-02-24",
        endDateLabel = "24 Feb 2027",
        shortRangeLabel = "25 Jan – 24 Feb 2027",
        isIncomeCapacityLoaded = true,
        cycleIncome = 0L,
        items = listOf(
            BudgetBulkManageState.CategoryBudgetItem(
                categoryId = 1L,
                name = "Makanan",
                iconResourceName = "ic_food",
            ),
        ),
    )
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            BulkIncomeCapacitySection(
                state = state,
                mode = state.mode,
                onRecordIncomeClick = {},
            )
        }
    }
}
