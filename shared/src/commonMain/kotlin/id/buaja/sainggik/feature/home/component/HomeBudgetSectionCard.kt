package id.buaja.sainggik.feature.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicator
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Info
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingDown
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.InfoBanner
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.home.contract.HomeState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_home_setup_budget_now
import sainggik.shared.generated.resources.desc_home_budget_empty
import sainggik.shared.generated.resources.desc_home_first_cycle_info
import sainggik.shared.generated.resources.label_home_comparison_periods
import sainggik.shared.generated.resources.label_home_cycle_period
import sainggik.shared.generated.resources.label_home_delta_controlled
import sainggik.shared.generated.resources.label_home_delta_increased
import sainggik.shared.generated.resources.label_home_delta_same
import sainggik.shared.generated.resources.label_home_detail
import sainggik.shared.generated.resources.label_home_exceeded_amount
import sainggik.shared.generated.resources.label_home_from_amount
import sainggik.shared.generated.resources.label_home_limit_amount
import sainggik.shared.generated.resources.label_home_of_limit
import sainggik.shared.generated.resources.label_home_remaining_amount
import sainggik.shared.generated.resources.label_home_spent_amount
import sainggik.shared.generated.resources.label_home_top_categories
import sainggik.shared.generated.resources.label_home_used_percent
import sainggik.shared.generated.resources.title_home_active_budget
import sainggik.shared.generated.resources.title_home_budget_comparison
import sainggik.shared.generated.resources.title_home_budget_empty
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun HomeBudgetSection(
    budgetSection: HomeState.BudgetSection,
    onDetailClick: () -> Unit,
    onSetupBudgetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
    ) {
        when (budgetSection) {
            HomeState.BudgetSection.None -> {
                HomeSectionHeader(
                    title = stringResource(Res.string.title_home_budget_comparison),
                )
                HomeBudgetEmptyCard(
                    onSetupBudgetClick = onSetupBudgetClick,
                )
            }

            is HomeState.BudgetSection.Comparison -> {
                HomeSectionHeader(
                    title = stringResource(Res.string.title_home_budget_comparison),
                    actionText = stringResource(Res.string.label_home_detail),
                    onActionClick = onDetailClick,
                )
                HomeBudgetComparisonCard(
                    comparison = budgetSection,
                )
            }

            is HomeState.BudgetSection.FirstCycle -> {
                HomeSectionHeader(
                    title = stringResource(Res.string.title_home_active_budget),
                    actionText = stringResource(Res.string.label_home_detail),
                    onActionClick = onDetailClick,
                )
                HomeFirstCycleBudgetCard(
                    firstCycle = budgetSection,
                )
            }
        }
    }
}

@Composable
private fun HomeBudgetEmptyCard(
    onSetupBudgetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(all = SainggikTheme.spacing.section),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconBadge(
            icon = SainggikIcon.Budget,
            containerSize = 56.dp,
            iconSize = 26.dp,
            shape = CircleShape,
            containerColor = SainggikTheme.colors.primary,
            iconTint = SainggikTheme.colors.onPrimary,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

        Text(
            text = stringResource(Res.string.title_home_budget_empty),
            style = SainggikTheme.typography.titleLarge,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXs))

        Text(
            text = stringResource(Res.string.desc_home_budget_empty),
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        SainggikButton(
            text = stringResource(Res.string.button_home_setup_budget_now),
            leadingIcon = SainggikIcon.Add,
            size = SainggikButtonSize.Medium,
            onClick = onSetupBudgetClick,
        )
    }
}

@Composable
private fun HomeBudgetComparisonCard(
    comparison: HomeState.BudgetSection.Comparison,
    modifier: Modifier = Modifier,
) {
    val badgeIcon = if (comparison.isIncreased) {
        SainggikIcon.TrendingUp
    } else {
        SainggikIcon.TrendingDown
    }
    val badgeContainerColor = if (comparison.isIncreased) {
        SainggikTheme.colors.tertiaryContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = if (comparison.isIncreased) {
        SainggikTheme.colors.onTertiaryContainer
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }

    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(
                        Res.string.label_home_comparison_periods,
                        comparison.primaryShortLabel,
                        comparison.referenceShortLabel,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Text(
                    text = formatCurrency(
                        amount = comparison.primaryTotalSpent.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    ),
                    style = SainggikTheme.typography.headlineMedium,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = stringResource(
                        Res.string.label_home_from_amount,
                        formatCurrency(
                            amount = comparison.baselineTotalSpent.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }

            StatusBadge(
                text = formatHomeDeltaBadge(comparison.overallDeltaPercent),
                leadingIcon = badgeIcon,
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        if (comparison.items.isNotEmpty()) {
            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            HorizontalDivider(color = SainggikTheme.colors.outlineVariant)

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(Res.string.label_home_top_categories),
                    style = SainggikTheme.typography.labelLarge,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    LegendDot(
                        color = SainggikTheme.colors.primary,
                        label = comparison.primaryShortLabel,
                    )
                    LegendDot(
                        color = SainggikTheme.colors.outlineVariant,
                        label = comparison.referenceShortLabel,
                    )
                }
            }

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterLg),
            ) {
                comparison.items.forEach { item ->
                    HomeComparisonCategoryRow(item = item)
                }
            }
        }
    }
}

