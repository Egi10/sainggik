package id.buaja.sainggik.feature.home.section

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
import id.buaja.sainggik.core.designsystem.icon.collection.AccountBalanceWallet
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Payments
import id.buaja.sainggik.core.designsystem.icon.collection.WavingHand
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.EmptyStateGuideItem
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.feature.home.component.HomeEmptyBalanceHeroCard
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_home_record_first_transaction
import sainggik.shared.generated.resources.desc_home_empty
import sainggik.shared.generated.resources.desc_home_guide_budget
import sainggik.shared.generated.resources.desc_home_guide_income
import sainggik.shared.generated.resources.desc_home_guide_pocket
import sainggik.shared.generated.resources.title_home_empty
import sainggik.shared.generated.resources.title_home_empty_guide
import sainggik.shared.generated.resources.title_home_guide_budget
import sainggik.shared.generated.resources.title_home_guide_income
import sainggik.shared.generated.resources.title_home_guide_pocket

@Composable
internal fun HomeEmptySection(
    onAddTransactionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val guideItems = listOf(
        EmptyStateGuideItem(
            icon = SainggikIcon.Payments,
            title = stringResource(Res.string.title_home_guide_income),
            description = stringResource(Res.string.desc_home_guide_income),
        ),
        EmptyStateGuideItem(
            icon = SainggikIcon.Budget,
            title = stringResource(Res.string.title_home_guide_budget),
            description = stringResource(Res.string.desc_home_guide_budget),
        ),
        EmptyStateGuideItem(
            icon = SainggikIcon.AccountBalanceWallet,
            title = stringResource(Res.string.title_home_guide_pocket),
            description = stringResource(Res.string.desc_home_guide_pocket),
        ),
    )

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                start = SainggikTheme.spacing.pageMargin,
                end = SainggikTheme.spacing.pageMargin,
                top = SainggikTheme.spacing.gutterXs,
                bottom = SainggikTheme.spacing.gutterXl,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        HomeEmptyBalanceHeroCard()

        HomeEmptyHeroCard(
            icon = SainggikIcon.WavingHand,
            title = stringResource(Res.string.title_home_empty),
            description = stringResource(Res.string.desc_home_empty),
            actionButtonText = stringResource(Res.string.button_home_record_first_transaction),
            onActionClick = onAddTransactionClick,
        )

        HomeEmptyGuideCard(
            title = stringResource(Res.string.title_home_empty_guide),
            items = guideItems,
        )
    }
}

@Composable
private fun HomeEmptyHeroCard(
    icon: ImageVector,
    title: String,
    description: String,
    actionButtonText: String,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.section,
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconBadge(
            icon = icon,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        Text(
            text = title,
            style = SainggikTheme.typography.headlineMedium,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = actionButtonText,
            leadingIcon = SainggikIcon.Add,
            size = SainggikButtonSize.Medium,
            onClick = onActionClick,
        )
    }
}

@Composable
private fun HomeEmptyGuideCard(
    title: String,
    items: List<EmptyStateGuideItem>,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier.fillMaxWidth(),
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
            Row(
                modifier = Modifier.fillMaxWidth(),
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
                    modifier = Modifier.weight(1f),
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
    }
}

@Preview
@Composable
private fun HomeEmptySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            HomeEmptySection(
                onAddTransactionClick = {},
            )
        }
    }
}
