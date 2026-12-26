package id.buaja.sainggik.feature.activity.detail.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.ui.resolveCategoryIcon
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_expenses
import sainggik.shared.generated.resources.label_income
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun ActivityDetailHeroSection(
    state: ActivityDetailState.UiState.Loaded,
    modifier: Modifier = Modifier,
) {
    val isIncome = state.isIncome
    val iconContainerColor = if (isIncome) {
        SainggikTheme.colors.secondaryContainer
    } else {
        SainggikTheme.colors.surfaceContainer
    }
    val iconTint = if (isIncome) {
        SainggikTheme.colors.onSecondaryContainer
    } else {
        SainggikTheme.colors.primary
    }
    val badgeContainerColor = if (isIncome) {
        SainggikTheme.colors.secondaryContainer
    } else {
        SainggikTheme.colors.errorContainer
    }
    val badgeContentColor = if (isIncome) {
        SainggikTheme.colors.onSecondaryContainer
    } else {
        SainggikTheme.colors.error
    }
    val amountColor = if (isIncome) {
        SainggikTheme.colors.success
    } else {
        SainggikTheme.colors.error
    }
    val formattedAmount = buildString {
        append(if (isIncome) "+" else "-")
        append(
            formatCurrency(
                amount = abs(state.amount).roundToLong(),
                locale = AppLocale.INDONESIA,
            ),
        )
    }

    SainggikCard(
        modifier = modifier
            .fillMaxWidth(),
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(
            horizontal = SainggikTheme.spacing.gutterLg,
            vertical = SainggikTheme.spacing.section,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            IconBadge(
                icon = resolveCategoryIcon(
                    iconResourceName = state.categoryIconResourceName,
                    categoryName = state.categoryName,
                ),
                containerSize = 56.dp,
                iconSize = 26.dp,
                shape = SainggikTheme.shapes.large,
                containerColor = iconContainerColor,
                iconTint = iconTint,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd),
            )

            StatusBadge(
                text = if (isIncome) {
                    stringResource(Res.string.label_income)
                } else {
                    stringResource(Res.string.label_expenses)
                },
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
                contentPadding = PaddingValues(
                    horizontal = 12.dp,
                    vertical = SainggikTheme.spacing.gutterXs,
                ),
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd),
            )

            Text(
                text = formattedAmount,
                style = SainggikTheme.typography.headlineLargeMobile,
                color = amountColor,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterSm),
            )

            Text(
                text = state.title,
                style = SainggikTheme.typography.titleLarge,
                color = SainggikTheme.colors.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterXs),
            )

            Text(
                text = state.dateTimeLabel,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Preview(name = "ActivityDetailHeroSection")
@Composable
private fun ActivityDetailHeroSectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            ActivityDetailHeroSection(
                state = ActivityDetailState.UiState.Loaded(
                    id = 1L,
                    type = TypeCategory.EXPENSE,
                    amount = 28_000.0,
                    title = "Kopi Kenangan",
                    dateTimeLabel = "18 Des 2026 · 09:42",
                    categoryName = "Makanan & Minuman",
                    categoryIconResourceName = "ic_food",
                    transactionDateLabel = "18 Des 2026",
                    note = "Kopi Susu Gula Aren (QRIS) — cabang Stasiun Sudirman",
                ),
            )

            ActivityDetailHeroSection(
                state = ActivityDetailState.UiState.Loaded(
                    id = 2L,
                    type = TypeCategory.INCOME,
                    amount = 8_500_000.0,
                    title = "Gaji Bulanan",
                    dateTimeLabel = "15 Des 2026 · 08:00",
                    categoryName = "Gaji",
                    categoryIconResourceName = "ic_salary",
                    transactionDateLabel = "15 Des 2026",
                    note = "Gaji bulan Desember",
                ),
            )
        }
    }
}
