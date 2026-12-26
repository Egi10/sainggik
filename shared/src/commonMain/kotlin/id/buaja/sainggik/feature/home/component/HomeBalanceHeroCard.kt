package id.buaja.sainggik.feature.home.component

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
import androidx.compose.material3.HorizontalDivider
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
import id.buaja.sainggik.core.designsystem.components.SainggikElevatedCard
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.NorthEast
import id.buaja.sainggik.core.designsystem.icon.collection.SouthWest
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingDown
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.icon.collection.Visibility
import id.buaja.sainggik.core.designsystem.icon.collection.VisibilityOff
import id.buaja.sainggik.core.designsystem.icon.collection.Warning
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.feature.home.contract.HomeState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_expenses
import sainggik.shared.generated.resources.label_home_balance_this_month
import sainggik.shared.generated.resources.label_home_status_deficit
import sainggik.shared.generated.resources.label_home_status_new_cycle
import sainggik.shared.generated.resources.label_home_status_safe
import sainggik.shared.generated.resources.label_home_status_warning
import sainggik.shared.generated.resources.label_home_toggle_balance
import sainggik.shared.generated.resources.label_income
import kotlin.math.roundToLong

@Composable
internal fun HomeBalanceHeroCard(
    remainingBalance: Double,
    totalIncome: Double,
    totalExpense: Double,
    balanceStatus: HomeState.BalanceStatus,
    isBalanceHidden: Boolean,
    onToggleBalanceVisibility: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val badgeIcon = when (balanceStatus) {
        HomeState.BalanceStatus.SAFE -> SainggikIcon.TrendingUp
        HomeState.BalanceStatus.WARNING -> SainggikIcon.Warning
        HomeState.BalanceStatus.DEFICIT -> SainggikIcon.TrendingDown
    }
    val badgeText = when (balanceStatus) {
        HomeState.BalanceStatus.SAFE -> stringResource(Res.string.label_home_status_safe)
        HomeState.BalanceStatus.WARNING -> stringResource(Res.string.label_home_status_warning)
        HomeState.BalanceStatus.DEFICIT -> stringResource(Res.string.label_home_status_deficit)
    }
    val badgeContainerColor = when (balanceStatus) {
        HomeState.BalanceStatus.SAFE -> SainggikTheme.colors.secondaryContainer
        HomeState.BalanceStatus.WARNING -> SainggikTheme.colors.tertiaryContainer
        HomeState.BalanceStatus.DEFICIT -> SainggikTheme.colors.errorContainer
    }
    val badgeContentColor = when (balanceStatus) {
        HomeState.BalanceStatus.SAFE -> SainggikTheme.colors.onSecondaryContainer
        HomeState.BalanceStatus.WARNING -> SainggikTheme.colors.onTertiaryContainer
        HomeState.BalanceStatus.DEFICIT -> SainggikTheme.colors.onErrorContainer
    }

    SainggikElevatedCard(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(Res.string.label_home_balance_this_month),
                    style = SainggikTheme.typography.labelMedium,
                    color = SainggikTheme.colors.onPrimaryContainer,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(shape = SainggikTheme.shapes.full)
                        .rippleClickable(
                            onClick = onToggleBalanceVisibility,
                            role = Role.Button,
                            rippleColor = SainggikTheme.colors.onPrimary,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        modifier = Modifier.size(18.dp),
                        imageVector = if (isBalanceHidden) {
                            SainggikIcon.VisibilityOff
                        } else {
                            SainggikIcon.Visibility
                        },
                        contentDescription = stringResource(Res.string.label_home_toggle_balance),
                        tint = SainggikTheme.colors.onPrimaryContainer,
                    )
                }
            }

            StatusBadge(
                text = badgeText,
                leadingIcon = badgeIcon,
                containerColor = badgeContainerColor,
                contentColor = badgeContentColor,
            )
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXs))

        Text(
            text = if (isBalanceHidden) {
                "Rp •••••••"
            } else {
                formatCurrency(
                    amount = remainingBalance.roundToLong(),
                    locale = AppLocale.INDONESIA,
                )
            },
            style = SainggikTheme.typography.displayLargeMobile,
            color = SainggikTheme.colors.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            HeroFlowBox(
                modifier = Modifier.weight(1f),
                icon = SainggikIcon.SouthWest,
                label = stringResource(Res.string.label_income),
                value = if (isBalanceHidden) {
                    "Rp ••••••"
                } else {
                    formatCurrency(
                        amount = totalIncome.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    )
                },
            )

            HeroFlowBox(
                modifier = Modifier.weight(1f),
                icon = SainggikIcon.NorthEast,
                label = stringResource(Res.string.label_expenses),
                value = if (isBalanceHidden) {
                    "Rp ••••••"
                } else {
                    formatCurrency(
                        amount = totalExpense.roundToLong(),
                        locale = AppLocale.INDONESIA,
                    )
                },
            )
        }
    }
}

@Composable
internal fun HomeEmptyBalanceHeroCard(
    modifier: Modifier = Modifier,
) {
    val zeroFormatted = formatCurrency(
        amount = 0L,
        locale = AppLocale.INDONESIA,
    )

    SainggikElevatedCard(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(Res.string.label_home_balance_this_month),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onPrimaryContainer,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            StatusBadge(
                text = stringResource(Res.string.label_home_status_new_cycle),
                containerColor = SainggikTheme.colors.onPrimary.copy(alpha = 0.16f),
                contentColor = SainggikTheme.colors.onPrimary,
            )
        }

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXs))

        Text(
            text = zeroFormatted,
            style = SainggikTheme.typography.displayLargeMobile,
            color = SainggikTheme.colors.onPrimary,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        HorizontalDivider(
            color = SainggikTheme.colors.onPrimary.copy(alpha = 0.16f),
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterMd))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterMd),
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(Res.string.label_income),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onPrimaryContainer,
                )

                Text(
                    text = zeroFormatted,
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onPrimary,
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(Res.string.label_expenses),
                    style = SainggikTheme.typography.bodySmall,
                    color = SainggikTheme.colors.onPrimaryContainer,
                )

                Text(
                    text = zeroFormatted,
                    style = SainggikTheme.typography.titleMedium,
                    color = SainggikTheme.colors.onPrimary,
                )
            }
        }
    }
}

@Composable
private fun HeroFlowBox(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = SainggikTheme.colors.onPrimary.copy(alpha = 0.12f),
                shape = SainggikTheme.shapes.large,
            )
            .padding(
                horizontal = SainggikTheme.spacing.gutterMd,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterXs),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                modifier = Modifier.size(14.dp),
                imageVector = icon,
                contentDescription = null,
                tint = SainggikTheme.colors.onPrimaryContainer,
            )

            Text(
                text = label,
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onPrimaryContainer,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Text(
            text = value,
            style = SainggikTheme.typography.titleMedium,
            color = SainggikTheme.colors.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview
@Composable
private fun HomeBalanceHeroCardPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterLg),
        ) {
            HomeBalanceHeroCard(
                remainingBalance = 8_450_000.0,
                totalIncome = 12_500_000.0,
                totalExpense = 4_050_000.0,
                balanceStatus = HomeState.BalanceStatus.SAFE,
                isBalanceHidden = false,
                onToggleBalanceVisibility = {},
            )

            HomeEmptyBalanceHeroCard()
        }
    }
}
