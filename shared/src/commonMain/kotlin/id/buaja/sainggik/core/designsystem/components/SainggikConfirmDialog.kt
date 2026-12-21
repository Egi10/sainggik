package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class SainggikConfirmDialogColors(
    val containerColor: Color,
    val borderColor: Color,
    val iconContainerColor: Color,
    val iconTint: Color,
    val titleColor: Color,
    val descriptionColor: Color
)

object SainggikConfirmDialogDefaults {
    val Icon: ImageVector = SainggikIcon.Warning

    @Composable
    fun destructiveColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        iconContainerColor: Color = SainggikTheme.colors.errorContainer,
        iconTint: Color = SainggikTheme.colors.error,
        titleColor: Color = SainggikTheme.colors.onSurface,
        descriptionColor: Color = SainggikTheme.colors.onSurfaceVariant
    ): SainggikConfirmDialogColors = SainggikConfirmDialogColors(
        containerColor = containerColor,
        borderColor = borderColor,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint,
        titleColor = titleColor,
        descriptionColor = descriptionColor
    )
}

@Composable
fun SainggikConfirmDestructiveDialog(
    title: String,
    description: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    cancelLabel: String = "Batal",
    icon: ImageVector = SainggikConfirmDialogDefaults.Icon,
    colors: SainggikConfirmDialogColors = SainggikConfirmDialogDefaults.destructiveColors()
) {
    Dialog(
        onDismissRequest = onDismissRequest
    ) {
        SainggikConfirmDestructiveDialogContent(
            modifier = modifier,
            title = title,
            description = description,
            confirmLabel = confirmLabel,
            cancelLabel = cancelLabel,
            icon = icon,
            colors = colors,
            onConfirm = onConfirm,
            onCancel = onDismissRequest
        )
    }
}

@Composable
private fun SainggikConfirmDestructiveDialogContent(
    title: String,
    description: String,
    confirmLabel: String,
    cancelLabel: String,
    icon: ImageVector,
    colors: SainggikConfirmDialogColors,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(
                shape = SainggikTheme.shapes.extraLarge
            )
            .background(
                color = colors.containerColor,
                shape = SainggikTheme.shapes.extraLarge
            )
            .border(
                width = 1.dp,
                color = colors.borderColor,
                shape = SainggikTheme.shapes.extraLarge
            )
            .padding(
                all = SainggikTheme.spacing.gutterXl
            )
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(
                    shape = SainggikTheme.shapes.medium
                )
                .background(
                    color = colors.iconContainerColor,
                    shape = SainggikTheme.shapes.medium
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(22.dp),
                imageVector = icon,
                contentDescription = null,
                tint = colors.iconTint
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        Text(
            text = title,
            style = SainggikTheme.typography.titleLarge,
            color = colors.titleColor
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = colors.descriptionColor
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXl)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd
            )
        ) {
            SainggikSecondaryButton(
                modifier = Modifier
                    .weight(1f),
                text = cancelLabel,
                onClick = onCancel
            )

            SainggikDestructiveButton(
                modifier = Modifier
                    .weight(1f),
                text = confirmLabel,
                onClick = onConfirm
            )
        }
    }
}

@Preview
@Composable
private fun SainggikConfirmDestructiveDialogPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin
                )
        ) {
            SainggikConfirmDestructiveDialogContent(
                title = "Hapus Transaksi?",
                description = "Transaksi yang dihapus tidak dapat dikembalikan dan akan mengubah total saldo kantong.",
                confirmLabel = "Hapus",
                cancelLabel = "Batal",
                icon = SainggikConfirmDialogDefaults.Icon,
                colors = SainggikConfirmDialogDefaults.destructiveColors(),
                onConfirm = {},
                onCancel = {}
            )
        }
    }
}
