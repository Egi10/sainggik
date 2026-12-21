package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Budget
import id.buaja.sainggik.core.designsystem.icon.collection.Next
import id.buaja.sainggik.core.designsystem.icon.collection.Saving
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Immutable
data class SainggikCardColors(
    val containerColor: Color,
    val borderColor: Color,
    val shadowColor: Color = Color.Transparent,
    val iconContainerColor: Color = Color.Transparent,
    val iconTint: Color = Color.Unspecified
)

object SainggikCardDefaults {
    val ElevatedElevation = 12.dp
    val ElevatedContentPadding = PaddingValues(
        all = 24.dp
    )
    val ContentPadding = PaddingValues(
        all = 16.dp
    )

    @Composable
    fun elevatedCardColors(
        containerColor: Color = SainggikTheme.colors.primary,
        borderColor: Color = Color.Transparent,
        shadowColor: Color = SainggikTheme.colors.primary.copy(alpha = 0.18f)
    ): SainggikCardColors = SainggikCardColors(
        containerColor = containerColor,
        borderColor = borderColor,
        shadowColor = shadowColor
    )

    @Composable
    fun cardColors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        iconContainerColor: Color = SainggikTheme.colors.secondaryContainer,
        iconTint: Color = SainggikTheme.colors.onSecondaryContainer
    ): SainggikCardColors = SainggikCardColors(
        containerColor = containerColor,
        borderColor = borderColor,
        iconContainerColor = iconContainerColor,
        iconTint = iconTint
    )
}

@Composable
fun SainggikElevatedCard(
    modifier: Modifier = Modifier,
    colors: SainggikCardColors = SainggikCardDefaults.elevatedCardColors(),
    shape: Shape = SainggikTheme.shapes.extraLarge,
    elevation: Dp = SainggikCardDefaults.ElevatedElevation,
    contentPadding: PaddingValues = SainggikCardDefaults.ElevatedContentPadding,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = colors.shadowColor,
                spotColor = colors.shadowColor
            )
            .clip(
                shape = shape
            )
            .background(
                color = colors.containerColor,
                shape = shape
            )
            .then(
                if (colors.borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = colors.borderColor,
                        shape = shape
                    )
                } else {
                    Modifier
                }
            )
            .padding(
                paddingValues = contentPadding
            ),
        content = content
    )
}

@Composable
fun SainggikCard(
    modifier: Modifier = Modifier,
    colors: SainggikCardColors = SainggikCardDefaults.cardColors(),
    shape: Shape = SainggikTheme.shapes.extraLarge,
    borderWidth: Dp = 1.dp,
    contentPadding: PaddingValues = SainggikCardDefaults.ContentPadding,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(
                shape = shape,
            )
            .background(
                color = colors.containerColor,
                shape = shape,
            )
            .then(
                if (colors.borderColor != Color.Transparent) {
                    Modifier.border(
                        width = borderWidth,
                        color = colors.borderColor,
                        shape = shape,
                    )
                } else {
                    Modifier
                }
            )
            .padding(
                paddingValues = contentPadding,
            ),
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        content = content,
    )
}

@Composable
fun SainggikActionCard(
    title: String,
    description: String,
    actionLabel: String,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    colors: SainggikCardColors = SainggikCardDefaults.cardColors()
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(
                shape = SainggikTheme.shapes.large
            )
            .background(
                color = colors.containerColor,
                shape = SainggikTheme.shapes.large
            )
            .border(
                width = 1.dp,
                color = colors.borderColor,
                shape = SainggikTheme.shapes.large
            )
            .padding(
                paddingValues = SainggikCardDefaults.ContentPadding
            )
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd
            ),
            verticalAlignment = Alignment.Top
        ) {
            leadingIcon?.let {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(
                            shape = SainggikTheme.shapes.medium
                        )
                        .background(
                            color = colors.iconContainerColor,
                            shape = SainggikTheme.shapes.medium
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        modifier = Modifier
                            .size(20.dp),
                        imageVector = it,
                        contentDescription = null,
                        tint = colors.iconTint
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterXs
                )
            ) {
                Text(
                    text = title,
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onSurface
                )

                Text(
                    text = description,
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant
                )
            }
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterLg)
        )

        SainggikSecondaryButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = actionLabel,
            onClick = onActionClick
        )
    }
}

