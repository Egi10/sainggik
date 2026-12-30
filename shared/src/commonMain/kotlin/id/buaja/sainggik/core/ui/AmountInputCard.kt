@file:Suppress("DEPRECATION")

package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikCardDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.SouthWest
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.transformations.ThousandSeparatorVisualTransformation
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_currency_rp

@Immutable
data class AmountPreset(
    val label: String,
    val amount: Long,
)

@Immutable
data class AmountInputCardColors(
    val containerColor: Color,
    val borderColor: Color,
    val labelColor: Color,
    val prefixColor: Color,
    val amountColor: Color,
    val placeholderColor: Color,
    val cursorColor: Color,
    val dividerColor: Color,
    val presetContainerColor: Color,
    val selectedPresetContainerColor: Color,
    val presetContentColor: Color,
)

object AmountInputCardDefaults {
    const val DEFAULT_MAX_DIGITS = 12

    @Composable
    fun defaultColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        labelColor: Color = SainggikTheme.colors.onSurfaceVariant,
        prefixColor: Color = SainggikTheme.colors.onSurfaceVariant,
        amountColor: Color = SainggikTheme.colors.onSurface,
        placeholderColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.4f),
        cursorColor: Color = SainggikTheme.colors.primary,
        dividerColor: Color = SainggikTheme.colors.outlineVariant,
        presetContainerColor: Color = SainggikTheme.colors.surfaceContainer,
        selectedPresetContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        presetContentColor: Color = SainggikTheme.colors.onSurface,
    ): AmountInputCardColors = AmountInputCardColors(
        containerColor = containerColor,
        borderColor = borderColor,
        labelColor = labelColor,
        prefixColor = prefixColor,
        amountColor = amountColor,
        placeholderColor = placeholderColor,
        cursorColor = cursorColor,
        dividerColor = dividerColor,
        presetContainerColor = presetContainerColor,
        selectedPresetContainerColor = selectedPresetContainerColor,
        presetContentColor = presetContentColor,
    )

    @Composable
    fun incomeColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        labelColor: Color = SainggikTheme.colors.onSurfaceVariant,
        prefixColor: Color = SainggikTheme.colors.success,
        amountColor: Color = SainggikTheme.colors.success,
        placeholderColor: Color = SainggikTheme.colors.success.copy(alpha = 0.4f),
        cursorColor: Color = SainggikTheme.colors.success,
        dividerColor: Color = SainggikTheme.colors.outlineVariant,
        presetContainerColor: Color = SainggikTheme.colors.surfaceContainer,
        selectedPresetContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        presetContentColor: Color = SainggikTheme.colors.onSurface,
    ): AmountInputCardColors = defaultColors(
        containerColor = containerColor,
        borderColor = borderColor,
        labelColor = labelColor,
        prefixColor = prefixColor,
        amountColor = amountColor,
        placeholderColor = placeholderColor,
        cursorColor = cursorColor,
        dividerColor = dividerColor,
        presetContainerColor = presetContainerColor,
        selectedPresetContainerColor = selectedPresetContainerColor,
        presetContentColor = presetContentColor,
    )

    @Composable
    fun errorColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        borderColor: Color = SainggikTheme.colors.error,
        labelColor: Color = SainggikTheme.colors.error,
        prefixColor: Color = SainggikTheme.colors.error,
        amountColor: Color = SainggikTheme.colors.error,
        placeholderColor: Color = SainggikTheme.colors.error,
        cursorColor: Color = SainggikTheme.colors.error,
        dividerColor: Color = SainggikTheme.colors.error,
        presetContainerColor: Color = SainggikTheme.colors.surfaceContainer,
        selectedPresetContainerColor: Color = SainggikTheme.colors.surfaceContainerHigh,
        presetContentColor: Color = SainggikTheme.colors.onSurface,
    ): AmountInputCardColors = defaultColors(
        containerColor = containerColor,
        borderColor = borderColor,
        labelColor = labelColor,
        prefixColor = prefixColor,
        amountColor = amountColor,
        placeholderColor = placeholderColor,
        cursorColor = cursorColor,
        dividerColor = dividerColor,
        presetContainerColor = presetContainerColor,
        selectedPresetContainerColor = selectedPresetContainerColor,
        presetContentColor = presetContentColor,
    )
}

