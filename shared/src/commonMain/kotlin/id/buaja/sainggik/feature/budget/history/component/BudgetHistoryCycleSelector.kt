package id.buaja.sainggik.feature.budget.history.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.ChevronLeft
import id.buaja.sainggik.core.designsystem.icon.collection.ChevronRight
import id.buaja.sainggik.core.designsystem.icon.collection.ExpandMore
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_next_cycle
import sainggik.shared.generated.resources.label_previous_cycle

@Composable
internal fun BudgetHistoryCycleSelector(
    periodLabel: String,
    canGoPrevious: Boolean,
    canGoNext: Boolean,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onOpenPickerClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikCard(
        modifier = modifier,
        shape = SainggikTheme.shapes.full,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterXs,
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
            CycleStepButton(
                icon = SainggikIcon.ChevronLeft,
                contentDescription = stringResource(Res.string.label_previous_cycle),
                enabled = canGoPrevious,
                onClick = onPreviousClick,
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(shape = SainggikTheme.shapes.full)
                    .rippleClickable(
                        onClick = onOpenPickerClick,
                        role = Role.Button,
                    )
                    .padding(
                        horizontal = SainggikTheme.spacing.gutterSm,
                        vertical = SainggikTheme.spacing.gutterSm,
                    ),
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                    alignment = Alignment.CenterHorizontally,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    modifier = Modifier.size(18.dp),
                    imageVector = SainggikIcon.Calendar,
                    contentDescription = null,
                    tint = SainggikTheme.colors.primary,
                )

                Text(
                    text = periodLabel,
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Icon(
                    modifier = Modifier.size(18.dp),
                    imageVector = SainggikIcon.ExpandMore,
                    contentDescription = null,
                    tint = SainggikTheme.colors.onSurface,
                )
            }

            CycleStepButton(
                icon = SainggikIcon.ChevronRight,
                contentDescription = stringResource(Res.string.label_next_cycle),
                enabled = canGoNext,
                onClick = onNextClick,
            )
        }
    }
}

@Composable
private fun CycleStepButton(
    icon: ImageVector,
    contentDescription: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val containerColor = if (enabled) {
        SainggikTheme.colors.surfaceContainer
    } else {
        SainggikTheme.colors.surfaceContainerLow
    }
    val iconTint = if (enabled) {
        SainggikTheme.colors.onSurface
    } else {
        SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.4f)
    }

    Box(
        modifier = modifier
            .size(40.dp)
            .clip(
                shape = SainggikTheme.shapes.full
            )
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.full,
            )
            .rippleClickable(
                onClick = onClick,
                enabled = enabled,
                role = Role.Button,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            modifier = Modifier
                .size(18.dp),
            imageVector = icon,
            contentDescription = contentDescription,
            tint = iconTint,
        )
    }
}

@Preview
@Composable
private fun BudgetHistoryCycleSelectorPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            BudgetHistoryCycleSelector(
                periodLabel = "26 Nov – 25 Des 2026",
                canGoPrevious = true,
                canGoNext = false,
                onPreviousClick = {},
                onNextClick = {},
                onOpenPickerClick = {},
            )

            BudgetHistoryCycleSelector(
                periodLabel = "26 Nov – 25 Des 2026",
                canGoPrevious = false,
                canGoNext = false,
                onPreviousClick = {},
                onNextClick = {},
                onOpenPickerClick = {},
            )
        }
    }
}
