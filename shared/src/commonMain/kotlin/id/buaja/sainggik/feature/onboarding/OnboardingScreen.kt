package id.buaja.sainggik.feature.onboarding

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikElevatedCard
import id.buaja.sainggik.core.designsystem.components.SainggikTextField
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.AppHeader
import id.buaja.sainggik.core.ui.AppHeaderMode
import id.buaja.sainggik.feature.onboarding.contract.OnOnboardingIntent
import id.buaja.sainggik.feature.onboarding.contract.OnboardingIntent
import id.buaja.sainggik.feature.onboarding.contract.OnboardingState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_onboarding_start
import sainggik.shared.generated.resources.button_skip
import sainggik.shared.generated.resources.desc_onboarding_cycle_reset
import sainggik.shared.generated.resources.desc_onboarding_payday
import sainggik.shared.generated.resources.desc_onboarding_select_payday
import sainggik.shared.generated.resources.label_onboarding_badge
import sainggik.shared.generated.resources.label_onboarding_first_cycle
import sainggik.shared.generated.resources.label_onboarding_nickname
import sainggik.shared.generated.resources.label_payday_option
import sainggik.shared.generated.resources.placeholder_onboarding_nickname
import sainggik.shared.generated.resources.title_onboarding_payday
import sainggik.shared.generated.resources.title_onboarding_select_payday

@Composable
internal fun OnboardingScreen(
    state: OnboardingState,
    onIntent: OnOnboardingIntent,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets(),
        topBar = {
            AppHeader(
                modifier = Modifier.statusBarsPadding(),
                mode = AppHeaderMode.TextAction(
                    text = stringResource(Res.string.button_skip),
                    onClick = {
                        onIntent.invoke(OnboardingIntent.OnSkipClick)
                    }
                )
            )
        },
        bottomBar = {
            OnboardingBottomBar(
                onStartClick = {
                    onIntent.invoke(OnboardingIntent.OnStartClick)
                }
            )
        }
    ) { paddingValues ->
        OnboardingContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            state = state,
            onIntent = onIntent
        )
    }
}

@Composable
private fun OnboardingContent(
    state: OnboardingState,
    onIntent: OnOnboardingIntent,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterSm
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg
        )
    ) {
        OnboardingIntroSection()

        CyclePeriodPreviewCard(
            cyclePeriodLabel = state.cyclePeriodLabel,
            selectedPayday = state.selectedPayday
        )

        PaydaySelectorCard(
            paydayOptions = state.paydayOptions,
            selectedPayday = state.selectedPayday,
            onPaydaySelected = { day ->
                onIntent.invoke(OnboardingIntent.OnPaydaySelected(day = day))
            }
        )

        SainggikTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = SainggikTheme.spacing.gutterLg),
            value = state.name,
            onValueChange = { value ->
                onIntent.invoke(OnboardingIntent.OnNameChanged(name = value))
            },
            label = stringResource(Res.string.label_onboarding_nickname),
            placeholder = stringResource(Res.string.placeholder_onboarding_nickname),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done
            )
        )
    }
}

@Composable
private fun OnboardingIntroSection(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterXs
        )
    ) {
        Box(
            modifier = Modifier
                .clip(shape = SainggikTheme.shapes.full)
                .background(
                    color = SainggikTheme.colors.secondaryContainer,
                    shape = SainggikTheme.shapes.full
                )
                .padding(
                    horizontal = SainggikTheme.spacing.gutterSm,
                    vertical = SainggikTheme.spacing.gutterXs
                )
        ) {
            Text(
                text = stringResource(Res.string.label_onboarding_badge),
                style = SainggikTheme.typography.labelSmall,
                color = SainggikTheme.colors.onSecondaryContainer
            )
        }

        Text(
            text = stringResource(Res.string.title_onboarding_payday),
            style = SainggikTheme.typography.headlineLargeMobile,
            color = SainggikTheme.colors.onSurface
        )

        Text(
            text = stringResource(Res.string.desc_onboarding_payday),
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant
        )
    }
}

