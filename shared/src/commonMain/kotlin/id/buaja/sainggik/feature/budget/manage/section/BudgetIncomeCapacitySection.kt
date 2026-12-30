package id.buaja.sainggik.feature.budget.manage.section

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikCardDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicator
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicatorDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.ErrorOutline
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.StatusBadge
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

private const val STATE_TRANSITION_MS = 160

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

    var lastErrorStatus by remember { mutableStateOf(IncomeCapacityStatus.EXCEEDS_REMAINING) }
    if (isErrorCard) {
        lastErrorStatus = status
    }

    val borderColor by animateColorAsState(
        targetValue = if (isErrorCard) {
            SainggikTheme.colors.error
        } else {
            SainggikTheme.colors.outlineVariant
        },
        animationSpec = tween(
            durationMillis = STATE_TRANSITION_MS,
            easing = FastOutSlowInEasing,
        ),
        label = "CapacityCardBorderColor",
    )

    val rangeDisplay = remember(state.shortRangeLabel, state.startDateLabel, state.endDateLabel) {
        state.shortRangeLabel.ifBlank {
            "${state.startDateLabel} – ${state.endDateLabel}"
        }
    }

    SainggikCard(
        modifier = modifier
            .fillMaxWidth(),
        colors = SainggikCardDefaults.cardColors(
            containerColor = SainggikTheme.colors.surfaceContainerLowest,
            borderColor = borderColor,
        ),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        end = SainggikTheme.spacing.gutterSm,
                    ),
                verticalArrangement = Arrangement.spacedBy(
                    space = 2.dp,
                ),
            ) {
                Text(
                    text = stringResource(Res.string.label_budget_income_capacity),
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                )

                if (state.startDateLabel.isNotBlank() && state.endDateLabel.isNotBlank()) {
                    Text(
                        text = stringResource(
                            Res.string.label_budget_income_range,
                            state.startDateLabel,
                            state.endDateLabel,
                        ),
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )
                }
            }

            CapacityStatusBadge(
                status = status,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd),
        )

        if (status == IncomeCapacityStatus.LOADING) {
            Text(
                text = stringResource(Res.string.label_budget_income_loading),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
            return@SainggikCard
        }

        CapacityBreakdownBox(
            cycleIncome = state.cycleIncome,
            otherAllocations = state.otherAllocations,
            remainingAvailable = state.remainingAvailableForBudget,
            isExhaustedOrEmpty = status == IncomeCapacityStatus.EXHAUSTED ||
                    status == IncomeCapacityStatus.NO_INCOME,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd),
        )

        CapacityProgressBar(
            status = status,
            allocationProgressPercent = state.allocationProgressPercent,
            otherAllocatedPercent = state.otherAllocatedPercent,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm),
        )

        CapacityCaption(
            state = state,
            rangeDisplay = rangeDisplay,
        )

        AnimatedVisibility(
            visible = isErrorCard,
            enter = expandVertically(
                animationSpec = tween(
                    durationMillis = STATE_TRANSITION_MS,
                    easing = FastOutSlowInEasing,
                ),
                expandFrom = Alignment.Top,
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = STATE_TRANSITION_MS,
                ),
            ),
            exit = shrinkVertically(
                animationSpec = tween(
                    durationMillis = STATE_TRANSITION_MS,
                    easing = FastOutSlowInEasing,
                ),
                shrinkTowards = Alignment.Top,
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = STATE_TRANSITION_MS,
                ),
            ),
        ) {
            Column {
                Spacer(
                    modifier = Modifier
                        .height(SainggikTheme.spacing.gutterMd),
                )

                CapacityAlertBox(
                    status = lastErrorStatus,
                    state = state,
                    rangeDisplay = rangeDisplay,
                    onUseRemainingClick = onUseRemainingClick,
                    onRecordIncomeClick = onRecordIncomeClick,
                    onAdjustOtherBudgetsClick = onAdjustOtherBudgetsClick,
                )
            }
        }
    }
}

