package id.buaja.sainggik.core.ui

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
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import id.buaja.sainggik.core.designsystem.icon.collection.ErrorOutline
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

private const val CAPACITY_TRANSITION_MS = 160

enum class IncomeCapacityBadgeTone {
    HEALTHY,
    ERROR,
}

@Immutable
data class IncomeCapacityBreakdownItem(
    val label: String,
    val value: String,
    val valueColor: Color = Color.Unspecified,
)

@Immutable
data class IncomeCapacityAlertAction(
    val text: String,
    val onClick: () -> Unit,
    val leadingIcon: ImageVector? = null,
    val isPrimary: Boolean = true,
    val useNeutralContentColor: Boolean = false,
)

@Immutable
data class IncomeCapacityAlert(
    val title: String,
    val message: String,
    val actions: List<IncomeCapacityAlertAction>,
)

@Composable
fun IncomeCapacityCard(
    title: String,
    subtitle: String?,
    badgeText: String?,
    badgeTone: IncomeCapacityBadgeTone,
    isLoading: Boolean,
    loadingText: String,
    incomeLabel: String,
    incomeAmount: String,
    breakdownItems: List<IncomeCapacityBreakdownItem>,
    summaryLabel: String,
    summaryValue: String,
    isSummaryError: Boolean,
    progressPercent: Int,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    progressColor: Color = SainggikTheme.colors.secondary,
    existingProgressPercent: Int = 0,
    existingProgressColor: Color = SainggikTheme.colors.outline,
    overflowAllocatedPercent: Int? = null,
    captionText: String? = null,
    alert: IncomeCapacityAlert? = null,
) {
    var lastAlert by remember { mutableStateOf<IncomeCapacityAlert?>(null) }
    if (alert != null) {
        lastAlert = alert
    }

    val borderColor by animateColorAsState(
        targetValue = if (isError) {
            SainggikTheme.colors.error
        } else {
            SainggikTheme.colors.outlineVariant
        },
        animationSpec = tween(
            durationMillis = CAPACITY_TRANSITION_MS,
            easing = FastOutSlowInEasing,
        ),
        label = "IncomeCapacityCardBorderColor",
    )

    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        colors = SainggikCardDefaults.cardColors(
            containerColor = SainggikTheme.colors.surfaceContainerLowest,
            borderColor = borderColor,
        ),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = SainggikTheme.spacing.gutterSm),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = title,
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                )

                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = SainggikTheme.typography.bodySmall,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )
                }
            }

            AnimatedContent(
                targetState = badgeText to badgeTone,
                transitionSpec = {
                    fadeIn(
                        animationSpec = tween(durationMillis = CAPACITY_TRANSITION_MS),
                    ) togetherWith fadeOut(
                        animationSpec = tween(durationMillis = CAPACITY_TRANSITION_MS),
                    )
                },
                label = "IncomeCapacityBadgeTransition",
            ) { badge ->
                val text = badge.first ?: return@AnimatedContent
                val tone = badge.second
                StatusBadge(
                    text = text,
                    containerColor = when (tone) {
                        IncomeCapacityBadgeTone.HEALTHY -> SainggikTheme.colors.secondaryContainer
                        IncomeCapacityBadgeTone.ERROR -> SainggikTheme.colors.errorContainer
                    },
                    contentColor = when (tone) {
                        IncomeCapacityBadgeTone.HEALTHY -> SainggikTheme.colors.onSecondaryContainer
                        IncomeCapacityBadgeTone.ERROR -> SainggikTheme.colors.error
                    },
                    contentPadding = PaddingValues(
                        horizontal = 10.dp,
                        vertical = 4.dp,
                    ),
                )
            }
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

        if (isLoading) {
            Text(
                text = loadingText,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
            return@SainggikCard
        }

        IncomeCapacityBreakdownBox(
            incomeLabel = incomeLabel,
            incomeAmount = incomeAmount,
            breakdownItems = breakdownItems,
            summaryLabel = summaryLabel,
            summaryValue = summaryValue,
            isSummaryError = isSummaryError,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

        IncomeCapacityProgressBar(
            progressPercent = progressPercent,
            progressColor = progressColor,
            existingProgressPercent = existingProgressPercent,
            existingProgressColor = existingProgressColor,
            isError = isError,
            overflowAllocatedPercent = overflowAllocatedPercent,
        )

        if (!captionText.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

            val captionColor by animateColorAsState(
                targetValue = if (isError) {
                    SainggikTheme.colors.error
                } else {
                    SainggikTheme.colors.onSurfaceVariant
                },
                animationSpec = tween(durationMillis = CAPACITY_TRANSITION_MS),
                label = "IncomeCapacityCaptionColor",
            )

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = captionText,
                style = SainggikTheme.typography.bodySmall,
                color = captionColor,
            )
        }

        AnimatedVisibility(
            visible = alert != null,
            enter = expandVertically(
                animationSpec = tween(
                    durationMillis = CAPACITY_TRANSITION_MS,
                    easing = FastOutSlowInEasing,
                ),
                expandFrom = Alignment.Top,
            ) + fadeIn(
                animationSpec = tween(durationMillis = CAPACITY_TRANSITION_MS),
            ),
            exit = shrinkVertically(
                animationSpec = tween(
                    durationMillis = CAPACITY_TRANSITION_MS,
                    easing = FastOutSlowInEasing,
                ),
                shrinkTowards = Alignment.Top,
            ) + fadeOut(
                animationSpec = tween(durationMillis = CAPACITY_TRANSITION_MS),
            ),
        ) {
            lastAlert?.let { activeAlert ->
                Column {
                    Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))
                    IncomeCapacityAlertBox(alert = activeAlert)
                }
            }
        }
    }
}

