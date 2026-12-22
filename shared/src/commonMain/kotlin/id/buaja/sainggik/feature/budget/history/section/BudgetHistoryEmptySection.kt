package id.buaja.sainggik.feature.budget.history.section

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
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.CompareArrows
import id.buaja.sainggik.core.designsystem.icon.collection.EventAvailable
import id.buaja.sainggik.core.designsystem.icon.collection.History
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_view_active_budget
import sainggik.shared.generated.resources.desc_budget_history_empty
import sainggik.shared.generated.resources.desc_budget_history_info_auto_archive
import sainggik.shared.generated.resources.desc_budget_history_info_comparison
import sainggik.shared.generated.resources.title_budget_history_archive_info
import sainggik.shared.generated.resources.title_budget_history_empty
import sainggik.shared.generated.resources.title_budget_history_info_auto_archive
import sainggik.shared.generated.resources.title_budget_history_info_comparison

@Composable
internal fun BudgetHistoryEmptySection(
    onViewActiveBudgetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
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
        BudgetHistoryEmptyHeroCard(
            onViewActiveBudgetClick = onViewActiveBudgetClick,
        )

        BudgetHistoryArchiveInfoCard()
    }
}

@Composable
private fun BudgetHistoryEmptyHeroCard(
    onViewActiveBudgetClick: () -> Unit,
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
            icon = SainggikIcon.History,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        Text(
            text = stringResource(Res.string.title_budget_history_empty),
            style = SainggikTheme.typography.headlineMedium,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm),
        )

        Text(
            text = stringResource(Res.string.desc_budget_history_empty),
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg),
        )

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(Res.string.button_view_active_budget),
            leadingIcon = SainggikIcon.Budget,
            size = SainggikButtonSize.Medium,
            onClick = onViewActiveBudgetClick,
        )
    }
}

@Composable
private fun BudgetHistoryArchiveInfoCard(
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
            text = stringResource(Res.string.title_budget_history_archive_info),
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurface,
        )

        BudgetHistoryInfoItem(
            icon = SainggikIcon.CompareArrows,
            title = stringResource(Res.string.title_budget_history_info_comparison),
            description = stringResource(Res.string.desc_budget_history_info_comparison),
        )

        BudgetHistoryInfoItem(
            icon = SainggikIcon.EventAvailable,
            title = stringResource(Res.string.title_budget_history_info_auto_archive),
            description = stringResource(Res.string.desc_budget_history_info_auto_archive),
        )
    }
}

@Composable
private fun BudgetHistoryInfoItem(
    icon: ImageVector,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.Top,
    ) {
        IconBadge(
            icon = icon,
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
                text = title,
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface,
            )

            Text(
                text = description,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
private fun BudgetHistoryEmptySectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier.background(color = SainggikTheme.colors.background),
        ) {
            BudgetHistoryEmptySection(
                onViewActiveBudgetClick = {},
            )
        }
    }
}
