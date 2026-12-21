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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.ErrorOutline
import id.buaja.sainggik.core.designsystem.icon.collection.Info
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

enum class SainggikAlertType {
    Info,
    Success,
    Warning,
    Error
}

@Immutable
data class SainggikAlertColors(
    val containerColor: Color,
    val borderColor: Color,
    val iconContainerColor: Color,
    val iconTint: Color,
    val titleColor: Color,
    val messageColor: Color,
    val actionColor: Color
)

object SainggikAlertDefaults {
    @Composable
    fun colors(type: SainggikAlertType = SainggikAlertType.Info): SainggikAlertColors =
        when (type) {
            SainggikAlertType.Info -> SainggikAlertColors(
                containerColor = SainggikTheme.colors.surfaceContainerLowest,
                borderColor = SainggikTheme.colors.outlineVariant,
                iconContainerColor = SainggikTheme.colors.primary.copy(alpha = 0.1f),
                iconTint = SainggikTheme.colors.primary,
                titleColor = SainggikTheme.colors.onSurface,
                messageColor = SainggikTheme.colors.onSurfaceVariant,
                actionColor = SainggikTheme.colors.primary
            )

            SainggikAlertType.Success -> SainggikAlertColors(
                containerColor = SainggikTheme.colors.secondaryContainer.copy(alpha = 0.35f),
                borderColor = SainggikTheme.colors.secondary.copy(alpha = 0.25f),
                iconContainerColor = SainggikTheme.colors.secondaryContainer,
                iconTint = SainggikTheme.colors.onSecondaryContainer,
                titleColor = SainggikTheme.colors.onSecondaryContainer,
                messageColor = SainggikTheme.colors.onSurfaceVariant,
                actionColor = SainggikTheme.colors.secondary
            )

            SainggikAlertType.Warning -> SainggikAlertColors(
                containerColor = SainggikTheme.colors.tertiaryContainer.copy(alpha = 0.65f),
                borderColor = SainggikTheme.colors.warning.copy(alpha = 0.3f),
                iconContainerColor = SainggikTheme.colors.tertiaryContainer,
                iconTint = SainggikTheme.colors.warning,
                titleColor = SainggikTheme.colors.onTertiaryContainer,
                messageColor = SainggikTheme.colors.onSurfaceVariant,
                actionColor = SainggikTheme.colors.warning
            )

            SainggikAlertType.Error -> SainggikAlertColors(
                containerColor = SainggikTheme.colors.errorContainer.copy(alpha = 0.65f),
                borderColor = SainggikTheme.colors.error.copy(alpha = 0.3f),
                iconContainerColor = SainggikTheme.colors.errorContainer,
                iconTint = SainggikTheme.colors.error,
                titleColor = SainggikTheme.colors.onErrorContainer,
                messageColor = SainggikTheme.colors.onSurfaceVariant,
                actionColor = SainggikTheme.colors.error
            )
        }

    fun icon(type: SainggikAlertType): ImageVector = when (type) {
        SainggikAlertType.Info -> SainggikIcon.Info
        SainggikAlertType.Success -> SainggikIcon.CheckCircle
        SainggikAlertType.Warning -> SainggikIcon.Warning
        SainggikAlertType.Error -> SainggikIcon.ErrorOutline
    }
}

@Composable
fun SainggikAlert(
    message: String,
    modifier: Modifier = Modifier,
    title: String? = null,
    type: SainggikAlertType = SainggikAlertType.Info,
    colors: SainggikAlertColors = SainggikAlertDefaults.colors(type),
    icon: ImageVector = SainggikAlertDefaults.icon(type),
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(
                shape = SainggikTheme.shapes.large
            )
            .background(
                color = colors.containerColor,
                shape = SainggikTheme.shapes.large
            )
            .border(
                width = 1.dp,
                color = colors.borderColor,
                shape = SainggikTheme.shapes.large
            )
            .padding(
                all = SainggikTheme.spacing.gutterLg
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd
        ),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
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
                    .size(20.dp),
                imageVector = icon,
                contentDescription = null,
                tint = colors.iconTint
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
        ) {
            title?.let {
                Text(
                    text = it,
                    style = SainggikTheme.typography.titleSmall,
                    color = colors.titleColor
                )

                Spacer(
                    modifier = Modifier
                        .height(SainggikTheme.spacing.gutterXs)
                )
            }

            Text(
                text = message,
                style = SainggikTheme.typography.bodySmall,
                color = colors.messageColor
            )

            if ((actionLabel != null) && (onActionClick != null)) {
                Spacer(
                    modifier = Modifier
                        .height(SainggikTheme.spacing.gutterSm)
                )

                Text(
                    modifier = Modifier
                        .clip(
                            shape = SainggikTheme.shapes.small
                        )
                        .rippleClickable(
                            onClick = onActionClick,
                            role = Role.Button
                        )
                        .padding(
                            vertical = 2.dp
                        ),
                    text = actionLabel,
                    style = SainggikTheme.typography.labelMedium,
                    color = colors.actionColor
                )
            }
        }

        onDismiss?.let { dismiss ->
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(
                        shape = SainggikTheme.shapes.full
                    )
                    .rippleClickable(
                        onClick = dismiss,
                        role = Role.Button
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    modifier = Modifier
                        .size(16.dp),
                    imageVector = SainggikIcon.Close,
                    contentDescription = "Tutup peringatan",
                    tint = SainggikTheme.colors.onSurfaceVariant
                )
            }
        }
    }
}

@Preview
@Composable
private fun SainggikAlertPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin
                ),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd
            )
        ) {
            SainggikAlert(
                title = "Tips Cashflow",
                message = "Sisihkan 20% pemasukan ke Kantong Dana Darurat agar target lebih cepat tercapai.",
                type = SainggikAlertType.Info,
                actionLabel = "Atur Kantong",
                onActionClick = {},
                onDismiss = {}
            )

            SainggikAlert(
                title = "Target Tercapai",
                message = "Tabungan bulan ini sudah melampaui target Rp 2.000.000.",
                type = SainggikAlertType.Success
            )

            SainggikAlert(
                title = "Budget Hampir Habis",
                message = "Pengeluaran kategori Makan & Minum sudah mencapai 85% dari batas bulanan.",
                type = SainggikAlertType.Warning,
                actionLabel = "Lihat Budget",
                onActionClick = {}
            )

            SainggikAlert(
                title = "Melebihi Batas Budget",
                message = "Kategori Hiburan melewati anggaran sebesar Rp 150.000.",
                type = SainggikAlertType.Error
            )
        }
    }
}