@Composable
fun AmountInputCard(
    label: String,
    amountInput: String,
    onAmountChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
    presets: List<AmountPreset> = emptyList(),
    onPresetClick: (Long) -> Unit = {},
    selectedPresetAmount: Long? = null,
    currencyPrefix: String = stringResource(Res.string.label_currency_rp),
    placeholder: String = "0",
    badgeText: String? = null,
    badgeLeadingIcon: ImageVector? = null,
    badgeContainerColor: Color = SainggikTheme.colors.secondaryContainer,
    badgeContentColor: Color = SainggikTheme.colors.onSecondaryContainer,
    trailingLabel: String? = null,
    trailingLabelColor: Color = SainggikTheme.colors.onSurfaceVariant,
    isError: Boolean = false,
    maxDigits: Int = AmountInputCardDefaults.DEFAULT_MAX_DIGITS,
    colors: AmountInputCardColors = AmountInputCardDefaults.defaultColors(),
) {
    val resolvedColors = if (isError) {
        AmountInputCardDefaults.errorColors(
            containerColor = colors.containerColor,
            presetContainerColor = colors.presetContainerColor,
            selectedPresetContainerColor = colors.selectedPresetContainerColor,
            presetContentColor = colors.presetContentColor,
        )
    } else {
        colors
    }

    val visualTransformation = remember {
        ThousandSeparatorVisualTransformation()
    }

    SainggikCard(
        modifier = modifier,
        colors = SainggikCardDefaults.cardColors(
            containerColor = resolvedColors.containerColor,
            borderColor = resolvedColors.borderColor,
        ),
        contentPadding = PaddingValues(all = 20.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier
                    .weight(1f),
                text = label,
                style = SainggikTheme.typography.labelMedium,
                color = resolvedColors.labelColor,
            )

            badgeText?.let { text ->
                StatusBadge(
                    text = text,
                    leadingIcon = badgeLeadingIcon,
                    containerColor = badgeContainerColor,
                    contentColor = badgeContentColor,
                )
            }

            trailingLabel?.let { text ->
                Text(
                    text = text,
                    style = SainggikTheme.typography.labelMedium,
                    color = trailingLabelColor,
                )
            }
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm
            ),
            verticalAlignment = Alignment.Bottom,
        ) {
            Text(
                modifier = Modifier
                    .padding(
                        bottom = 2.dp
                    ),
                text = currencyPrefix,
                style = SainggikTheme.typography.headlineMedium,
                color = resolvedColors.prefixColor,
            )

            BasicTextField(
                modifier = Modifier
                    .weight(1f),
                value = amountInput,
                onValueChange = { newValue ->
                    val sanitized = newValue.filter {
                        it.isDigit()
                    }.take(maxDigits)
                    if (sanitized != amountInput) {
                        onAmountChanged(sanitized)
                    }
                },
                textStyle = SainggikTheme.typography.displayLargeMobile.copy(
                    color = resolvedColors.amountColor,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done,
                ),
                singleLine = true,
                visualTransformation = visualTransformation,
                cursorBrush = SolidColor(resolvedColors.cursorColor),
                decorationBox = { innerTextField ->
                    Box(
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (amountInput.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = SainggikTheme.typography.displayLargeMobile,
                                color = resolvedColors.placeholderColor,
                            )
                        }
                        innerTextField()
                    }
                },
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        HorizontalDivider(
            color = resolvedColors.dividerColor,
        )

        if (presets.isNotEmpty()) {
            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd)
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            ) {
                presets.forEach { preset ->
                    val isSelected = selectedPresetAmount != null &&
                            (selectedPresetAmount == preset.amount)
                    AmountPresetPill(
                        label = preset.label,
                        containerColor = if (isSelected) {
                            resolvedColors.selectedPresetContainerColor
                        } else {
                            resolvedColors.presetContainerColor
                        },
                        contentColor = resolvedColors.presetContentColor,
                        onClick = { onPresetClick(preset.amount) },
                    )
                }
            }
        }
    }
}

@Composable
private fun AmountPresetPill(
    label: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(shape = SainggikTheme.shapes.full)
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full,
            )
            .rippleClickable(
                onClick = onClick,
                role = Role.Button,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterMd,
                vertical = SainggikTheme.spacing.gutterXs,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelMedium,
            color = contentColor,
        )
    }
}

@Preview
@Composable
private fun AmountInputCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            AmountInputCard(
                label = "Batas Anggaran (Limit)",
                amountInput = "1500000",
                onAmountChanged = {},
                presets = listOf(
                    AmountPreset(label = "500 rb", amount = 500_000L),
                    AmountPreset(label = "1 jt", amount = 1_000_000L),
                    AmountPreset(label = "1,5 jt", amount = 1_500_000L),
                    AmountPreset(label = "2 jt", amount = 2_000_000L),
                ),
            )

            AmountInputCard(
                label = "Nominal Transaksi",
                amountInput = "45000",
                onAmountChanged = {},
                presets = listOf(
                    AmountPreset(label = "+10 rb", amount = 10_000L),
                    AmountPreset(label = "+50 rb", amount = 50_000L),
                    AmountPreset(label = "+100 rb", amount = 100_000L),
                ),
            )

            AmountInputCard(
                label = "Nominal Pemasukan",
                amountInput = "8500000",
                onAmountChanged = {},
                badgeText = "Dana Masuk",
                badgeLeadingIcon = SainggikIcon.SouthWest,
                colors = AmountInputCardDefaults.incomeColors(),
                presets = listOf(
                    AmountPreset(label = "+100 rb", amount = 100_000L),
                    AmountPreset(label = "+500 rb", amount = 500_000L),
                    AmountPreset(label = "+1 jt", amount = 1_000_000L),
                ),
            )

            AmountInputCard(
                label = "Target Dana",
                amountInput = "50000000",
                onAmountChanged = {},
                presets = listOf(
                    AmountPreset(label = "+1 jt", amount = 1_000_000L),
                    AmountPreset(label = "+5 jt", amount = 5_000_000L),
                    AmountPreset(label = "+10 jt", amount = 10_000_000L),
                ),
            )

            AmountInputCard(
                label = "Nominal Transaksi",
                amountInput = "",
                onAmountChanged = {},
                isError = true,
                presets = listOf(
                    AmountPreset(label = "+10 rb", amount = 10_000L),
                    AmountPreset(label = "+50 rb", amount = 50_000L),
                    AmountPreset(label = "+100 rb", amount = 100_000L),
                ),
            )
        }
    }
}
