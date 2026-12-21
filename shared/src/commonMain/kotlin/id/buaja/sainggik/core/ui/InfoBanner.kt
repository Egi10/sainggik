package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.EventAvailable
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Composable
fun InfoBanner(
    message: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    title: String? = null,
    containerColor: Color = SainggikTheme.colors.tertiaryContainer,
    contentColor: Color = SainggikTheme.colors.onTertiaryContainer,
    onDismiss: (() -> Unit)? = null,
) {
    val hasTitle = !title.isNullOrBlank()
    val contentPadding = if (hasTitle) {
        PaddingValues(
            all = SainggikTheme.spacing.gutterLg
        )
    } else {
        PaddingValues(
            horizontal = SainggikTheme.spacing.gutterLg,
            vertical = SainggikTheme.spacing.gutterMd,
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.large,
            )
            .padding(paddingValues = contentPadding),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = if (hasTitle) {
            Alignment.Top
        } else {
            Alignment.CenterVertically
        },
    ) {
        Icon(
            modifier = Modifier
                .then(
                    if (hasTitle) {
                        Modifier.padding(top = 2.dp)
                    } else {
                        Modifier
                    },
                )
                .size(20.dp),
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
        )

        if (hasTitle) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterXs,
                ),
            ) {
                Text(
                    text = title,
                    style = SainggikTheme.typography.titleSmall,
                    color = contentColor,
                )

                Text(
                    text = message,
                    style = SainggikTheme.typography.bodySmall,
                    color = contentColor,
                )
            }
        } else {
            Text(
                modifier = Modifier.weight(1f),
                text = message,
                style = SainggikTheme.typography.bodyMedium,
                color = contentColor,
            )
        }

        if (onDismiss != null) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(shape = SainggikTheme.shapes.full)
                    .rippleClickable(
                        onClick = onDismiss,
                        role = Role.Button,
                        rippleColor = contentColor,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    modifier = Modifier.size(18.dp),
                    imageVector = SainggikIcon.Close,
                    contentDescription = null,
                    tint = contentColor,
                )
            }
        }
    }
}

@Preview
@Composable
private fun InfoBannerPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            InfoBanner(
                icon = SainggikIcon.Warning,
                message = "1 kategori hampir melewati limit bulan ini",
                onDismiss = {},
            )

            InfoBanner(
                icon = SainggikIcon.EventAvailable,
                title = "Siklus 25 Nov – 26 Des 2026 selesai",
                message = "Hari ini 27 Des 2026. Saatnya atur budget baru agar pengeluaran bulan ini tetap terjaga.",
            )
        }
    }
}
