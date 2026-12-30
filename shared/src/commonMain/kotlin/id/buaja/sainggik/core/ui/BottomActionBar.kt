package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonColors
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikDestructiveButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.ArrowForward
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Composable
fun BottomActionBar(
    buttonText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: SainggikButtonSize = SainggikButtonSize.Large,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    colors: SainggikButtonColors = SainggikButtonDefaults.primaryColors(),
    leadingAction: (@Composable () -> Unit)? = null,
    trailingAction: (@Composable () -> Unit)? = null,
    containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
    dividerColor: Color = SainggikTheme.colors.outlineVariant,
    errorText: String? = null,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = SainggikTheme.spacing.pageMargin,
        vertical = SainggikTheme.spacing.gutterMd,
    ),
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = containerColor)
            .navigationBarsPadding()
            .imePadding(),
    ) {
        HorizontalDivider(
            thickness = 1.dp,
            color = dividerColor,
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues = contentPadding),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                leadingAction?.invoke()

                SainggikButton(
                    modifier = Modifier
                        .weight(1f),
                    text = buttonText,
                    onClick = onClick,
                    enable = enabled,
                    size = size,
                    leadingIcon = leadingIcon,
                    trailingIcon = trailingIcon,
                    colors = colors,
                )

                trailingAction?.invoke()
            }

            if (!errorText.isNullOrBlank()) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = errorText,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.error,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Preview
@Composable
private fun BottomActionBarPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = SainggikTheme.colors.background),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            BottomActionBar(
                buttonText = "Simpan Budget",
                onClick = {},
            )

            BottomActionBar(
                buttonText = "Simpan Perubahan",
                onClick = {},
                leadingAction = {
                    SainggikDestructiveButton(
                        text = "Hapus",
                        leadingIcon = SainggikIcon.Delete,
                        size = SainggikButtonSize.Large,
                        colors = SainggikButtonDefaults.destructiveColors(
                            containerColor = SainggikTheme.colors.errorContainer,
                            contentColor = SainggikTheme.colors.error,
                        ),
                        contentPadding = PaddingValues(
                            horizontal = 20.dp,
                            vertical = 12.dp,
                        ),
                        onClick = {},
                    )
                },
            )

            BottomActionBar(
                buttonText = "Mulai Atur Keuangan",
                size = SainggikButtonSize.Medium,
                trailingIcon = SainggikIcon.ArrowForward,
                onClick = {},
            )
        }
    }
}
