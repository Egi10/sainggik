package id.buaja.sainggik.feature.setting.component

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikDestructiveButton
import id.buaja.sainggik.core.designsystem.components.SainggikIconButton
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.components.SainggikSecondaryButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_cancel
import sainggik.shared.generated.resources.button_setting_confirm_reset
import sainggik.shared.generated.resources.desc_setting_reset_confirm
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.title_setting_reset_confirm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingResetConfirmBottomSheet(
    isResetting: Boolean,
    onConfirmResetClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentPadding = PaddingValues(all = SainggikTheme.spacing.section),
        content = {
            SettingResetConfirmContent(
                isResetting = isResetting,
                onConfirmResetClick = onConfirmResetClick,
                onDismiss = onDismiss,
            )
        },
    )
}

@Composable
private fun SettingResetConfirmContent(
    isResetting: Boolean,
    onConfirmResetClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconBadge(
                icon = SainggikIcon.Warning,
                containerSize = 44.dp,
                iconSize = 22.dp,
                shape = SainggikTheme.shapes.medium,
                containerColor = SainggikTheme.colors.errorContainer,
                iconTint = SainggikTheme.colors.error,
            )

            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.title_setting_reset_confirm),
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
            )

            SainggikIconButton(
                modifier = Modifier.size(36.dp),
                icon = SainggikIcon.Close,
                contentDescription = stringResource(Res.string.label_close),
                enabled = !isResetting,
                onClick = onDismiss,
                colors = SainggikButtonDefaults.iconColors(
                    containerColor = SainggikTheme.colors.surfaceContainerLow,
                    contentColor = SainggikTheme.colors.onSurface,
                    borderColor = Color.Transparent,
                ),
            )
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        Text(
            text = stringResource(Res.string.desc_setting_reset_confirm),
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXl))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            SainggikSecondaryButton(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.button_cancel),
                size = SainggikButtonSize.Medium,
                enabled = !isResetting,
                colors = SainggikButtonDefaults.secondaryColors(
                    containerColor = SainggikTheme.colors.surfaceContainer,
                    contentColor = SainggikTheme.colors.onSurface,
                    borderColor = Color.Transparent,
                ),
                onClick = onDismiss,
            )

            SainggikDestructiveButton(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.button_setting_confirm_reset),
                size = SainggikButtonSize.Medium,
                enabled = !isResetting,
                onClick = onConfirmResetClick,
            )
        }
    }
}

@Preview
@Composable
private fun SettingResetConfirmBottomSheetPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            SettingResetConfirmContent(
                isResetting = false,
                onConfirmResetClick = {},
                onDismiss = {},
            )
        }
    }
}