@Composable
fun SainggikInteractiveCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: SainggikCardColors = SainggikCardDefaults.cardColors(),
    shape: Shape = SainggikTheme.shapes.large,
    contentPadding: PaddingValues = SainggikCardDefaults.ContentPadding,
    enabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .clip(
                shape = shape
            )
            .background(
                color = colors.containerColor,
                shape = shape
            )
            .border(
                width = 1.dp,
                color = colors.borderColor,
                shape = shape
            )
            .rippleClickable(
                onClick = onClick,
                enabled = enabled,
                role = Role.Button
            )
            .padding(
                paddingValues = contentPadding
            ),
        content = content
    )
}

@Composable
fun SainggikPocketCard(
    title: String,
    amount: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    icon: ImageVector? = null,
    colors: SainggikCardColors = SainggikCardDefaults.cardColors(),
    showChevron: Boolean = true
) {
    SainggikInteractiveCard(
        modifier = modifier,
        onClick = onClick,
        colors = colors,
        shape = SainggikTheme.shapes.extraLarge,
        contentPadding = SainggikCardDefaults.ContentPadding
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            icon?.let {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(
                            shape = SainggikTheme.shapes.medium
                        )
                        .background(
                            color = colors.iconContainerColor,
                            shape = SainggikTheme.shapes.medium
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        modifier = Modifier
                            .size(20.dp),
                        imageVector = it,
                        contentDescription = null,
                        tint = colors.iconTint
                    )
                }
            }

            if (showChevron) {
                Icon(
                    modifier = Modifier
                        .size(18.dp),
                    imageVector = SainggikIcon.Next,
                    contentDescription = null,
                    tint = SainggikTheme.colors.onSurfaceVariant
                )
            }
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd)
        )

        Text(
            text = title,
            style = SainggikTheme.typography.titleMedium,
            color = SainggikTheme.colors.onSurface
        )

        subtitle?.let {
            Spacer(
                modifier = Modifier
                    .height(SainggikTheme.spacing.gutterXs)
            )

            Text(
                text = it,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant
            )
        }

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterSm)
        )

        Text(
            text = amount,
            style = SainggikTheme.typography.monoMedium,
            color = SainggikTheme.colors.primary
        )
    }
}

@Preview
@Composable
private fun SainggikCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin
                ),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg
            )
        ) {
            SainggikElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Total Saldo Kantong",
                    style = SainggikTheme.typography.labelMedium,
                    color = SainggikTheme.colors.onPrimaryContainer
                )

                Spacer(
                    modifier = Modifier
                        .height(SainggikTheme.spacing.gutterXs)
                )

                Text(
                    text = "Rp 8.450.000",
                    style = SainggikTheme.typography.displayLargeMobile,
                    color = SainggikTheme.colors.onPrimary
                )
            }

            SainggikCard(
                verticalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterXs,
                ),
            ) {
                Text(
                    text = "Judul Kartu",
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onSurface,
                )

                Text(
                    text = "Deskripsi singkat di dalam SainggikCard.",
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onSurfaceVariant,
                )
            }

            SainggikActionCard(
                title = "Atur Budget Bulan Ini",
                description = "Pantau batas pengeluaran tiap kategori biar cashflow tetap aman.",
                actionLabel = "Atur Budget",
                leadingIcon = SainggikIcon.Budget,
                onActionClick = {}
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = SainggikTheme.spacing.gutterMd
                )
            ) {
                SainggikPocketCard(
                    modifier = Modifier
                        .weight(1f),
                    title = "Dana Darurat",
                    subtitle = "Target Rp 10 jt",
                    amount = "Rp 5.200.000",
                    icon = SainggikIcon.Saving,
                    onClick = {}
                )

                SainggikInteractiveCard(
                    modifier = Modifier
                        .weight(1f),
                    onClick = {}
                ) {
                    Text(
                        text = "Pemasukan",
                        style = SainggikTheme.typography.labelMedium,
                        color = SainggikTheme.colors.onSurfaceVariant
                    )

                    Spacer(
                        modifier = Modifier
                            .height(SainggikTheme.spacing.gutterSm)
                    )

                    Text(
                        text = "Rp 6.500.000",
                        style = SainggikTheme.typography.monoMedium,
                        color = SainggikTheme.colors.success
                    )
                }
            }
        }
    }
}
