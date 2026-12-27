package id.buaja.sainggik.feature.setting.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.BottomSheetHeader
import id.buaja.sainggik.feature.setting.contract.SettingState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_setting_save_payday
import sainggik.shared.generated.resources.desc_setting_payday_sheet
import sainggik.shared.generated.resources.label_payday_option
import sainggik.shared.generated.resources.label_setting_payday_first
import sainggik.shared.generated.resources.label_setting_payday_range
import sainggik.shared.generated.resources.title_setting_payday_cycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingPaydayBottomSheet(
    paydayOptions: List<Int>,
    selectedPayday: Int,
    onSelectPayday: (Int) -> Unit,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentPadding = PaddingValues(all = SainggikTheme.spacing.section),
        content = {
            SettingPaydayBottomSheetContent(
                paydayOptions = paydayOptions,
                selectedPayday = selectedPayday,
                onSelectPayday = onSelectPayday,
                onSaveClick = onSaveClick,
                onDismiss = onDismiss,
            )
        },
    )
}

@Composable
private fun SettingPaydayBottomSheetContent(
    paydayOptions: List<Int>,
    selectedPayday: Int,
    onSelectPayday: (Int) -> Unit,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cyclePreviewLabel = if (selectedPayday <= 1) {
        stringResource(Res.string.label_setting_payday_first)
    } else {
        stringResource(
            Res.string.label_setting_payday_range,
            selectedPayday,
            selectedPayday - 1,
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
    ) {
        BottomSheetHeader(
            title = stringResource(Res.string.title_setting_payday_cycle),
            subtitle = cyclePreviewLabel,
            subtitleColor = SainggikTheme.colors.primary,
            onCloseClick = onDismiss,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

        Text(
            text = stringResource(Res.string.desc_setting_payday_sheet),
            style = SainggikTheme.typography.bodySmall,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        Column(
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
        ) {
            paydayOptions.chunked(4).forEach { rowDays ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                ) {
                    rowDays.forEach { day ->
                        SettingPaydayOptionChip(
                            modifier = Modifier.weight(1f),
                            label = stringResource(Res.string.label_payday_option, day),
                            selected = day == selectedPayday,
                            onClick = { onSelectPayday(day) },
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(Res.string.button_setting_save_payday),
            size = SainggikButtonSize.Medium,
            onClick = onSaveClick,
        )
    }
}

@Composable
private fun SettingPaydayOptionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val containerColor by animateColorAsState(
        targetValue = if (selected) {
            SainggikTheme.colors.primary
        } else {
            SainggikTheme.colors.surfaceContainerLow
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "settingPaydayChipContainerColor",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            SainggikTheme.colors.onPrimary
        } else {
            SainggikTheme.colors.onSurface
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "settingPaydayChipContentColor",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) {
            Color.Transparent
        } else {
            SainggikTheme.colors.outlineVariant
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "settingPaydayChipBorderColor",
    )

    Box(
        modifier = modifier
            .height(40.dp)
            .semantics {
                role = Role.RadioButton
                this.selected = selected
            }
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.large,
            )
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = SainggikTheme.shapes.large,
                    )
                } else {
                    Modifier
                },
            )
            .rippleClickable(
                onClick = onClick,
                role = Role.RadioButton,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelLarge,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview
@Composable
private fun SettingPaydayBottomSheetPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            SettingPaydayBottomSheetContent(
                paydayOptions = SettingState.PAYDAY_OPTIONS,
                selectedPayday = 26,
                onSelectPayday = {},
                onSaveClick = {},
                onDismiss = {},
            )
        }
    }
}
