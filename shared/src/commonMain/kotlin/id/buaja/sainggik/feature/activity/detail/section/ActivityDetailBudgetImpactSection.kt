package id.buaja.sainggik.feature.activity.detail.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikProgressIndicator
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_budget_category_title
import sainggik.shared.generated.resources.label_budget_impact
import sainggik.shared.generated.resources.label_budget_limit_amount
import sainggik.shared.generated.resources.label_budget_spent_amount
import sainggik.shared.generated.resources.label_budget_used_percentage
import kotlin.math.roundToLong

@Composable
internal fun ActivityDetailBudgetImpactSection(
    budgetImpact: ActivityDetailState.BudgetImpact,
    modifier: Modifier = Modifier,
) {
    val percentageColor = when (budgetImpact.status) {
        ActivityDetailState.BudgetImpact.Status.SAFE -> SainggikTheme.colors.secondary
        ActivityDetailState.BudgetImpact.Status.WARNING -> SainggikTheme.colors.warning
        ActivityDetailState.BudgetImpact.Status.EXCEEDED -> SainggikTheme.colors.error
    }

    val spentFormatted = formatCurrency(
        amount = budgetImpact.spentAmount.roundToLong(),
        locale = AppLocale.INDONESIA,
    )
    val limitFormatted = formatCurrency(
        amount = budgetImpact.budgetAmount.roundToLong(),
        locale = AppLocale.INDONESIA,
    )

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Text(
            text = stringResource(Res.string.label_budget_impact),
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        SainggikCard(
            modifier = Modifier
                .fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(
                all = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    modifier = Modifier
                        .weight(1f),
                    text = stringResource(
                        Res.string.label_budget_category_title,
                        budgetImpact.categoryName,
                    ),
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = stringResource(
                        Res.string.label_budget_used_percentage,
                        budgetImpact.progress,
                    ),
                    style = SainggikTheme.typography.labelLarge,
                    color = percentageColor,
                    maxLines = 1,
                )
            }

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterMd),
            )

            SainggikProgressIndicator(
                progress = budgetImpact.progress,
                showLabel = false,
                trackHeight = 8.dp,
                warningThreshold = budgetImpact.warningThreshold,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterSm + 2.dp),
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(
                        Res.string.label_budget_spent_amount,
                        spentFormatted,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Text(
                    text = stringResource(
                        Res.string.label_budget_limit_amount,
                        limitFormatted,
                    ),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }
        }
    }
}

@Preview(name = "ActivityDetailBudgetImpactSection")
@Composable
private fun ActivityDetailBudgetImpactSectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            ActivityDetailBudgetImpactSection(
                budgetImpact = ActivityDetailState.BudgetImpact(
                    budgetId = 1L,
                    categoryName = "Makanan & Minuman",
                    budgetAmount = 1_500_000.0,
                    spentAmount = 1_275_000.0,
                    remainingAmount = 225_000.0,
                    progress = 85,
                    warningThreshold = 80,
                ),
            )

            ActivityDetailBudgetImpactSection(
                budgetImpact = ActivityDetailState.BudgetImpact(
                    budgetId = 2L,
                    categoryName = "Transportasi",
                    budgetAmount = 600_000.0,
                    spentAmount = 240_000.0,
                    remainingAmount = 360_000.0,
                    progress = 40,
                    warningThreshold = 80,
                ),
            )

            ActivityDetailBudgetImpactSection(
                budgetImpact = ActivityDetailState.BudgetImpact(
                    budgetId = 3L,
                    categoryName = "Belanja",
                    budgetAmount = 500_000.0,
                    spentAmount = 560_000.0,
                    remainingAmount = -60_000.0,
                    progress = 112,
                    warningThreshold = 80,
                ),
            )
        }
    }
}