@Composable
private fun CapacityStatusBadge(
    status: IncomeCapacityStatus,
    modifier: Modifier = Modifier,
) {
    AnimatedContent(
        modifier = modifier,
        targetState = status,
        transitionSpec = {
            fadeIn(
                animationSpec = tween(durationMillis = STATE_TRANSITION_MS),
            ) togetherWith fadeOut(
                animationSpec = tween(durationMillis = STATE_TRANSITION_MS),
            )
        },
        label = "CapacityStatusBadgeTransition",
    ) { targetStatus ->
        val badgeConfig = when (targetStatus) {
            IncomeCapacityStatus.LOADING -> return@AnimatedContent
            IncomeCapacityStatus.AVAILABLE -> Triple(
                stringResource(Res.string.label_budget_income_status_available),
                SainggikTheme.colors.secondaryContainer.copy(alpha = 0.7f),
                SainggikTheme.colors.onSecondaryContainer,
            )

            IncomeCapacityStatus.EXCEEDS_REMAINING -> Triple(
                stringResource(Res.string.label_budget_income_status_exceeds),
                SainggikTheme.colors.errorContainer,
                SainggikTheme.colors.error,
            )

            IncomeCapacityStatus.EXHAUSTED -> Triple(
                stringResource(Res.string.label_budget_income_status_exhausted),
                SainggikTheme.colors.errorContainer,
                SainggikTheme.colors.error,
            )

            IncomeCapacityStatus.NO_INCOME -> Triple(
                stringResource(Res.string.label_budget_income_status_empty),
                SainggikTheme.colors.errorContainer,
                SainggikTheme.colors.error,
            )
        }

        StatusBadge(
            text = badgeConfig.first,
            containerColor = badgeConfig.second,
            contentColor = badgeConfig.third,
            contentPadding = PaddingValues(
                horizontal = 10.dp,
                vertical = 4.dp,
            ),
        )
    }
}