@Composable
private fun CyclePeriodPreviewCard(
    cyclePeriodLabel: String,
    selectedPayday: Int,
    modifier: Modifier = Modifier
) {
    SainggikElevatedCard(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            )
        ) {
            Text(
                text = stringResource(Res.string.label_onboarding_first_cycle),
                style = SainggikTheme.typography.labelMedium,
                color = SainggikTheme.colors.onPrimaryContainer
            )

            Text(
                text = cyclePeriodLabel,
                style = SainggikTheme.typography.headlineMedium,
                color = SainggikTheme.colors.onPrimary
            )

            Text(
                text = stringResource(Res.string.desc_onboarding_cycle_reset, selectedPayday),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun PaydaySelectorCard(
    paydayOptions: List<Int>,
    selectedPayday: Int,
    onPaydaySelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = SainggikTheme.shapes.extraLarge)
            .background(
                color = SainggikTheme.colors.surfaceContainerLowest,
                shape = SainggikTheme.shapes.extraLarge
            )
            .border(
                width = 1.dp,
                color = SainggikTheme.colors.outlineVariant,
                shape = SainggikTheme.shapes.extraLarge
            )
            .padding(
                all = 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd
        )
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterXs
            )
        ) {
            Text(
                text = stringResource(Res.string.title_onboarding_select_payday),
                style = SainggikTheme.typography.titleSmall,
                color = SainggikTheme.colors.onSurface
            )

            Text(
                text = stringResource(Res.string.desc_onboarding_select_payday),
                style = SainggikTheme.typography.bodySmall,
                color = SainggikTheme.colors.onSurfaceVariant
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm
            )
        ) {
            paydayOptions.chunked(4).forEach { rowDays ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        space = SainggikTheme.spacing.gutterSm
                    )
                ) {
                    rowDays.forEach { day ->
                        PaydayOptionChip(
                            modifier = Modifier.weight(1f),
                            label = stringResource(Res.string.label_payday_option, day),
                            selected = day == selectedPayday,
                            onClick = {
                                onPaydaySelected(day)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PaydayOptionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor by animateColorAsState(
        targetValue = if (selected) {
            SainggikTheme.colors.primary
        } else {
            SainggikTheme.colors.surfaceContainerLow
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "paydayChipContainerColor"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            SainggikTheme.colors.onPrimary
        } else {
            SainggikTheme.colors.onSurface
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "paydayChipContentColor"
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) {
            Color.Transparent
        } else {
            SainggikTheme.colors.outlineVariant
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "paydayChipBorderColor"
    )

    Box(
        modifier = modifier
            .height(40.dp)
            .semantics {
                role = Role.RadioButton
                this.selected = selected
            }
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.large
            )
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = SainggikTheme.shapes.large
                    )
                } else {
                    Modifier
                }
            )
            .rippleClickable(
                onClick = onClick,
                role = Role.RadioButton,
                rippleColor = if (selected) {
                    SainggikTheme.colors.onPrimary
                } else {
                    SainggikTheme.colors.primary
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelMedium,
            color = contentColor,
            maxLines = 1
        )
    }
}

@Composable
private fun OnboardingBottomBar(
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = SainggikTheme.colors.surfaceContainerLowest
            )
            .navigationBarsPadding()
            .imePadding()
    ) {
        HorizontalDivider(
            thickness = 1.dp,
            color = SainggikTheme.colors.outlineVariant
        )

        SainggikButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = SainggikTheme.spacing.pageMargin,
                    vertical = SainggikTheme.spacing.gutterMd
                ),
            text = stringResource(Res.string.button_onboarding_start),
            trailingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
            onClick = onStartClick
        )
    }
}

@Preview
@Composable
private fun OnboardingScreenPreview() {
    SainggikTheme {
        OnboardingScreen(
            state = OnboardingState(
                cyclePeriodLabel = "26 Des 2026 – 25 Jan 2027"
            ),
            onIntent = {}
        )
    }
}
