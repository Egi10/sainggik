package id.buaja.sainggik.feature.budget.bulk.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikCardDefaults
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.CheckCircle
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_add_new_category
import sainggik.shared.generated.resources.button_back_to_budget_list
import sainggik.shared.generated.resources.desc_budget_bulk_all_set_body
import sainggik.shared.generated.resources.title_budget_bulk_all_set

@Composable
internal fun AllCategoriesBudgetedSection(
    totalCategoryCount: Int,
    onBackToListClick: () -> Unit,
    onAddCategoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier
            .fillMaxWidth(),
        colors = SainggikCardDefaults.cardColors(
            containerColor = SainggikTheme.colors.surfaceContainerLowest,
            borderColor = SainggikTheme.colors.outlineVariant,
        ),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterXl
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(shape = CircleShape)
                    .background(
                        color = SainggikTheme.colors.secondaryContainer,
                        shape = CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    modifier = Modifier.size(26.dp),
                    imageVector = SainggikIcon.CheckCircle,
                    contentDescription = null,
                    tint = SainggikTheme.colors.onSecondaryContainer,
                )
            }

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterLg)
            )

            Text(
                text = stringResource(Res.string.title_budget_bulk_all_set),
                style = SainggikTheme.typography.titleMedium,
                color = SainggikTheme.colors.onSurface,
                textAlign = TextAlign.Center,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterSm)
            )

            Text(
                text = stringResource(
                    Res.string.desc_budget_bulk_all_set_body,
                    totalCategoryCount,
                ),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterLg)
            )

            SainggikButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(Res.string.button_back_to_budget_list),
                size = SainggikButtonSize.Large,
                colors = SainggikButtonDefaults.primaryColors(),
                onClick = onBackToListClick,
            )

            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterSm)
            )

            SainggikButton(
                modifier = Modifier
                    .fillMaxWidth(),
                text = stringResource(Res.string.button_add_new_category),
                leadingIcon = SainggikIcon.Add,
                size = SainggikButtonSize.Large,
                colors = SainggikButtonDefaults.secondaryColors(
                    containerColor = SainggikTheme.colors.surfaceContainerLow,
                    contentColor = SainggikTheme.colors.onSurface,
                    borderColor = SainggikTheme.colors.outlineVariant,
                ),
                onClick = onAddCategoryClick,
            )
        }
    }
}

@Preview
@Composable
private fun AllCategoriesBudgetedSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(SainggikTheme.colors.background)
                .padding(SainggikTheme.spacing.pageMargin),
        ) {
            AllCategoriesBudgetedSection(
                totalCategoryCount = 5,
                onBackToListClick = {},
                onAddCategoryClick = {},
            )
        }
    }
}