@Composable
private fun IncomeCapacityBreakdownBox(
    incomeLabel: String,
    incomeAmount: String,
    breakdownItems: List<IncomeCapacityBreakdownItem>,
    summaryLabel: String,
    summaryValue: String,
    isSummaryError: Boolean,
    modifier: Modifier = Modifier,
) {
    val summaryValueColor by animateColorAsState(
        targetValue = if (isSummaryError) {
            SainggikTheme.colors.error
        } else {
            SainggikTheme.colors.success
        },
        animationSpec = tween(durationMillis = CAPACITY_TRANSITION_MS),
        label = "IncomeCapacitySummaryValueColor",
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
        IncomeCapacityBreakdownRow(
            label = incomeLabel,
            value = incomeAmount,
            labelColor = SainggikTheme.colors.onSurfaceVariant,
            valueColor = SainggikTheme.colors.onSurface,
            valueFontWeight = FontWeight.SemiBold,
        )

        breakdownItems.forEach { item ->
            IncomeCapacityBreakdownRow(
                label = item.label,
                value = item.value,
                labelColor = SainggikTheme.colors.onSurfaceVariant,
                valueColor = if (item.valueColor != Color.Unspecified) {
                    item.valueColor
                } else {
                    SainggikTheme.colors.onSurface
                },
            )
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            color = SainggikTheme.colors.outlineVariant,
        )

        IncomeCapacityBreakdownRow(
            label = summaryLabel,
            value = summaryValue,
            labelColor = SainggikTheme.colors.onSurface,
            valueColor = summaryValueColor,
            labelFontWeight = FontWeight.SemiBold,
            valueFontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun IncomeCapacityBreakdownRow(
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
private fun IncomeCapacityProgressBar(
    progressPercent: Int,
    progressColor: Color,
    existingProgressPercent: Int,
    existingProgressColor: Color,
    isError: Boolean,
    overflowAllocatedPercent: Int?,
    modifier: Modifier = Modifier,
) {
    if (overflowAllocatedPercent != null) {
        val allocatedFraction = (overflowAllocatedPercent / 100f).coerceIn(0f, 0.96f)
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
    } else if (!isError && existingProgressPercent > 0) {
        val existingFraction = (existingProgressPercent / 100f).coerceIn(0f, 1f)
        val totalFraction = (progressPercent / 100f).coerceIn(existingFraction, 1f)
        val newFraction = (totalFraction - existingFraction).coerceAtLeast(0f)
        val remainingFraction = (1f - totalFraction).coerceAtLeast(0f)

        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(shape = SainggikTheme.shapes.full)
                .background(color = SainggikTheme.colors.surfaceContainerHigh),
        ) {
            if (existingFraction > 0f) {
                Box(
                    modifier = Modifier
                        .weight(existingFraction)
                        .fillMaxHeight()
                        .background(color = existingProgressColor),
                )
            }
            if (newFraction > 0f) {
                Box(
                    modifier = Modifier
                        .weight(newFraction)
                        .fillMaxHeight()
                        .background(color = progressColor),
                )
            }
            if (remainingFraction > 0f) {
                Spacer(modifier = Modifier.weight(remainingFraction))
            }
        }
    } else {
        val resolvedColor = if (isError) {
            SainggikTheme.colors.error
        } else {
            progressColor
        }
        SainggikProgressIndicator(
            modifier = modifier.fillMaxWidth(),
            progress = progressPercent,
            showLabel = false,
            trackHeight = 8.dp,
            warningThreshold = 101,
            errorThreshold = if (isError) 0 else 101,
            colors = SainggikProgressIndicatorDefaults.colors(
                healthyColor = resolvedColor,
                warningColor = resolvedColor,
                errorColor = SainggikTheme.colors.error,
            ),
        )
    }
}

@Composable
private fun IncomeCapacityAlertBox(
    alert: IncomeCapacityAlert,
    modifier: Modifier = Modifier,
) {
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
                text = alert.title,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onErrorContainer,
            )

            Text(
                text = alert.message,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onErrorContainer,
            )

            if (alert.actions.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                    verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                ) {
                    alert.actions.forEach { action ->
                        val colors = if (action.isPrimary) {
                            SainggikButtonDefaults.primaryColors()
                        } else {
                            SainggikButtonDefaults.secondaryColors(
                                contentColor = if (action.useNeutralContentColor) {
                                    SainggikTheme.colors.onSurface
                                } else {
                                    SainggikTheme.colors.primary
                                },
                                borderColor = SainggikTheme.colors.outlineVariant,
                            )
                        }
                        SainggikButton(
                            text = action.text,
                            leadingIcon = action.leadingIcon,
                            size = SainggikButtonSize.ExtraSmall,
                            colors = colors,
                            onClick = action.onClick,
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun IncomeCapacityCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterLg),
        ) {
            IncomeCapacityCard(
                title = "Kapasitas Dana Pemasukan",
                subtitle = "Rentang 25 Jan – 24 Feb 2027",
                badgeText = "Dana Cukup",
                badgeTone = IncomeCapacityBadgeTone.HEALTHY,
                isLoading = false,
                loadingText = "Memuat...",
                incomeLabel = "Pemasukan di rentang ini",
                incomeAmount = "Rp 5.000.000",
                breakdownItems = listOf(
                    IncomeCapacityBreakdownItem(
                        label = "Total budget dipilih (3)",
                        value = "Rp 4.200.000",
                        valueColor = SainggikTheme.colors.primary,
                    ),
                ),
                summaryLabel = "Sisa dana tersedia",
                summaryValue = "Rp 800.000",
                isSummaryError = false,
                progressPercent = 84,
                progressColor = SainggikTheme.colors.primary,
            )

            IncomeCapacityCard(
                title = "Kapasitas Dana Pemasukan",
                subtitle = "Rentang 25 Jan – 24 Feb 2027",
                badgeText = "Dana Kurang",
                badgeTone = IncomeCapacityBadgeTone.ERROR,
                isLoading = false,
                loadingText = "Memuat...",
                incomeLabel = "Pemasukan di rentang ini",
                incomeAmount = "Rp 5.000.000",
                breakdownItems = listOf(
                    IncomeCapacityBreakdownItem(
                        label = "Total budget dipilih (4)",
                        value = "Rp 5.700.000",
                        valueColor = SainggikTheme.colors.error,
                    ),
                ),
                summaryLabel = "Kekurangan dana",
                summaryValue = "-Rp 700.000",
                isSummaryError = true,
                isError = true,
                progressPercent = 100,
                alert = IncomeCapacityAlert(
                    title = "Total budget melebihi pemasukan Rp 700.000",
                    message = "Kurangi limit beberapa kategori, hapus centang yang belum mendesak, atau catat pemasukan baru di rentang ini.",
                    actions = listOf(
                        IncomeCapacityAlertAction(
                            text = "Catat Pemasukan",
                            leadingIcon = SainggikIcon.Add,
                            onClick = {},
                        ),
                    ),
                ),
            )
        }
    }
}