@Composable
private fun CapacityBreakdownBox(
    cycleIncome: Long,
    otherAllocations: List<BudgetManageState.AllocatedBudget>,
    remainingAvailable: Long,
    isExhaustedOrEmpty: Boolean,
    modifier: Modifier = Modifier,
) {
    val cycleIncomeFormatted = remember(cycleIncome) {
        formatCurrency(amount = cycleIncome, locale = AppLocale.INDONESIA)
    }
    val remainingFormatted = remember(remainingAvailable) {
        formatCurrency(amount = remainingAvailable, locale = AppLocale.INDONESIA)
    }
    val zeroFormatted = remember {
        formatCurrency(amount = 0L, locale = AppLocale.INDONESIA)
    }
    val remainingValueColor by animateColorAsState(
        targetValue = if (remainingAvailable > 0L) {
            SainggikTheme.colors.success
        } else {
            SainggikTheme.colors.error
        },
        animationSpec = tween(durationMillis = STATE_TRANSITION_MS),
        label = "RemainingValueColor",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = SainggikTheme.colors.surfaceContainerLow,
                shape = SainggikTheme.shapes.large,
            )
            .padding(all = 14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        BreakdownRow(
            label = stringResource(Res.string.label_budget_income_in_range),
            value = cycleIncomeFormatted,
            labelColor = SainggikTheme.colors.onSurfaceVariant,
            valueColor = SainggikTheme.colors.onSurface,
            valueFontWeight = FontWeight.SemiBold,
        )

        if (otherAllocations.isEmpty()) {
            BreakdownRow(
                label = stringResource(Res.string.label_budget_income_no_other_allocations),
                value = zeroFormatted,
                labelColor = SainggikTheme.colors.onSurfaceVariant,
                valueColor = SainggikTheme.colors.onSurfaceVariant,
            )
        } else {
            otherAllocations.forEach { allocation ->
                val formattedLimit = remember(allocation.amountLimit) {
                    "-${formatCurrency(amount = allocation.amountLimit, locale = AppLocale.INDONESIA)}"
                }
                BreakdownRow(
                    label = stringResource(
                        Res.string.label_budget_category_title,
                        allocation.categoryName,
                    ),
                    value = formattedLimit,
                    labelColor = SainggikTheme.colors.onSurfaceVariant,
                    valueColor = SainggikTheme.colors.onSurface,
                )
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            color = SainggikTheme.colors.outlineVariant,
        )

        BreakdownRow(
            label = if (isExhaustedOrEmpty) {
                stringResource(Res.string.label_budget_income_remaining_for_budget)
            } else {
                stringResource(Res.string.label_budget_income_remaining_available)
            },
            value = remainingFormatted,
            labelColor = SainggikTheme.colors.onSurface,
            valueColor = remainingValueColor,
            labelFontWeight = FontWeight.SemiBold,
            valueFontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun BreakdownRow(
    label: String,
    value: String,
    labelColor: Color,
    valueColor: Color,
    modifier: Modifier = Modifier,
    labelFontWeight: FontWeight = FontWeight.Normal,
    valueFontWeight: FontWeight = FontWeight.Medium,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = label,
            style = SainggikTheme.typography.bodySmall.copy(
                fontWeight = labelFontWeight,
            ),
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Text(
            text = value,
            style = SainggikTheme.typography.bodyMedium.copy(
                fontWeight = valueFontWeight,
                fontFeatureSettings = "tnum",
            ),
            color = valueColor,
            maxLines = 1,
        )
    }
}

@Composable
private fun CapacityProgressBar(
    status: IncomeCapacityStatus,
    allocationProgressPercent: Int,
    otherAllocatedPercent: Int,
    modifier: Modifier = Modifier,
) {
    if (status == IncomeCapacityStatus.EXCEEDS_REMAINING) {
        val allocatedFraction = (otherAllocatedPercent / 100f).coerceIn(0f, 0.96f)
        val overflowFraction = (1f - allocatedFraction).coerceAtLeast(0.04f)

        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(shape = SainggikTheme.shapes.full)
                .background(color = SainggikTheme.colors.surfaceContainerHigh),
        ) {
            if (allocatedFraction > 0f) {
                Box(
                    modifier = Modifier
                        .weight(allocatedFraction)
                        .fillMaxHeight()
                        .background(color = SainggikTheme.colors.outline),
                )
            }
            Box(
                modifier = Modifier
                    .weight(overflowFraction)
                    .fillMaxHeight()
                    .background(color = SainggikTheme.colors.error),
            )
        }
    } else {
        val progress = when (status) {
            IncomeCapacityStatus.EXHAUSTED -> 100
            IncomeCapacityStatus.NO_INCOME -> 0
            else -> allocationProgressPercent
        }
        SainggikProgressIndicator(
            modifier = modifier.fillMaxWidth(),
            progress = progress,
            showLabel = false,
            trackHeight = 8.dp,
            warningThreshold = 85,
            errorThreshold = 100,
            colors = SainggikProgressIndicatorDefaults.colors(
                errorColor = if (status == IncomeCapacityStatus.EXHAUSTED) {
                    SainggikTheme.colors.error
                } else {
                    SainggikTheme.colors.secondary
                },
            ),
        )
    }
}

@Composable
private fun CapacityCaption(
    state: BudgetManageState,
    rangeDisplay: String,
    modifier: Modifier = Modifier,
) {
    val status = state.capacityStatus
    val isError = status != IncomeCapacityStatus.AVAILABLE
    val captionColor by animateColorAsState(
        targetValue = if (isError) {
            SainggikTheme.colors.error
        } else {
            SainggikTheme.colors.onSurfaceVariant
        },
        animationSpec = tween(durationMillis = STATE_TRANSITION_MS),
        label = "CapacityCaptionColor",
    )

    val captionText = when (status) {
        IncomeCapacityStatus.LOADING -> return
        IncomeCapacityStatus.EXCEEDS_REMAINING -> stringResource(
            Res.string.desc_budget_income_shortfall,
            formatCurrency(state.amountShortfall, AppLocale.INDONESIA),
            formatCurrency(state.parsedAmountInput, AppLocale.INDONESIA),
            formatCurrency(state.remainingAvailableForBudget, AppLocale.INDONESIA),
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
                formatCurrency(state.remainingAfterInput, AppLocale.INDONESIA),
            )
        } else {
            stringResource(
                Res.string.desc_budget_income_current_allocated,
                state.otherAllocatedPercent,
            )
        }
    }

    Text(
        modifier = modifier.fillMaxWidth(),
        text = captionText,
        style = SainggikTheme.typography.bodySmall,
        color = captionColor,
    )
}

@Composable
private fun CapacityAlertBox(
    status: IncomeCapacityStatus,
    state: BudgetManageState,
    rangeDisplay: String,
    onUseRemainingClick: () -> Unit,
    onRecordIncomeClick: () -> Unit,
    onAdjustOtherBudgetsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val remainingFormatted = formatCurrency(
        amount = state.remainingAvailableForBudget,
        locale = AppLocale.INDONESIA,
    )
    val inputFormatted = formatCurrency(
        amount = state.parsedAmountInput,
        locale = AppLocale.INDONESIA,
    )

    val title = when (status) {
        IncomeCapacityStatus.EXCEEDS_REMAINING -> stringResource(
            Res.string.desc_budget_income_exceeds_title,
            inputFormatted,
            remainingFormatted,
        )

        IncomeCapacityStatus.EXHAUSTED -> if (state.isEditMode) {
            stringResource(Res.string.desc_budget_income_exhausted_title_edit)
        } else {
            stringResource(Res.string.desc_budget_income_exhausted_title_add)
        }

        IncomeCapacityStatus.NO_INCOME -> stringResource(
            Res.string.desc_budget_income_no_income_title,
        )

        IncomeCapacityStatus.LOADING,
        IncomeCapacityStatus.AVAILABLE,
        -> return
    }

    val body = when (status) {
        IncomeCapacityStatus.EXCEEDS_REMAINING -> stringResource(
            Res.string.desc_budget_income_exceeds_body,
            remainingFormatted,
            rangeDisplay,
        )

        IncomeCapacityStatus.EXHAUSTED -> stringResource(
            Res.string.desc_budget_income_exhausted_body,
            rangeDisplay,
        )

        IncomeCapacityStatus.NO_INCOME -> stringResource(
            Res.string.desc_budget_income_no_income_body,
            rangeDisplay,
        )

        IncomeCapacityStatus.LOADING,
        IncomeCapacityStatus.AVAILABLE,
        -> return
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = SainggikTheme.colors.errorContainer.copy(alpha = 0.65f),
                shape = SainggikTheme.shapes.large,
            )
            .padding(all = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            modifier = Modifier
                .padding(top = 1.dp)
                .size(18.dp),
            imageVector = SainggikIcon.ErrorOutline,
            contentDescription = null,
            tint = SainggikTheme.colors.error,
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = title,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onErrorContainer,
            )

            Text(
                text = body,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onErrorContainer,
            )

            Spacer(modifier = Modifier.height(6.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            ) {
                when (status) {
                    IncomeCapacityStatus.EXCEEDS_REMAINING -> {
                        SainggikButton(
                            text = stringResource(
                                Res.string.button_use_remaining_amount,
                                remainingFormatted,
                            ),
                            leadingIcon = SainggikIcon.CheckCircle,
                            size = SainggikButtonSize.ExtraSmall,
                            colors = SainggikButtonDefaults.primaryColors(),
                            onClick = onUseRemainingClick,
                        )

                        SainggikButton(
                            text = stringResource(Res.string.button_record_income),
                            leadingIcon = SainggikIcon.Add,
                            size = SainggikButtonSize.ExtraSmall,
                            colors = SainggikButtonDefaults.secondaryColors(
                                borderColor = SainggikTheme.colors.outlineVariant,
                            ),
                            onClick = onRecordIncomeClick,
                        )
                    }

                    IncomeCapacityStatus.EXHAUSTED -> {
                        SainggikButton(
                            text = stringResource(Res.string.button_record_income),
                            leadingIcon = SainggikIcon.Add,
                            size = SainggikButtonSize.ExtraSmall,
                            colors = SainggikButtonDefaults.primaryColors(),
                            onClick = onRecordIncomeClick,
                        )

                        if (state.otherAllocations.isNotEmpty()) {
                            SainggikButton(
                                text = stringResource(Res.string.button_adjust_other_budgets),
                                size = SainggikButtonSize.ExtraSmall,
                                colors = SainggikButtonDefaults.secondaryColors(
                                    contentColor = SainggikTheme.colors.onSurface,
                                    borderColor = SainggikTheme.colors.outlineVariant,
                                ),
                                onClick = onAdjustOtherBudgetsClick,
                            )
                        }
                    }

                    IncomeCapacityStatus.NO_INCOME -> {
                        SainggikButton(
                            text = stringResource(Res.string.button_record_income),
                            leadingIcon = SainggikIcon.Add,
                            size = SainggikButtonSize.ExtraSmall,
                            colors = SainggikButtonDefaults.primaryColors(),
                            onClick = onRecordIncomeClick,
                        )
                    }

                    IncomeCapacityStatus.LOADING,
                    IncomeCapacityStatus.AVAILABLE,
                    -> Unit
                }
            }
        }
    }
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
