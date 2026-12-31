package id.buaja.sainggik.feature.budget.bulk.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Lock
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.ui.transformations.ThousandSeparatorVisualTransformation
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.budget.bulk.contract.BudgetBulkManageState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_bulk_active_limit
import sainggik.shared.generated.resources.label_budget_bulk_already_set_badge
import sainggik.shared.generated.resources.label_budget_bulk_tap_to_set
import sainggik.shared.generated.resources.label_budget_max_limit

private const val CARD_TRANSITION_MS = 160

@Composable
internal fun BulkBudgetCategoryCard(
    item: BudgetBulkManageState.CategoryBudgetItem,
    maxAllowedAmount: Long?,
    onToggleClick: () -> Unit,
    onAmountChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
    activeLimitAmount: Long? = null,
) {
    val isError = item.isSelected && maxAllowedAmount != null
    val visualTransformation = remember { ThousandSeparatorVisualTransformation() }

    val containerColor = when {
        item.isAlreadyBudgeted -> SainggikTheme.colors.surfaceContainerLow
        else -> SainggikTheme.colors.surfaceContainerLowest
    }

    val borderColor by animateColorAsState(
        targetValue = when {
            isError -> SainggikTheme.colors.error
            item.isSelected -> SainggikTheme.colors.primary
            else -> SainggikTheme.colors.outlineVariant
        },
        animationSpec = tween(durationMillis = CARD_TRANSITION_MS),
        label = "BulkCategoryBorderColor",
    )

    val iconContainerColor by animateColorAsState(
        targetValue = when {
            isError -> SainggikTheme.colors.errorContainer
            item.isSelected -> SainggikTheme.colors.primary.copy(alpha = 0.14f)
            else -> SainggikTheme.colors.surfaceContainerHigh
        },
        animationSpec = tween(durationMillis = CARD_TRANSITION_MS),
        label = "BulkCategoryIconContainerColor",
    )

    val iconTint by animateColorAsState(
        targetValue = when {
            isError -> SainggikTheme.colors.error
            item.isSelected -> SainggikTheme.colors.primary
            else -> SainggikTheme.colors.onSurfaceVariant
        },
        animationSpec = tween(durationMillis = CARD_TRANSITION_MS),
        label = "BulkCategoryIconTint",
    )

    val shape = SainggikTheme.shapes.extraLarge
    val borderWidth = if (item.isSelected) 1.5.dp else 1.dp

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = shape)
            .background(color = containerColor, shape = shape)
            .border(width = borderWidth, color = borderColor, shape = shape)
            .clickable(enabled = !item.isAlreadyBudgeted, onClick = onToggleClick)
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            SelectionIndicator(
                isAlreadyBudgeted = item.isAlreadyBudgeted,
                isSelected = item.isSelected,
                isError = isError,
            )

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(shape = CircleShape)
                    .background(color = iconContainerColor, shape = CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    modifier = Modifier.size(18.dp),
                    imageVector = resolveCategoryIcon(
                        iconResourceName = item.iconResourceName,
                        categoryName = item.name,
                    ),
                    contentDescription = null,
                    tint = iconTint,
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(1.dp),
            ) {
                Text(
                    text = item.name,
                    style = SainggikTheme.typography.titleSmall,
                    color = if (item.isAlreadyBudgeted) {
                        SainggikTheme.colors.onSurfaceVariant
                    } else {
                        SainggikTheme.colors.onSurface
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                when {
                    item.isAlreadyBudgeted -> {
                        val subtitleText = if (activeLimitAmount != null) {
                            val formattedLimit = remember(activeLimitAmount) {
                                formatCurrency(
                                    amount = activeLimitAmount,
                                    locale = AppLocale.INDONESIA,
                                )
                            }
                            stringResource(
                                Res.string.label_budget_bulk_active_limit,
                                formattedLimit,
                            )
                        } else {
                            stringResource(Res.string.label_budget_bulk_already_set_badge)
                        }
                        Text(
                            text = subtitleText,
                            style = SainggikTheme.typography.bodySmall.copy(
                                fontFeatureSettings = "tnum",
                            ),
                            color = SainggikTheme.colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }

                    !item.isSelected -> {
                        Text(
                            text = stringResource(Res.string.label_budget_bulk_tap_to_set),
                            style = SainggikTheme.typography.bodySmall,
                            color = SainggikTheme.colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            if (item.isAlreadyBudgeted) {
                Row(
                    modifier = Modifier
                        .clip(shape = SainggikTheme.shapes.full)
                        .background(
                            color = SainggikTheme.colors.surfaceContainerHigh,
                            shape = SainggikTheme.shapes.full,
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 4.dp,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        modifier = Modifier.size(12.dp),
                        imageVector = SainggikIcon.Lock,
                        contentDescription = null,
                        tint = SainggikTheme.colors.onSurfaceVariant,
                    )
                    Text(
                        text = stringResource(Res.string.label_budget_bulk_already_set_badge),
                        style = SainggikTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Medium,
                        ),
                        color = SainggikTheme.colors.onSurfaceVariant,
                        maxLines = 1,
                    )
                }
            } else if (isError) {
                val formattedMax = remember(maxAllowedAmount) {
                    formatCurrency(
                        amount = maxAllowedAmount,
                        locale = AppLocale.INDONESIA,
                    )
                }
                Text(
                    text = stringResource(
                        Res.string.label_budget_max_limit,
                        formattedMax,
                    ),
                    style = SainggikTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Medium,
                        fontFeatureSettings = "tnum",
                    ),
                    color = SainggikTheme.colors.error,
                    maxLines = 1,
                )
            }
        }

        if (item.isSelected && !item.isAlreadyBudgeted) {
            Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

            val inputBorderColor = if (isError) {
                SainggikTheme.colors.error.copy(alpha = 0.5f)
            } else {
                SainggikTheme.colors.outlineVariant
            }
            val amountTextColor = if (isError) {
                SainggikTheme.colors.error
            } else {
                SainggikTheme.colors.onSurface
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .clip(shape = SainggikTheme.shapes.full)
                    .background(
                        color = SainggikTheme.colors.surfaceContainerLow,
                        shape = SainggikTheme.shapes.full,
                    )
                    .border(
                        width = 1.dp,
                        color = inputBorderColor,
                        shape = SainggikTheme.shapes.full,
                    )
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = "Rp",
                    style = SainggikTheme.typography.labelMedium,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                BasicTextField(
                    modifier = Modifier.weight(1f),
                    value = item.amountInput,
                    onValueChange = onAmountChanged,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                    ),
                    visualTransformation = visualTransformation,
                    textStyle = SainggikTheme.typography.titleMedium.copy(
                        color = amountTextColor,
                        fontFeatureSettings = "tnum",
                    ),
                    cursorBrush = SolidColor(
                        if (isError) SainggikTheme.colors.error else SainggikTheme.colors.primary,
                    ),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterStart,
                        ) {
                            if (item.amountInput.isEmpty()) {
                                Text(
                                    text = "0",
                                    style = SainggikTheme.typography.titleMedium.copy(
                                        fontFeatureSettings = "tnum",
                                    ),
                                    color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.5f),
                                )
                            }
                            innerTextField()
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun SelectionIndicator(
    isAlreadyBudgeted: Boolean,
    isSelected: Boolean,
    isError: Boolean,
) {
    when {
        isAlreadyBudgeted -> {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(shape = CircleShape)
                    .background(
                        color = SainggikTheme.colors.secondaryContainer,
                        shape = CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                CheckmarkIcon(
                    modifier = Modifier.size(12.dp),
                    color = SainggikTheme.colors.onSecondaryContainer,
                )
            }
        }

        isSelected -> {
            val circleColor by animateColorAsState(
                targetValue = if (isError) {
                    SainggikTheme.colors.error
                } else {
                    SainggikTheme.colors.primary
                },
                animationSpec = tween(durationMillis = CARD_TRANSITION_MS),
                label = "SelectionCircleColor",
            )
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(shape = CircleShape)
                    .background(color = circleColor, shape = CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                CheckmarkIcon(
                    modifier = Modifier.size(12.dp),
                    color = Color.White,
                )
            }
        }

        else -> {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(shape = CircleShape)
                    .border(
                        width = 1.5.dp,
                        color = SainggikTheme.colors.outlineVariant,
                        shape = CircleShape,
                    ),
            )
        }
    }
}

@Composable
private fun CheckmarkIcon(
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val path = Path().apply {
            moveTo(size.width * 0.16f, size.height * 0.52f)
            lineTo(size.width * 0.41f, size.height * 0.77f)
            lineTo(size.width * 0.84f, size.height * 0.25f)
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = size.minDimension * 0.18f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )
    }
}

@Preview
@Composable
private fun BulkBudgetCategoryCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            BulkBudgetCategoryCard(
                item = BudgetBulkManageState.CategoryBudgetItem(
                    categoryId = 1L,
                    name = "Makanan Sehari-hari",
                    iconResourceName = "ic_food",
                    isSelected = true,
                    amountInput = "2000000",
                ),
                maxAllowedAmount = null,
                onToggleClick = {},
                onAmountChanged = {},
            )

            BulkBudgetCategoryCard(
                item = BudgetBulkManageState.CategoryBudgetItem(
                    categoryId = 2L,
                    name = "Belanja",
                    iconResourceName = "ic_shopping",
                    isSelected = true,
                    amountInput = "800000",
                ),
                maxAllowedAmount = 100_000L,
                onToggleClick = {},
                onAmountChanged = {},
            )

            BulkBudgetCategoryCard(
                item = BudgetBulkManageState.CategoryBudgetItem(
                    categoryId = 3L,
                    name = "Hiburan",
                    iconResourceName = "ic_entertainment",
                    isSelected = false,
                ),
                maxAllowedAmount = null,
                onToggleClick = {},
                onAmountChanged = {},
            )

            BulkBudgetCategoryCard(
                item = BudgetBulkManageState.CategoryBudgetItem(
                    categoryId = 4L,
                    name = "Makanan Sehari-hari",
                    iconResourceName = "ic_food",
                    isAlreadyBudgeted = true,
                ),
                activeLimitAmount = 1_500_000L,
                maxAllowedAmount = null,
                onToggleClick = {},
                onAmountChanged = {},
            )
        }
    }
}
