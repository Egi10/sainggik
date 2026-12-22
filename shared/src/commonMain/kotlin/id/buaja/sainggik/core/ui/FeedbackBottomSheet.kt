package id.buaja.sainggik.core.ui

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
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonColors
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikIconButton
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.components.SainggikSecondaryButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.ErrorOutline
import id.buaja.sainggik.core.designsystem.icon.collection.Info
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_close

enum class FeedbackBottomSheetType {
    Info,
    Success,
    Warning,
    Error,
}

@Immutable
data class FeedbackBottomSheetColors(
    val iconContainerColor: Color,
    val iconTint: Color,
    val titleColor: Color,
    val descriptionColor: Color,
)

object FeedbackBottomSheetDefaults {
    fun icon(type: FeedbackBottomSheetType): ImageVector = when (type) {
        FeedbackBottomSheetType.Info -> SainggikIcon.Info
        FeedbackBottomSheetType.Success -> SainggikIcon.CheckCircle
        FeedbackBottomSheetType.Warning -> SainggikIcon.Warning
        FeedbackBottomSheetType.Error -> SainggikIcon.ErrorOutline
    }

    @Composable
    fun colors(
        type: FeedbackBottomSheetType = FeedbackBottomSheetType.Info,
    ): FeedbackBottomSheetColors = when (type) {
        FeedbackBottomSheetType.Info -> FeedbackBottomSheetColors(
            iconContainerColor = SainggikTheme.colors.primary.copy(alpha = 0.1f),
            iconTint = SainggikTheme.colors.primary,
            titleColor = SainggikTheme.colors.onSurface,
            descriptionColor = SainggikTheme.colors.onSurfaceVariant,
        )

        FeedbackBottomSheetType.Success -> FeedbackBottomSheetColors(
            iconContainerColor = SainggikTheme.colors.secondaryContainer,
            iconTint = SainggikTheme.colors.onSecondaryContainer,
            titleColor = SainggikTheme.colors.onSurface,
            descriptionColor = SainggikTheme.colors.onSurfaceVariant,
        )

        FeedbackBottomSheetType.Warning -> FeedbackBottomSheetColors(
            iconContainerColor = SainggikTheme.colors.tertiaryContainer,
            iconTint = SainggikTheme.colors.onTertiaryContainer,
            titleColor = SainggikTheme.colors.onSurface,
            descriptionColor = SainggikTheme.colors.onSurfaceVariant,
        )

        FeedbackBottomSheetType.Error -> FeedbackBottomSheetColors(
            iconContainerColor = SainggikTheme.colors.errorContainer,
            iconTint = SainggikTheme.colors.error,
            titleColor = SainggikTheme.colors.onSurface,
            descriptionColor = SainggikTheme.colors.onSurfaceVariant,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackBottomSheet(
    title: String,
    description: String,
    primaryButtonText: String,
    onPrimaryClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    type: FeedbackBottomSheetType = FeedbackBottomSheetType.Info,
    icon: ImageVector = FeedbackBottomSheetDefaults.icon(type = type),
    primaryButtonLeadingIcon: ImageVector? = null,
    primaryButtonSize: SainggikButtonSize = SainggikButtonSize.Medium,
    primaryButtonColors: SainggikButtonColors = SainggikButtonDefaults.primaryColors(),
    secondaryButtonText: String? = null,
    onSecondaryClick: (() -> Unit)? = null,
    secondaryButtonSize: SainggikButtonSize = SainggikButtonSize.Medium,
    secondaryButtonColors: SainggikButtonColors = SainggikButtonDefaults.secondaryColors(
        containerColor = SainggikTheme.colors.surfaceContainerLow,
        contentColor = SainggikTheme.colors.onSurface,
        borderColor = SainggikTheme.colors.outlineVariant,
    ),
    colors: FeedbackBottomSheetColors = FeedbackBottomSheetDefaults.colors(type = type),
) {
    SainggikModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.section
        ),
        content = {
            FeedbackBottomSheetContent(
                title = title,
                description = description,
                primaryButtonText = primaryButtonText,
                onPrimaryClick = onPrimaryClick,
                onDismiss = onDismiss,
                icon = icon,
                primaryButtonLeadingIcon = primaryButtonLeadingIcon,
                primaryButtonSize = primaryButtonSize,
                primaryButtonColors = primaryButtonColors,
                secondaryButtonText = secondaryButtonText,
                onSecondaryClick = onSecondaryClick,
                secondaryButtonSize = secondaryButtonSize,
                secondaryButtonColors = secondaryButtonColors,
                colors = colors,
            )
        },
    )
}

@Composable
private fun FeedbackBottomSheetContent(
    title: String,
    description: String,
    primaryButtonText: String,
    onPrimaryClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    type: FeedbackBottomSheetType = FeedbackBottomSheetType.Info,
    icon: ImageVector = FeedbackBottomSheetDefaults.icon(type = type),
    primaryButtonLeadingIcon: ImageVector? = null,
    primaryButtonSize: SainggikButtonSize = SainggikButtonSize.Medium,
    primaryButtonColors: SainggikButtonColors = SainggikButtonDefaults.primaryColors(),
    secondaryButtonText: String? = null,
    onSecondaryClick: (() -> Unit)? = null,
    secondaryButtonSize: SainggikButtonSize = SainggikButtonSize.Medium,
    secondaryButtonColors: SainggikButtonColors = SainggikButtonDefaults.secondaryColors(
        containerColor = SainggikTheme.colors.surfaceContainerLow,
        contentColor = SainggikTheme.colors.onSurface,
        borderColor = SainggikTheme.colors.outlineVariant,
    ),
    colors: FeedbackBottomSheetColors = FeedbackBottomSheetDefaults.colors(type = type),
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconBadge(
                icon = icon,
                containerSize = 48.dp,
                iconSize = 20.dp,
                shape = SainggikTheme.shapes.full,
                containerColor = colors.iconContainerColor,
                iconTint = colors.iconTint,
            )

            SainggikIconButton(
                modifier = Modifier
                    .size(36.dp),
                icon = SainggikIcon.Close,
                contentDescription = stringResource(Res.string.label_close),
                onClick = onDismiss,
                colors = SainggikButtonDefaults.iconColors(
                    containerColor = SainggikTheme.colors.surfaceContainerLow,
                    contentColor = SainggikTheme.colors.onSurface,
                    borderColor = Color.Transparent,
                ),
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        Text(
            text = title,
            style = SainggikTheme.typography.headlineMedium,
            color = colors.titleColor,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXs),
        )

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = colors.descriptionColor,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        SainggikButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = primaryButtonText,
            leadingIcon = primaryButtonLeadingIcon,
            size = primaryButtonSize,
            colors = primaryButtonColors,
            onClick = onPrimaryClick,
        )

