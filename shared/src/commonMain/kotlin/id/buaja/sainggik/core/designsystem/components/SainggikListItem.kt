package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Next
import id.buaja.sainggik.core.designsystem.icon.collection.Saving
import id.buaja.sainggik.core.designsystem.icon.collection.Transactions
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

enum class SainggikListItemStyle {
    Plain,
    Card
}

@Immutable
data class SainggikListItemColors(
    val containerColor: Color,
    val borderColor: Color,
    val headlineColor: Color,
    val supportingColor: Color,
    val leadingIconContainerColor: Color,
    val leadingIconTint: Color,
    val trailingTextColor: Color,
    val chevronColor: Color
)

object SainggikListItemDefaults {
    @Composable
    fun colors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        headlineColor: Color = SainggikTheme.colors.onSurface,
        supportingColor: Color = SainggikTheme.colors.onSurfaceVariant,
        leadingIconContainerColor: Color = SainggikTheme.colors.surfaceContainer,
        leadingIconTint: Color = SainggikTheme.colors.primary,
        trailingTextColor: Color = SainggikTheme.colors.onSurface,
        chevronColor: Color = SainggikTheme.colors.onSurfaceVariant
    ): SainggikListItemColors = SainggikListItemColors(
        containerColor = containerColor,
        borderColor = borderColor,
        headlineColor = headlineColor,
        supportingColor = supportingColor,
        leadingIconContainerColor = leadingIconContainerColor,
        leadingIconTint = leadingIconTint,
        trailingTextColor = trailingTextColor,
        chevronColor = chevronColor
    )
}

@Composable
fun SainggikListItem(
    headline: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    leadingIcon: ImageVector? = null,
    leadingContent: (@Composable () -> Unit)? = null,
    trailingText: String? = null,
    isTrailingMono: Boolean = false,
    trailingContent: (@Composable () -> Unit)? = null,
    showChevron: Boolean = false,
    style: SainggikListItemStyle = SainggikListItemStyle.Plain,
    colors: SainggikListItemColors = SainggikListItemDefaults.colors(),
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    val containerModifier = when (style) {
        SainggikListItemStyle.Plain -> Modifier
            .fillMaxWidth()
            .background(
                color = colors.containerColor
            )

        SainggikListItemStyle.Card -> Modifier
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
    }

    Row(
        modifier = modifier
            .then(containerModifier)
            .then(
                if (onClick != null) {
                    Modifier.rippleClickable(
                        onClick = onClick,
                        enabled = enabled,
                        role = Role.Button
                    )
                } else {
                    Modifier
                }
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = SainggikTheme.spacing.gutterMd
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingContent != null) {
            leadingContent()
        } else if (leadingIcon != null) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(
                        shape = SainggikTheme.shapes.medium
                    )
                    .background(
                        color = colors.leadingIconContainerColor,
                        shape = SainggikTheme.shapes.medium
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    modifier = Modifier
                        .size(20.dp),
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = colors.leadingIconTint
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(
                space = 2.dp
            )
        ) {
            Text(
                text = headline,
                style = SainggikTheme.typography.titleSmall,
                color = colors.headlineColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            supportingText?.let {
                Text(
                    text = it,
                    style = SainggikTheme.typography.bodySmall,
                    color = colors.supportingColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        trailingText?.let {
            Text(
                text = it,
                style = if (isTrailingMono) {
                    SainggikTheme.typography.monoMedium
                } else {
                    SainggikTheme.typography.labelMedium
                },
                color = colors.trailingTextColor
            )
        }

        trailingContent?.invoke()

        if (showChevron) {
            Icon(
                modifier = Modifier
                    .size(18.dp),
                imageVector = SainggikIcon.Next,
                contentDescription = null,
                tint = colors.chevronColor
            )
        }
    }
}

@Preview
@Composable
private fun SainggikListItemPreview() {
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
            SainggikListItem(
                headline = "Pengaturan Bahasa"
            )

            SainggikListItem(
                headline = "Notifikasi Pengingat Budget",
                supportingText = "Kirim pengingat saat mencapai 80%",
                trailingContent = {
                    SainggikToggle(
                        checked = true,
                        onCheckedChange = {}
                    )
                }
            )

            SainggikListItem(
                headline = "Kategori Pengeluaran",
                supportingText = "12 kategori aktif",
                leadingIcon = SainggikIcon.Budget,
                showChevron = true,
                onClick = {}
            )

            SainggikListItem(
                headline = "Kopi & Sarapan",
                supportingText = "Hari ini • Kantong Harian",
                leadingIcon = SainggikIcon.Transactions,
                trailingText = "-Rp 45.000",
                isTrailingMono = true,
                style = SainggikListItemStyle.Card,
                colors = SainggikListItemDefaults.colors(
                    leadingIconContainerColor = SainggikTheme.colors.errorContainer,
                    leadingIconTint = SainggikTheme.colors.error,
                    trailingTextColor = SainggikTheme.colors.error
                ),
                onClick = {}
            )

            SainggikListItem(
                headline = "Gaji Bulanan",
                supportingText = "18 Des 2026 • Kantong Utama",
                leadingIcon = SainggikIcon.Saving,
                trailingText = "+Rp 8.450.000",
                isTrailingMono = true,
                style = SainggikListItemStyle.Card,
                colors = SainggikListItemDefaults.colors(
                    leadingIconContainerColor = SainggikTheme.colors.secondaryContainer,
                    leadingIconTint = SainggikTheme.colors.onSecondaryContainer,
                    trailingTextColor = SainggikTheme.colors.success
                ),
                onClick = {}
            )
        }
    }
}
