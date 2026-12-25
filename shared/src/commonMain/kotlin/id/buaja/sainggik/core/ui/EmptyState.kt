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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Analytics
import id.buaja.sainggik.core.designsystem.icon.collection.FilterList
import id.buaja.sainggik.core.designsystem.icon.collection.ReceiptLong
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class EmptyStateGuideItem(
    val icon: ImageVector,
    val title: String,
    val description: String,
)

@Composable
fun EmptyState(
    icon: ImageVector,
    title: String,
    description: String,
    actionButtonText: String,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
    actionLeadingIcon: ImageVector? = SainggikIcon.Add,
    guideTitle: String? = null,
    guideItems: List<EmptyStateGuideItem> = emptyList(),
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterSm,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        EmptyStateHeroCard(
            icon = icon,
            title = title,
            description = description,
            actionButtonText = actionButtonText,
            actionLeadingIcon = actionLeadingIcon,
            onActionClick = onActionClick,
        )

        if (!guideTitle.isNullOrBlank() && guideItems.isNotEmpty()) {
            EmptyStateGuideCard(
                title = guideTitle,
                items = guideItems,
            )
        }
    }
}

@Composable
private fun EmptyStateHeroCard(
    icon: ImageVector,
    title: String,
    description: String,
    actionButtonText: String,
    actionLeadingIcon: ImageVector?,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.section,
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconBadge(
            icon = icon,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        Text(
            text = title,
            style = SainggikTheme.typography.headlineMedium,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm),
        )

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        SainggikButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = actionButtonText,
            leadingIcon = actionLeadingIcon,
            size = SainggikButtonSize.Medium,
            onClick = onActionClick,
        )
    }
}

@Composable
private fun EmptyStateGuideCard(
    title: String,
    items: List<EmptyStateGuideItem>,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Text(
            text = title,
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurface,
        )

        items.forEach { item ->
            EmptyStateGuideRow(
                item = item,
            )
        }
    }
}

@Composable
private fun EmptyStateGuideRow(
    item: EmptyStateGuideItem,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.Top,
    ) {
        IconBadge(
            icon = item.icon,
            containerSize = 36.dp,
            iconSize = 16.dp,
            shape = SainggikTheme.shapes.medium,
        )

        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs,
            ),
        ) {
            Text(
                text = item.title,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = item.description,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
private fun EmptyStatePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
        ) {
            EmptyState(
                icon = SainggikIcon.ReceiptLong,
                title = "Belum Ada Transaksi",
                description = "Semua catatan pemasukan, pengeluaran harian, dan pemindahan dana akan muncul rapi di sini.",
                actionButtonText = "Catat Transaksi",
                onActionClick = {},
                guideTitle = "Yang Bisa Kamu Pantau di Sini",
                guideItems = listOf(
                    EmptyStateGuideItem(
                        icon = SainggikIcon.FilterList,
                        title = "Filter per periode & kategori",
                        description = "Cari pengeluaran bulan tertentu atau pisahkan pemasukan dan pengeluaran sekali ketuk.",
                    ),
                    EmptyStateGuideItem(
                        icon = SainggikIcon.Analytics,
                        title = "Ringkasan arus kas otomatis",
                        description = "Total uang masuk dan keluar langsung terakumulasi setiap kali transaksi dicatat.",
                    ),
                ),
            )
        }
    }
}