        if (secondaryButtonText != null) {
            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterSm),
            )

            SainggikSecondaryButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = secondaryButtonText,
                size = secondaryButtonSize,
                colors = secondaryButtonColors,
                onClick = onSecondaryClick ?: onDismiss,
            )
        }
    }
}

@Preview
@Composable
private fun FeedbackBottomSheetWarningPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            FeedbackBottomSheetContent(
                type = FeedbackBottomSheetType.Warning,
                title = "Kategori Pengeluaran Kosong",
                description = "Untuk mulai mengatur batas anggaran, kamu perlu membuat minimal satu kategori pengeluaran terlebih dahulu.",
                primaryButtonText = "Tambah Kategori",
                primaryButtonLeadingIcon = SainggikIcon.Add,
                secondaryButtonText = "Nanti Saja",
                onPrimaryClick = {},
                onDismiss = {},
            )
        }
    }
}

@Preview
@Composable
private fun FeedbackBottomSheetErrorPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            FeedbackBottomSheetContent(
                type = FeedbackBottomSheetType.Error,
                title = "Gagal Menyimpan Budget",
                description = "Terjadi kendala saat menyimpan budget barumu. Pastikan data sudah sesuai lalu coba lagi.",
                primaryButtonText = "Mengerti",
                onPrimaryClick = {},
                onDismiss = {},
            )
        }
    }
}