@Composable
private fun HomeComparisonCategoryRow(
    item: HomeState.ComparisonItem,
    modifier: Modifier = Modifier,
) {
    val maxSpent = maxOf(item.primarySpent, item.baselineSpent).takeIf { it > 0.0 } ?: 1.0
    val primaryRatio = (item.primarySpent / maxSpent).toFloat().coerceIn(0f, 1f)
    val baselineRatio = (item.baselineSpent / maxSpent).toFloat().coerceIn(0f, 1f)

    val iconContainerColor = if (item.isIncreased) {
        SainggikTheme.colors.tertiaryContainer
    } else {
        SainggikTheme.colors.surfaceContainer
    }
    val iconTint = if (item.isIncreased) {
        SainggikTheme.colors.tertiary
    } else {
        SainggikTheme.colors.primary
    }
    val primaryBarColor = if (item.isIncreased) {
        SainggikTheme.colors.tertiary
    } else {
        SainggikTheme.colors.secondary
    }
    val badgeContainerColor = if (item.isIncreased) {
        SainggikTheme.colors.tertiaryContainer
    } else {
        SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = if (item.isIncreased) {
        SainggikTheme.colors.onTertiaryContainer
    } else {
        SainggikTheme.colors.onSecondaryContainer
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconBadge(
                icon = resolveCategoryIcon(
                    iconResourceName = item.iconResourceName,
                    categoryName = item.name,
                ),
                containerSize = 36.dp,
                iconSize = 18.dp,
                shape = CircleShape,
                containerColor = iconContainerColor,
                iconTint = iconTint,
            )

            Text(
                modifier = Modifier.weight(1f),
                text = item.name,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            StatusBadge(
                text = formatHomeDeltaBadge(item.deltaPercent),
                leadingIcon = if (item.isIncreased) {
                    SainggikIcon.TrendingUp
                } else {
                    SainggikIcon.TrendingDown
                },
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        DualComparisonBarRow(
            ratio = primaryRatio,
            barColor = primaryBarColor,
            amountText = formatCurrency(
                amount = item.primarySpent.roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
            amountColor = SainggikTheme.colors.onSurface,
        )

        DualComparisonBarRow(
            ratio = baselineRatio,
            barColor = SainggikTheme.colors.outlineVariant,
            amountText = formatCurrency(
                amount = item.baselineSpent.roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
            amountColor = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun DualComparisonBarRow(
    ratio: Float,
    barColor: Color,
    amountText: String,
    amountColor: Color,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(shape = CircleShape)
                .background(color = SainggikTheme.colors.surfaceContainer),
        ) {
            if (ratio > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction = ratio.coerceAtLeast(0.04f))
                        .height(8.dp)
                        .clip(shape = CircleShape)
                        .background(color = barColor),
                )
            }
        }

        Text(
            modifier = Modifier.width(96.dp),
            text = amountText,
            style = SainggikTheme.typography.monoSmall,
            color = amountColor,
            textAlign = TextAlign.End,
            maxLines = 1,
        )
    }
}

@Composable
private fun LegendDot(
    color: Color,
    label: String,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(shape = CircleShape)
                .background(color = color),
        )

        Text(
            text = label,
            style = SainggikTheme.typography.labelSmall,
            color = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun HomeFirstCycleBudgetCard(
    firstCycle: HomeState.BudgetSection.FirstCycle,
    modifier: Modifier = Modifier,
) {
    val badgeContainerColor = when {
        firstCycle.usedPercentage >= 100 -> SainggikTheme.colors.errorContainer
        firstCycle.usedPercentage >= 80 -> SainggikTheme.colors.tertiaryContainer
        else -> SainggikTheme.colors.secondaryContainer
    }
    val badgeContentColor = when {
        firstCycle.usedPercentage >= 100 -> SainggikTheme.colors.onErrorContainer
        firstCycle.usedPercentage >= 80 -> SainggikTheme.colors.onTertiaryContainer
        else -> SainggikTheme.colors.onSecondaryContainer
    }

    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(all = SainggikTheme.spacing.gutterLg),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(
                        Res.string.label_home_cycle_period,
                        firstCycle.periodLabel,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Text(
                        text = formatCurrency(
                            amount = firstCycle.totalSpent.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                        style = SainggikTheme.typography.titleLarge,
                        color = SainggikTheme.colors.onSurface,
                    )

                    Text(
                        text = stringResource(
                            Res.string.label_home_of_limit,
                            formatCurrency(
                                amount = firstCycle.totalLimit.roundToLong(),
                                locale = AppLocale.INDONESIA,
                            ),
                        ),
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )
                }
            }

            StatusBadge(
                text = stringResource(
                    Res.string.label_home_used_percent,
                    firstCycle.usedPercentage,
                ),
                leadingIcon = SainggikIcon.CheckCircle,
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        firstCycle.topCategory?.let { category ->
            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            HorizontalDivider(color = SainggikTheme.colors.outlineVariant)

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconBadge(
                    icon = resolveCategoryIcon(
                        iconResourceName = category.iconResourceName,
                        categoryName = category.name,
                    ),
                    containerSize = 36.dp,
                    iconSize = 18.dp,
                    shape = CircleShape,
                )

                Text(
                    modifier = Modifier.weight(1f),
                    text = category.name,
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = if (category.isExceeded) {
                        stringResource(
                            Res.string.label_home_exceeded_amount,
                            formatCurrency(
                                amount = abs(category.remainingAmount).roundToLong(),
                                locale = AppLocale.INDONESIA,
                            ),
                        )
                    } else {
                        stringResource(
                            Res.string.label_home_remaining_amount,
                            formatCurrency(
                                amount = category.remainingAmount.roundToLong(),
                                locale = AppLocale.INDONESIA,
                            ),
                        )
                    },
                    style = SainggikTheme.typography.labelLarge,
                    color = if (category.isExceeded) {
                        SainggikTheme.colors.error
                    } else {
                        SainggikTheme.colors.success
                    },
                )
            }

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

            SainggikProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                progress = category.progress,
                showLabel = false,
            )

            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXs))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(
                        Res.string.label_home_spent_amount,
                        formatCurrency(
                            amount = category.spentAmount.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Text(
                    text = stringResource(
                        Res.string.label_home_limit_amount,
                        formatCurrency(
                            amount = category.budgetAmount.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        ),
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

        InfoBanner(
            icon = SainggikIcon.Info,
            message = stringResource(Res.string.desc_home_first_cycle_info),
            containerColor = SainggikTheme.colors.surfaceContainerLow,
            contentColor = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun formatHomeDeltaBadge(deltaPercent: Int): String {
    return when {
        deltaPercent > 0 -> stringResource(Res.string.label_home_delta_increased, deltaPercent)
        deltaPercent < 0 -> stringResource(Res.string.label_home_delta_controlled, deltaPercent)
        else -> stringResource(Res.string.label_home_delta_same)
    }
}

@Preview(heightDp = 1100)
@Composable
private fun HomeBudgetSectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.section),
        ) {
            HomeBudgetSection(
                budgetSection = previewHomeActiveState().budgetSection,
                onDetailClick = {},
                onSetupBudgetClick = {},
            )

            HomeBudgetSection(
                budgetSection = HomeState.BudgetSection.FirstCycle(
                    periodLabel = "25 Des 2026 – 24 Jan 2027",
                    totalSpent = 850_000.0,
                    totalLimit = 1_500_000.0,
                    usedPercentage = 57,
                    topCategory = HomeState.FirstCycleCategory(
                        name = "Makanan & Minuman",
                        iconResourceName = "ic_food",
                        spentAmount = 850_000.0,
                        budgetAmount = 1_500_000.0,
                        remainingAmount = 650_000.0,
                        progress = 57,
                    ),
                ),
                onDetailClick = {},
                onSetupBudgetClick = {},
            )

            HomeBudgetSection(
                budgetSection = HomeState.BudgetSection.None,
                onDetailClick = {},
                onSetupBudgetClick = {},
            )
        }
    }
}
