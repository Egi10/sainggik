package id.buaja.sainggik.feature.activity.main.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.NorthEast
import id.buaja.sainggik.core.designsystem.icon.collection.SouthWest
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_expenses
import sainggik.shared.generated.resources.label_income
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
internal fun ActivitySummaryCards(
    totalIncome: Double,
    totalExpense: Double,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
    ) {
        ActivitySummaryCard(
            modifier = Modifier
                .weight(1f),
            icon = SainggikIcon.SouthWest,
            label = stringResource(Res.string.label_income),
            amount = "+${
                formatCurrency(
                    amount = abs(totalIncome).roundToLong(),
                    locale = AppLocale.INDONESIA,
                )
            }",
            accentColor = SainggikTheme.colors.success,
        )

        ActivitySummaryCard(
            modifier = Modifier
                .weight(1f),
            icon = SainggikIcon.NorthEast,
            label = stringResource(Res.string.label_expenses),
            amount = "-${
                formatCurrency(
                    amount = abs(totalExpense).roundToLong(),
                    locale = AppLocale.INDONESIA,
                )
            }",
            accentColor = SainggikTheme.colors.error,
        )
    }
}

@Composable
private fun ActivitySummaryCard(
    icon: ImageVector,
    label: String,
    amount: String,
    accentColor: Color,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                modifier = Modifier
                    .size(14.dp),
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
            )

            Text(
                text = label,
                style = SainggikTheme.typography.labelSmall,
                color = SainggikTheme.colors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterXs),
        )

        Text(
            text = amount,
            style = SainggikTheme.typography.titleMedium,
            color = accentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview
@Composable
private fun ActivitySummaryCardsPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            ActivitySummaryCards(
                totalIncome = 12_500_000.0,
                totalExpense = 4_050_000.0,
            )
        }
    }
}
