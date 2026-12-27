package id.buaja.sainggik.feature.setting.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikToggle
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Alarm
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.icon.collection.ChevronRight
import id.buaja.sainggik.core.designsystem.icon.collection.VisibilityOff
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.ListItemRow

@Composable
internal fun SettingSectionGroup(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Text(
            modifier = Modifier.padding(horizontal = SainggikTheme.spacing.gutterXs),
            text = title,
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        SainggikCard(
            modifier = Modifier.fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(all = 0.dp),
            content = content,
        )
    }
}

@Composable
internal fun SettingNavigationItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    iconContainerColor: Color = SainggikTheme.colors.surfaceContainer,
    iconTint: Color = SainggikTheme.colors.primary,
    showChevron: Boolean = true,
    trailingContent: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    val resolvedTrailing: (@Composable () -> Unit)? = when {
        trailingContent != null -> trailingContent
        showChevron -> {
            {
                Icon(
                    modifier = Modifier.size(18.dp),
                    imageVector = SainggikIcon.ChevronRight,
                    contentDescription = null,
                    tint = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }

        else -> null
    }

    ListItemRow(
        modifier = modifier,
        icon = icon,
        title = title,
        subtitle = subtitle,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint,
        trailingContent = resolvedTrailing,
        onClick = onClick,
    )
}

@Composable
internal fun SettingToggleItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    iconContainerColor: Color = if (checked) {
        SainggikTheme.colors.secondaryContainer
    } else {
        SainggikTheme.colors.surfaceContainer
    },
    iconTint: Color = if (checked) {
        SainggikTheme.colors.onSecondaryContainer
    } else {
        SainggikTheme.colors.primary
    },
) {
    ListItemRow(
        modifier = modifier,
        icon = icon,
        title = title,
        subtitle = subtitle,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint,
        onClick = { onCheckedChange(!checked) },
        trailingContent = {
            SainggikToggle(
                checked = checked,
                onCheckedChange = onCheckedChange,
            )
        },
    )
}

@Composable
internal fun SettingItemDivider(
    modifier: Modifier = Modifier,
) {
    HorizontalDivider(
        modifier = modifier,
        color = SainggikTheme.colors.outlineVariant,
    )
}

@Preview
@Composable
private fun SettingGroupCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterLg),
        ) {
            SettingSectionGroup(title = "Siklus & Kategori") {
                SettingNavigationItem(
                    icon = SainggikIcon.Calendar,
                    title = "Siklus Tanggal Gajian",
                    subtitle = "Tgl 26 – 25 setiap bulan",
                    onClick = {},
                )
                SettingItemDivider()
                SettingNavigationItem(
                    icon = SainggikIcon.Category,
                    title = "Kelola Kategori",
                    subtitle = "Pengeluaran & Pemasukan",
                    onClick = {},
                )
            }

            SettingSectionGroup(title = "Preferensi & Notifikasi") {
                SettingToggleItem(
                    icon = SainggikIcon.Alarm,
                    title = "Pengingat Catat Harian",
                    subtitle = "Setiap hari pukul 20.00 WIB",
                    checked = true,
                    onCheckedChange = {},
                )
                SettingItemDivider()
                SettingToggleItem(
                    icon = SainggikIcon.VisibilityOff,
                    title = "Sembunyikan Saldo",
                    subtitle = "Samarkan nominal saat dibuka",
                    checked = false,
                    onCheckedChange = {},
                )
            }
        }
    }
}
