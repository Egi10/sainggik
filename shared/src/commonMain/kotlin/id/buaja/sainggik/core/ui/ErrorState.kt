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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.ErrorOutline
import id.buaja.sainggik.core.designsystem.icon.collection.Refresh
import id.buaja.sainggik.core.designsystem.icon.collection.SyncProblem
import id.buaja.sainggik.core.designsystem.icon.collection.VerifiedUser
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_retry
import sainggik.shared.generated.resources.desc_error_load_data
import sainggik.shared.generated.resources.desc_error_step_local_safe
import sainggik.shared.generated.resources.desc_error_step_reload
import sainggik.shared.generated.resources.label_error_load_data_badge
import sainggik.shared.generated.resources.label_error_try_steps
import sainggik.shared.generated.resources.title_error_load_data
import sainggik.shared.generated.resources.title_error_step_local_safe
import sainggik.shared.generated.resources.title_error_step_reload

@Composable
fun ErrorState(
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
    badgeText: String = stringResource(Res.string.label_error_load_data_badge),
    title: String = stringResource(Res.string.title_error_load_data),
    description: String = stringResource(Res.string.desc_error_load_data),
    retryButtonText: String = stringResource(Res.string.button_retry),
    icon: ImageVector = SainggikIcon.SyncProblem,
    badgeIcon: ImageVector = SainggikIcon.ErrorOutline,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterXl,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        IconBadge(
            icon = icon,
            containerSize = 80.dp,
            iconSize = 32.dp,
            containerColor = SainggikTheme.colors.errorContainer,
            iconTint = SainggikTheme.colors.onErrorContainer,
        )

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterLg),
        )

        StatusBadge(
            text = badgeText,
            leadingIcon = badgeIcon,
            containerColor = SainggikTheme.colors.errorContainer,
            contentColor = SainggikTheme.colors.onErrorContainer,
        )

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterLg),
        )

        Text(
            text = title,
            style = SainggikTheme.typography.headlineLargeMobile,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterSm),
        )

        Text(
            modifier = Modifier.padding(
                horizontal = SainggikTheme.spacing.gutterMd,
            ),
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )

        Spacer(
            modifier = Modifier.height(28.dp),
        )

        ErrorSuggestionsSection(
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(
            modifier = Modifier.height(SainggikTheme.spacing.gutterXl),
        )

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = retryButtonText,
            leadingIcon = SainggikIcon.Refresh,
            size = SainggikButtonSize.Large,
            onClick = onRetryClick,
        )
    }
}

@Composable
private fun ErrorSuggestionsSection(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Text(
            text = stringResource(Res.string.label_error_try_steps),
            style = SainggikTheme.typography.labelLarge,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        SainggikCard(
            contentPadding = PaddingValues(all = 0.dp),
        ) {
            ErrorSuggestionRow(
                icon = SainggikIcon.Refresh,
                iconContainerColor = SainggikTheme.colors.surfaceContainer,
                iconTint = SainggikTheme.colors.primary,
                title = stringResource(Res.string.title_error_step_reload),
                description = stringResource(Res.string.desc_error_step_reload),
            )

            HorizontalDivider(
                color = SainggikTheme.colors.outlineVariant,
            )

            ErrorSuggestionRow(
                icon = SainggikIcon.VerifiedUser,
                iconContainerColor = SainggikTheme.colors.secondaryContainer,
                iconTint = SainggikTheme.colors.onSecondaryContainer,
                title = stringResource(Res.string.title_error_step_local_safe),
                description = stringResource(Res.string.desc_error_step_local_safe),
            )
        }
    }
}

@Composable
private fun ErrorSuggestionRow(
    icon: ImageVector,
    iconContainerColor: Color,
    iconTint: Color,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(all = SainggikTheme.spacing.gutterLg),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconBadge(
            icon = icon,
            containerSize = 40.dp,
            iconSize = 20.dp,
            shape = SainggikTheme.shapes.medium,
            containerColor = iconContainerColor,
            iconTint = iconTint,
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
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
private fun ErrorStatePreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = SainggikTheme.colors.background,
                ),
            contentAlignment = Alignment.Center,
        ) {
            ErrorState(
                onRetryClick = {},
            )
        }
    }
}
