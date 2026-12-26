package id.buaja.sainggik.feature.home.component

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikIconButton
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.ContentCopy
import id.buaja.sainggik.core.designsystem.icon.collection.EventBusy
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.IconBadge
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.home.contract.HomeState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_home_copy_previous_budget
import sainggik.shared.generated.resources.button_home_reset_budget
import sainggik.shared.generated.resources.button_later
import sainggik.shared.generated.resources.desc_home_expired_cycle
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.label_home_category_count
import sainggik.shared.generated.resources.label_home_expired_cycle_subtitle
import sainggik.shared.generated.resources.label_home_expired_cycle_summary
import sainggik.shared.generated.resources.title_home_expired_cycle_title
import kotlin.math.roundToLong

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeExpiredBudgetBottomSheet(
    prompt: HomeState.ExpiredBudgetPrompt,
    isCopying: Boolean,
    onCopyPreviousClick: () -> Unit,
    onResetBudgetClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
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
            HomeExpiredBudgetContent(
                modifier = Modifier.navigationBarsPadding(),
                prompt = prompt,
                isCopying = isCopying,
                onCopyPreviousClick = onCopyPreviousClick,
                onResetBudgetClick = onResetBudgetClick,
                onDismiss = onDismiss,
            )
        },
    )
}

@Composable
private fun HomeExpiredBudgetContent(
    prompt: HomeState.ExpiredBudgetPrompt,
    isCopying: Boolean,
    onCopyPreviousClick: () -> Unit,
    onResetBudgetClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rawDescription = stringResource(
        Res.string.desc_home_expired_cycle,
        prompt.previousPeriodLabel,
        prompt.activePeriodLabel,
    )
    val annotatedDescription = buildAnnotatedString {
        append(rawDescription)
        val prevIndex = rawDescription.indexOf(prompt.previousPeriodLabel)
        if (prevIndex >= 0) {
            addStyle(
                style = SpanStyle(
                    fontWeight = FontWeight.SemiBold,
                    color = SainggikTheme.colors.onSurface,
                ),
                start = prevIndex,
                end = prevIndex + prompt.previousPeriodLabel.length,
            )
        }
        val activeIndex = rawDescription.indexOf(prompt.activePeriodLabel)
        if (activeIndex >= 0) {
            addStyle(
                style = SpanStyle(
                    fontWeight = FontWeight.SemiBold,
                    color = SainggikTheme.colors.onSurface,
                ),
                start = activeIndex,
                end = activeIndex + prompt.activePeriodLabel.length,
            )
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconBadge(
                icon = SainggikIcon.EventBusy,
                containerSize = 44.dp,
                iconSize = 22.dp,
                shape = CircleShape,
                containerColor = SainggikTheme.colors.tertiaryContainer,
                iconTint = SainggikTheme.colors.tertiary,
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(Res.string.label_home_expired_cycle_subtitle),
                    style = SainggikTheme.typography.labelMedium,
                    color = SainggikTheme.colors.warning,
                )

                Text(
                    text = stringResource(Res.string.title_home_expired_cycle_title),
                    style = SainggikTheme.typography.titleLarge,
                    color = SainggikTheme.colors.onSurface,
                )
            }

            SainggikIconButton(
                modifier = Modifier.size(36.dp),
                icon = SainggikIcon.Close,
                contentDescription = stringResource(Res.string.label_close),
                onClick = onDismiss,
            )
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

        Text(
            text = annotatedDescription,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape = SainggikTheme.shapes.large)
                .background(color = SainggikTheme.colors.surfaceContainerLow)
                .border(
                    width = 1.dp,
                    color = SainggikTheme.colors.outlineVariant,
                    shape = SainggikTheme.shapes.large,
                )
                .padding(
                    horizontal = SainggikTheme.spacing.gutterLg,
                    vertical = SainggikTheme.spacing.gutterMd,
                ),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(Res.string.label_home_expired_cycle_summary),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )

                Text(
                    text = "${
                        formatCurrency(
                            amount = prompt.previousTotalSpent.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        )
                    } / ${
                        formatCurrency(
                            amount = prompt.previousTotalLimit.roundToLong(),
                            locale = AppLocale.INDONESIA,
                        )
                    }",
                    style = SainggikTheme.typography.titleSmall,
                    color = SainggikTheme.colors.onSurface,
                )
            }

            StatusBadge(
                text = stringResource(
                    Res.string.label_home_category_count,
                    prompt.previousCategoryCount,
                ),
            )
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(Res.string.button_home_copy_previous_budget),
            leadingIcon = SainggikIcon.ContentCopy,
            size = SainggikButtonSize.Medium,
            enable = !isCopying,
            onClick = onCopyPreviousClick,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
        ) {
            SainggikButton(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.button_home_reset_budget),
                size = SainggikButtonSize.Medium,
                enable = !isCopying,
                colors = SainggikButtonDefaults.secondaryColors(),
                onClick = onResetBudgetClick,
            )

            SainggikButton(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.button_later),
                size = SainggikButtonSize.Medium,
                enable = !isCopying,
                colors = SainggikButtonDefaults.secondaryColors(
                    contentColor = SainggikTheme.colors.onSurfaceVariant,
                ),
                onClick = onDismiss,
            )
        }
    }
}

@Preview
@Composable
private fun HomeExpiredBudgetContentPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            HomeExpiredBudgetContent(
                prompt = HomeState.ExpiredBudgetPrompt(
                    previousPeriodLabel = "25 Nov – 24 Des 2026",
                    activePeriodLabel = "25 Des 2026 – 24 Jan 2027",
                    previousTotalSpent = 4_120_000.0,
                    previousTotalLimit = 4_500_000.0,
                    previousCategoryCount = 3,
                ),
                isCopying = false,
                onCopyPreviousClick = {},
                onResetBudgetClick = {},
                onDismiss = {},
            )
        }
    }
}
