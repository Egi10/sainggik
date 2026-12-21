package id.buaja.sainggik.core.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikIconButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.Settings
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.app_icon
import sainggik.shared.generated.resources.app_name

@Immutable
sealed interface AppHeaderMode {
    @Immutable
    data object None : AppHeaderMode

    @Immutable
    data class TextAction(
        val text: String,
        val onClick: () -> Unit,
    ) : AppHeaderMode

    @Immutable
    data class IconOnly(
        val icon: ImageVector,
        val contentDescription: String?,
        val onClick: () -> Unit,
    ) : AppHeaderMode

    @Immutable
    data class IconWithAction(
        val icon: ImageVector,
        val iconContentDescription: String?,
        val onIconClick: () -> Unit,
        val actionText: String,
        val actionLeadingIcon: ImageVector? = null,
        val onActionClick: () -> Unit,
    ) : AppHeaderMode
}

@Composable
fun AppHeader(
    mode: AppHeaderMode,
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.app_name),
    subtitle: String? = null,
    logo: DrawableResource = Res.drawable.app_icon,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BrandIdentity(
            modifier = Modifier.weight(1f),
            logo = logo,
            title = title,
            subtitle = subtitle,
        )

        TrailingContent(
            mode = mode,
        )
    }
}

@Composable
private fun BrandIdentity(
    logo: DrawableResource,
    title: String,
    subtitle: String?,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(
                    shape = SainggikTheme.shapes.large
                )
                .background(
                    color = SainggikTheme.colors.surfaceContainerLowest,
                    shape = SainggikTheme.shapes.large,
                )
                .border(
                    width = 1.dp,
                    color = SainggikTheme.colors.outlineVariant,
                    shape = SainggikTheme.shapes.large,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                modifier = Modifier
                    .size(26.dp),
                painter = painterResource(logo),
                contentDescription = null,
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
        ) {
            Text(
                text = title,
                style = SainggikTheme.typography.titleMedium,
                color = SainggikTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = SainggikTheme.typography.labelSmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun TrailingContent(
    mode: AppHeaderMode,
    modifier: Modifier = Modifier,
) {
    when (mode) {
        AppHeaderMode.None -> Unit

        is AppHeaderMode.TextAction -> {
            Box(
                modifier = modifier
                    .defaultMinSize(minHeight = 40.dp)
                    .clip(shape = SainggikTheme.shapes.full)
                    .rippleClickable(
                        onClick = mode.onClick,
                        role = Role.Button,
                        rippleColor = SainggikTheme.colors.onSurfaceVariant,
                    )
                    .padding(
                        horizontal = SainggikTheme.spacing.gutterMd,
                        vertical = SainggikTheme.spacing.gutterSm,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = mode.text,
                    style = SainggikTheme.typography.labelLarge,
                    color = SainggikTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        is AppHeaderMode.IconOnly -> {
            SainggikIconButton(
                modifier = modifier,
                icon = mode.icon,
                contentDescription = mode.contentDescription,
                onClick = mode.onClick,
            )
        }

        is AppHeaderMode.IconWithAction -> {
            Row(
                modifier = modifier,
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterSm,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SainggikIconButton(
                    icon = mode.icon,
                    contentDescription = mode.iconContentDescription,
                    onClick = mode.onIconClick,
                )

                SainggikButton(
                    modifier = Modifier.height(SainggikButtonDefaults.IconButtonSize),
                    text = mode.actionText,
                    leadingIcon = mode.actionLeadingIcon,
                    onClick = mode.onActionClick,
                    size = SainggikButtonSize.Small,
                    colors = SainggikButtonDefaults.primaryColors(
                        containerColor = SainggikTheme.colors.secondaryContainer,
                        contentColor = SainggikTheme.colors.onSecondaryContainer,
                    ),
                    contentPadding = PaddingValues(
                        horizontal = SainggikTheme.spacing.gutterLg,
                        vertical = SainggikTheme.spacing.gutterSm,
                    ),
                )
            }
        }
    }
}

@Preview
@Composable
private fun AppHeaderPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = SainggikTheme.colors.surfaceContainerLow),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
        ) {
            AppHeader(
                mode = AppHeaderMode.TextAction(
                    text = "Lewati",
                    onClick = {},
                ),
            )

            AppHeader(
                subtitle = "Desember 2026",
                mode = AppHeaderMode.IconWithAction(
                    icon = SainggikIcon.Settings,
                    iconContentDescription = "Pengaturan",
                    onIconClick = {},
                    actionText = "Catat",
                    actionLeadingIcon = SainggikIcon.Add,
                    onActionClick = {},
                ),
            )

            AppHeader(
                subtitle = "Desember 2026",
                mode = AppHeaderMode.IconOnly(
                    icon = SainggikIcon.Settings,
                    contentDescription = "Pengaturan",
                    onClick = {},
                ),
            )
        }
    }
}
