package id.buaja.sainggik.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.ComingSoon
import id.buaja.sainggik.core.designsystem.icon.collection.Schedule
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
    badgeIcon: ImageVector = SainggikIcon.Schedule,
) {
    Column(
        modifier = modifier
            .padding(
                horizontal = SainggikTheme.spacing.gutterXl,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        IconBadge(
            icon = icon,
            containerSize = 80.dp,
            iconSize = 32.dp,
            containerColor = SainggikTheme.colors.primary,
            iconTint = SainggikTheme.colors.onPrimary,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        StatusBadge(
            text = badgeText,
            leadingIcon = badgeIcon,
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
