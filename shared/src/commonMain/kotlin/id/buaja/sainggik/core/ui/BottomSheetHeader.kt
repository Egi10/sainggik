package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikIconButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_close

@Composable
fun BottomSheetHeader(
    title: String,
    onCloseClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    titleStyle: TextStyle = SainggikTheme.typography.titleLarge,
    titleColor: Color = SainggikTheme.colors.onSurface,
    subtitleStyle: TextStyle = SainggikTheme.typography.bodySmall,
    subtitleColor: Color = SainggikTheme.colors.onSurfaceVariant,
    closeContentDescription: String = stringResource(Res.string.label_close),
) {
    val verticalAlignment = if (subtitle.isNullOrBlank()) {
        Alignment.CenterVertically
    } else {
        Alignment.Top
    }

    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = verticalAlignment,
    ) {
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs,
            ),
        ) {
            Text(
                text = title,
                style = titleStyle,
                color = titleColor,
            )

            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = subtitleStyle,
                    color = subtitleColor,
                )
            }
        }

        SainggikIconButton(
            modifier = Modifier
                .size(36.dp),
            icon = SainggikIcon.Close,
            contentDescription = closeContentDescription,
            onClick = onCloseClick,
            colors = SainggikButtonDefaults.iconColors(
                containerColor = SainggikTheme.colors.surfaceContainer,
                contentColor = SainggikTheme.colors.onSurface,
                borderColor = Color.Transparent,
            ),
        )
    }
}

@Preview
@Composable
private fun BottomSheetHeaderPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            BottomSheetHeader(
                title = "Pilih Siklus Budget",
                onCloseClick = {},
            )

            BottomSheetHeader(
                title = "Pilih Tanggal Siklus",
                subtitle = "Tentukan tanggal mulai dan selesai budget",
                onCloseClick = {},
            )

            BottomSheetHeader(
                title = "Pilih Tanggal",
                subtitle = "26 Des 2026",
                titleStyle = SainggikTheme.typography.headlineMedium,
                subtitleStyle = SainggikTheme.typography.labelMedium,
                subtitleColor = SainggikTheme.colors.primary,
                onCloseClick = {},
            )
        }
    }
}
