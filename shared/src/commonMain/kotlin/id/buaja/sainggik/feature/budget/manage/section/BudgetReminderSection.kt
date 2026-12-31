package id.buaja.sainggik.feature.budget.manage.section

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.NotificationsActive
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.feature.budget.manage.contract.BudgetManageState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_budget_reminder_home
import sainggik.shared.generated.resources.label_budget_reminder_home

@Composable
internal fun BudgetReminderSection(
    selectedThreshold: Int,
    thresholdOptions: List<Int>,
    onThresholdSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.label_budget_reminder_home),
    description: String = stringResource(Res.string.desc_budget_reminder_home),
) {
    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterXs),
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

            Icon(
                modifier = Modifier
                    .padding(
                        start = SainggikTheme.spacing.gutterSm,
                        top = 2.dp,
                    )
                    .size(18.dp),
                imageVector = SainggikIcon.NotificationsActive,
                contentDescription = null,
                tint = SainggikTheme.colors.onTertiaryContainer,
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm
            ),
        ) {
            thresholdOptions.forEach { threshold ->
                val isSelected = selectedThreshold == threshold
                val containerColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        SainggikTheme.colors.tertiaryContainer
                    } else {
                        SainggikTheme.colors.surfaceContainerLowest
                    },
                    animationSpec = SainggikTheme.motion.stateChange.tween(),
                    label = "thresholdContainerColor",
                )
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        SainggikTheme.colors.onTertiaryContainer
                    } else {
                        SainggikTheme.colors.onSurface
                    },
                    animationSpec = SainggikTheme.motion.stateChange.tween(),
                    label = "thresholdContentColor",
                )
                val borderColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        Color.Transparent
                    } else {
                        SainggikTheme.colors.outlineVariant
                    },
                    animationSpec = SainggikTheme.motion.stateChange.tween(),
                    label = "thresholdBorderColor",
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(34.dp)
                        .clip(
                            shape = SainggikTheme.shapes.full
                        )
                        .background(
                            color = containerColor,
                            shape = SainggikTheme.shapes.full,
                        )
                        .border(
                            width = 1.dp,
                            color = borderColor,
                            shape = SainggikTheme.shapes.full,
                        )
                        .rippleClickable(
                            onClick = { onThresholdSelected(threshold) },
                            role = Role.RadioButton,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "$threshold%",
                        style = SainggikTheme.typography.labelMedium,
                        color = contentColor,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun BudgetReminderSectionPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            BudgetReminderSection(
                selectedThreshold = 80,
                thresholdOptions = BudgetManageState.DefaultWarningThresholds,
                onThresholdSelected = {},
            )
        }
    }
}
