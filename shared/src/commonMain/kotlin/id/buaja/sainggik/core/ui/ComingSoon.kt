package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.ComingSoon
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.desc_coming_soon
import sainggik.shared.generated.resources.label_coming_soon_badge
import sainggik.shared.generated.resources.title_coming_soon

@Composable
fun ComingSoon(
    modifier: Modifier = Modifier,
    badgeText: String = stringResource(Res.string.label_coming_soon_badge),
    title: String = stringResource(Res.string.title_coming_soon),
    description: String = stringResource(Res.string.desc_coming_soon),
    icon: ImageVector = SainggikIcon.ComingSoon,
    badgeIcon: ImageVector = Icons.Rounded.Schedule,
) {
    Column(
        modifier = modifier
            .padding(
                horizontal = SainggikTheme.spacing.gutterXl,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ComingSoonIconBadge(
            icon = icon
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        ComingSoonStatusBadge(
            icon = badgeIcon,
            text = badgeText
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        Text(
            text = title,
            style = SainggikTheme.typography.headlineLargeMobile,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        Text(
            text = description,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ComingSoonIconBadge(
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(80.dp)
            .clip(shape = SainggikTheme.shapes.extraLarge)
            .background(
                color = SainggikTheme.colors.primary,
                shape = SainggikTheme.shapes.extraLarge
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier
                .size(32.dp),
            imageVector = icon,
            contentDescription = null,
            tint = SainggikTheme.colors.onPrimary
        )
    }
}

@Composable
private fun ComingSoonStatusBadge(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(shape = SainggikTheme.shapes.full)
            .background(
                color = SainggikTheme.colors.secondaryContainer,
                shape = SainggikTheme.shapes.full
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterMd,
                vertical = 6.dp
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = 6.dp
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier
                .size(14.dp),
            imageVector = icon,
            contentDescription = null,
            tint = SainggikTheme.colors.onSecondaryContainer
        )

        Text(
            text = text,
            style = SainggikTheme.typography.labelMedium,
            color = SainggikTheme.colors.onSecondaryContainer
        )
    }
}

@Preview
@Composable
private fun ComingSoonPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = SainggikTheme.colors.background
                )
                .padding(
                    vertical = SainggikTheme.spacing.gutterXl
                ),
            contentAlignment = Alignment.Center
        ) {
            ComingSoon()
        }
    }
}
