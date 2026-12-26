package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikChipDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikFilterChip
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

enum class CyclePickerBadgeStyle {
    POSITIVE,
    NEGATIVE,
    NEUTRAL,
}

@Immutable
data class CyclePickerItem(
    val id: String,
    val title: String,
    val titleBadgeText: String? = null,
    val subtitle: String? = null,
    val badgeText: String? = null,
    val badgeStyle: CyclePickerBadgeStyle = CyclePickerBadgeStyle.POSITIVE,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CyclePickerBottomSheet(
    title: String,
    years: List<Int>,
    selectedYear: Int?,
    items: List<CyclePickerItem>,
    selectedItemId: String,
    onSelectYear: (Int) -> Unit,
    onSelectItem: (CyclePickerItem) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
) {
    SainggikModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentPadding = PaddingValues(
            start = SainggikTheme.spacing.pageMargin,
            end = SainggikTheme.spacing.pageMargin,
            bottom = SainggikTheme.spacing.gutterLg,
        ),
        content = {
            CyclePickerContent(
                modifier = Modifier
                    .navigationBarsPadding(),
                title = title,
                subtitle = subtitle,
                years = years,
                selectedYear = selectedYear,
                items = items,
                selectedItemId = selectedItemId,
                onSelectYear = onSelectYear,
                onSelectItem = onSelectItem,
                onDismiss = onDismiss,
            )
        },
    )
}

@Composable
private fun CyclePickerContent(
    title: String,
    years: List<Int>,
    selectedYear: Int?,
    items: List<CyclePickerItem>,
    selectedItemId: String,
    onSelectYear: (Int) -> Unit,
    onSelectItem: (CyclePickerItem) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        BottomSheetHeader(
            title = title,
            subtitle = subtitle,
            onCloseClick = onDismiss,
        )

        if (years.isNotEmpty()) {
            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd),
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
            ) {
                years.forEach { year ->
                    SainggikFilterChip(
                        selected = year == selectedYear,
                        label = year.toString(),
                        onClick = {
                            onSelectYear(year)
                        },
                        colors = SainggikChipDefaults.filterChipColors(
                            containerColor = SainggikTheme.colors.surfaceContainer,
                            contentColor = SainggikTheme.colors.onSurfaceVariant,
                            borderColor = Color.Transparent,
                            selectedContainerColor = SainggikTheme.colors.primary,
                            selectedContentColor = SainggikTheme.colors.onPrimary,
                        ),
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        SainggikCard(
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(0.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 380.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                items.forEachIndexed { index, item ->
                    CyclePickerRow(
                        item = item,
                        isSelected = item.id == selectedItemId,
                        onClick = {
                            onSelectItem(item)
                        },
                    )

                    if (index < items.lastIndex) {
                        HorizontalDivider(
                            color = SainggikTheme.colors.outlineVariant,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CyclePickerRow(
    item: CyclePickerItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rowBackground = if (isSelected) {
        SainggikTheme.colors.surfaceContainerLow
    } else {
        SainggikTheme.colors.surfaceContainerLowest
    }

    val badgeContainerColor = when (item.badgeStyle) {
        CyclePickerBadgeStyle.POSITIVE -> SainggikTheme.colors.secondaryContainer
        CyclePickerBadgeStyle.NEGATIVE -> SainggikTheme.colors.errorContainer
        CyclePickerBadgeStyle.NEUTRAL -> SainggikTheme.colors.surfaceContainer
    }
    val badgeContentColor = when (item.badgeStyle) {
        CyclePickerBadgeStyle.POSITIVE -> SainggikTheme.colors.onSecondaryContainer
        CyclePickerBadgeStyle.NEGATIVE -> SainggikTheme.colors.onErrorContainer
        CyclePickerBadgeStyle.NEUTRAL -> SainggikTheme.colors.onSurfaceVariant
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = rowBackground)
            .rippleClickable(
                onClick = onClick,
                role = Role.Button,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = 14.dp,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs,
            ),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    modifier = Modifier.weight(1f, fill = false),
                    text = item.title,
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                )

                if (!item.titleBadgeText.isNullOrBlank()) {
                    StatusBadge(
                        text = item.titleBadgeText,
                        containerColor = SainggikTheme.colors.primary,
                        contentColor = SainggikTheme.colors.onPrimary,
                        textStyle = SainggikTheme.typography.labelSmall,
                        contentPadding = PaddingValues(
                            horizontal = SainggikTheme.spacing.gutterSm,
                            vertical = 2.dp,
                        ),
                    )
                }
            }

            if (!item.subtitle.isNullOrBlank()) {
                Text(
                    text = item.subtitle,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (!item.badgeText.isNullOrBlank()) {
                StatusBadge(
                    text = item.badgeText,
                    containerColor = badgeContainerColor,
                    contentColor = badgeContentColor,
                )
            }

            if (isSelected) {
                Icon(
                    modifier = Modifier
                        .size(20.dp),
                    imageVector = SainggikIcon.CheckCircle,
                    contentDescription = null,
                    tint = SainggikTheme.colors.primary,
                )
            }
        }
    }
}

@Preview
@Composable
private fun CyclePickerContentPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            CyclePickerContent(
                title = "Pilih Siklus Budget",
                years = listOf(2026, 2025),
                selectedYear = 2026,
                items = listOf(
                    CyclePickerItem(
                        id = "2026-11",
                        title = "26 Nov – 25 Des 2026",
                        subtitle = "Terpakai Rp 5.620.000 / Rp 6.000.000",
                        badgeText = "Hemat Rp 380 rb",
                        badgeStyle = CyclePickerBadgeStyle.POSITIVE,
                    ),
                    CyclePickerItem(
                        id = "2026-10",
                        title = "26 Okt – 25 Nov 2026",
                        subtitle = "Terpakai Rp 5.210.000 / Rp 6.000.000",
                        badgeText = "Hemat Rp 790 rb",
                        badgeStyle = CyclePickerBadgeStyle.POSITIVE,
                    ),
                    CyclePickerItem(
                        id = "2026-09",
                        title = "26 Sep – 25 Okt 2026",
                        subtitle = "Terpakai Rp 5.890.000 / Rp 6.000.000",
                        badgeText = "Hemat Rp 110 rb",
                        badgeStyle = CyclePickerBadgeStyle.POSITIVE,
                    ),
                    CyclePickerItem(
                        id = "2026-08",
                        title = "26 Agu – 25 Sep 2026",
                        subtitle = "Terpakai Rp 5.430.000 / Rp 6.000.000",
                        badgeText = "Hemat Rp 570 rb",
                        badgeStyle = CyclePickerBadgeStyle.POSITIVE,
                    ),
                ),
                selectedItemId = "2026-11",
                onSelectYear = {},
                onSelectItem = {},
                onDismiss = {},
            )
        }
    }
}

@Preview
@Composable
private fun CyclePickerContentMinimalPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            CyclePickerContent(
                title = "Pilih Periode Transaksi",
                years = listOf(2026),
                selectedYear = 2026,
                items = listOf(
                    CyclePickerItem(
                        id = "2026-12",
                        title = "26 Des 2026 – 25 Jan 2027",
                        subtitle = "32 transaksi",
                    ),
                    CyclePickerItem(
                        id = "2026-11",
                        title = "26 Nov – 25 Des 2026",
                        subtitle = "48 transaksi",
                    ),
                ),
                selectedItemId = "2026-12",
                onSelectYear = {},
                onSelectItem = {},
                onDismiss = {},
            )
        }
    }
}
