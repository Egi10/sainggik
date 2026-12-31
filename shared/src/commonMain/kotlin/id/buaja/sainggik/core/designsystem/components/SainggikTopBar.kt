package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Add
import id.buaja.sainggik.core.designsystem.icon.collection.ArrowBack
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.Edit
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class SainggikTopBarColors(
    val titleColor: Color,
    val navigationColors: SainggikButtonColors,
    val actionButtonColors: SainggikButtonColors,
    val actionIconColors: SainggikButtonColors,
)

object SainggikTopBarDefaults {
    @Composable
    fun colors(
        titleColor: Color = SainggikTheme.colors.onSurface,
        navigationColors: SainggikButtonColors = SainggikButtonDefaults.iconColors(),
        actionButtonColors: SainggikButtonColors = SainggikButtonDefaults.primaryColors(
            containerColor = SainggikTheme.colors.secondaryContainer,
            contentColor = SainggikTheme.colors.onSecondaryContainer,
        ),
        actionIconColors: SainggikButtonColors = SainggikButtonDefaults.iconColors(),
    ): SainggikTopBarColors = SainggikTopBarColors(
        titleColor = titleColor,
        navigationColors = navigationColors,
        actionButtonColors = actionButtonColors,
        actionIconColors = actionIconColors,
    )
}

enum class SainggikTopBarMode {
    BACK,
    CLOSE,
    BACK_WITH_ACTION,
    BACK_WITH_ICON,
}

@Composable
fun SainggikTopBar(
    title: String,
    onNavigationClick: () -> Unit,
    modifier: Modifier = Modifier,
    mode: SainggikTopBarMode = SainggikTopBarMode.BACK,
    navigationContentDescription: String? = null,
    actionText: String? = null,
    actionIcon: ImageVector? = null,
    actionContentDescription: String? = null,
    onActionClick: (() -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
    colors: SainggikTopBarColors = SainggikTopBarDefaults.colors(),
) {
    val navigationIcon = when (mode) {
        SainggikTopBarMode.CLOSE -> SainggikIcon.Close
        SainggikTopBarMode.BACK,
        SainggikTopBarMode.BACK_WITH_ACTION,
        SainggikTopBarMode.BACK_WITH_ICON -> SainggikIcon.ArrowBack
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                top = SainggikTheme.spacing.gutterLg,
                start = SainggikTheme.spacing.gutterLg,
                end = SainggikTheme.spacing.gutterLg,
                bottom = SainggikTheme.spacing.gutterMd
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SainggikIconButton(
            icon = navigationIcon,
            contentDescription = navigationContentDescription,
            onClick = onNavigationClick,
            colors = colors.navigationColors,
        )

        Text(
            modifier = Modifier
                .weight(1f),
            text = title,
            style = SainggikTheme.typography.titleLarge,
            color = colors.titleColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        when (mode) {
            SainggikTopBarMode.BACK,
            SainggikTopBarMode.CLOSE -> {
                trailingContent?.invoke()
            }

            SainggikTopBarMode.BACK_WITH_ACTION -> {
                if (!actionText.isNullOrBlank() && onActionClick != null) {
                    SainggikButton(
                        modifier = Modifier.height(SainggikButtonDefaults.IconButtonSize),
                        text = actionText,
                        leadingIcon = actionIcon,
                        onClick = onActionClick,
                        size = SainggikButtonSize.Small,
                        colors = colors.actionButtonColors,
                        contentPadding = PaddingValues(
                            horizontal = SainggikTheme.spacing.gutterLg,
                            vertical = SainggikTheme.spacing.gutterSm,
                        ),
                    )
                }
            }

            SainggikTopBarMode.BACK_WITH_ICON -> {
                if (actionIcon != null && onActionClick != null) {
                    SainggikIconButton(
                        icon = actionIcon,
                        contentDescription = actionContentDescription,
                        onClick = onActionClick,
                        colors = colors.actionIconColors,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun SainggikTopBarPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = SainggikTheme.colors.background),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
        ) {
            SainggikTopBar(
                title = "Riwayat Budget",
                mode = SainggikTopBarMode.BACK,
                onNavigationClick = {},
            )

            SainggikTopBar(
                title = "Kategori",
                mode = SainggikTopBarMode.BACK_WITH_ACTION,
                onNavigationClick = {},
                actionText = "Kategori",
                actionIcon = SainggikIcon.Add,
                onActionClick = {},
            )

            SainggikTopBar(
                title = "Tambah Kategori",
                mode = SainggikTopBarMode.CLOSE,
                onNavigationClick = {},
            )

            SainggikTopBar(
                title = "Detail Kantong",
                mode = SainggikTopBarMode.BACK_WITH_ICON,
                onNavigationClick = {},
                actionIcon = SainggikIcon.Edit,
                onActionClick = {},
            )
        }
    }
}
