package id.buaja.sainggik.feature.setting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Alarm
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.icon.collection.CloudDone
import id.buaja.sainggik.core.designsystem.icon.collection.DeleteForever
import id.buaja.sainggik.core.designsystem.icon.collection.Info
import id.buaja.sainggik.core.designsystem.icon.collection.VisibilityOff
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.zeroInsets
import id.buaja.sainggik.core.ui.StatusBadge
import id.buaja.sainggik.domain.model.configuration.SettingMenuBadge
import id.buaja.sainggik.domain.model.configuration.SettingMenuId
import id.buaja.sainggik.domain.model.configuration.SettingMenuItem
import id.buaja.sainggik.domain.model.configuration.SettingMenuSection
import id.buaja.sainggik.domain.model.configuration.SettingMenuValue
import id.buaja.sainggik.domain.model.configuration.SettingSectionId
import id.buaja.sainggik.feature.setting.component.SettingItemDivider
import id.buaja.sainggik.feature.setting.component.SettingNavigationItem
import id.buaja.sainggik.feature.setting.component.SettingSectionGroup
import id.buaja.sainggik.feature.setting.component.SettingToggleItem
import id.buaja.sainggik.feature.setting.contract.OnSettingIntent
import id.buaja.sainggik.feature.setting.contract.SettingIntent
import id.buaja.sainggik.feature.setting.contract.SettingState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_setting_reset_local
import sainggik.shared.generated.resources.label_back
import sainggik.shared.generated.resources.label_setting_backup_coming_soon
import sainggik.shared.generated.resources.label_setting_backup_subtitle
import sainggik.shared.generated.resources.label_setting_category_subtitle
import sainggik.shared.generated.resources.label_setting_hide_balance_subtitle
import sainggik.shared.generated.resources.label_setting_payday_first
import sainggik.shared.generated.resources.label_setting_payday_range
import sainggik.shared.generated.resources.label_setting_reminder_subtitle
import sainggik.shared.generated.resources.label_setting_version
import sainggik.shared.generated.resources.title_setting
import sainggik.shared.generated.resources.title_setting_about
import sainggik.shared.generated.resources.title_setting_backup
import sainggik.shared.generated.resources.title_setting_daily_reminder
import sainggik.shared.generated.resources.title_setting_hide_balance
import sainggik.shared.generated.resources.title_setting_manage_category
import sainggik.shared.generated.resources.title_setting_payday_cycle
import sainggik.shared.generated.resources.title_setting_section_cycle
import sainggik.shared.generated.resources.title_setting_section_data
import sainggik.shared.generated.resources.title_setting_section_preferences

@Composable
internal fun SettingScreen(
    state: SettingState,
    onIntent: OnSettingIntent,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        contentWindowInsets = WindowInsets.zeroInsets,
        topBar = {
            SainggikTopBar(
                modifier = Modifier.statusBarsPadding(),
                title = stringResource(Res.string.title_setting),
                mode = SainggikTopBarMode.BACK,
                navigationContentDescription = stringResource(Res.string.label_back),
                onNavigationClick = {
                    onIntent.invoke(SettingIntent.OnBackClick)
                },
            )
        },
    ) { paddingValues ->
        SettingContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun SettingContent(
    state: SettingState,
    onIntent: OnSettingIntent,
    modifier: Modifier = Modifier,
) {
    val navBarBottomPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = SainggikTheme.spacing.pageMargin,
            end = SainggikTheme.spacing.pageMargin,
            top = SainggikTheme.spacing.gutterXs,
            bottom = SainggikTheme.spacing.gutterXl + navBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        items(
            items = state.sections,
            key = { section -> section.id.name },
        ) { section ->
            SettingSectionGroup(
                title = section.id.toTitle(),
            ) {
                section.items.forEachIndexed { index, item ->
                    if (index > 0) {
                        SettingItemDivider()
                    }

                    SettingMenuItemRow(
                        item = item,
                        onIntent = onIntent,
                    )
                }
            }
        }

        item(key = "reset_local_data") {
            SainggikButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                text = stringResource(Res.string.button_setting_reset_local),
                leadingIcon = SainggikIcon.DeleteForever,
                size = SainggikButtonSize.Large,
                colors = SainggikButtonDefaults.primaryColors(
                    containerColor = SainggikTheme.colors.errorContainer,
                    contentColor = SainggikTheme.colors.error,
                ),
                onClick = {
                    onIntent.invoke(SettingIntent.OnResetDataClick)
                },
            )
        }
    }
}

@Composable
private fun SettingMenuItemRow(
    item: SettingMenuItem,
    onIntent: OnSettingIntent,
) {
    when (item) {
        is SettingMenuItem.Navigation -> {
            val badgeText = item.badge?.toLabel()
            SettingNavigationItem(
                icon = item.id.toIcon(),
                title = item.id.toTitle(),
                subtitle = item.id.toSubtitle(value = item.value),
                showChevron = item.showChevron,
                trailingContent = if (badgeText != null) {
                    {
                        StatusBadge(
                            text = badgeText,
                            containerColor = SainggikTheme.colors.surfaceContainer,
                            contentColor = SainggikTheme.colors.onSurfaceVariant,
                        )
                    }
                } else {
                    null
                },
                onClick = {
                    onIntent.invoke(SettingIntent.OnMenuClick(id = item.id))
                },
            )
        }

        is SettingMenuItem.Toggle -> {
            SettingToggleItem(
                icon = item.id.toIcon(),
                title = item.id.toTitle(),
                subtitle = item.id.toSubtitle(value = SettingMenuValue.None),
                checked = item.checked,
                onCheckedChange = { checked ->
                    onIntent.invoke(
                        SettingIntent.OnToggleMenu(
                            id = item.id,
                            checked = checked,
                        ),
                    )
                },
            )
        }
    }
}

@Composable
private fun SettingSectionId.toTitle(): String = when (this) {
    SettingSectionId.CYCLE_AND_CATEGORY -> stringResource(Res.string.title_setting_section_cycle)
    SettingSectionId.PREFERENCES_AND_NOTIFICATIONS -> {
        stringResource(Res.string.title_setting_section_preferences)
    }
    SettingSectionId.DATA_AND_APP -> stringResource(Res.string.title_setting_section_data)
}

private fun SettingMenuId.toIcon(): ImageVector = when (this) {
    SettingMenuId.PAYDAY_CYCLE -> SainggikIcon.Calendar
    SettingMenuId.MANAGE_CATEGORY -> SainggikIcon.Category
    SettingMenuId.DAILY_REMINDER -> SainggikIcon.Alarm
    SettingMenuId.HIDE_BALANCE -> SainggikIcon.VisibilityOff
    SettingMenuId.BACKUP_DATA -> SainggikIcon.CloudDone
    SettingMenuId.ABOUT_APP -> SainggikIcon.Info
}

@Composable
private fun SettingMenuId.toTitle(): String = when (this) {
    SettingMenuId.PAYDAY_CYCLE -> stringResource(Res.string.title_setting_payday_cycle)
    SettingMenuId.MANAGE_CATEGORY -> stringResource(Res.string.title_setting_manage_category)
    SettingMenuId.DAILY_REMINDER -> stringResource(Res.string.title_setting_daily_reminder)
    SettingMenuId.HIDE_BALANCE -> stringResource(Res.string.title_setting_hide_balance)
    SettingMenuId.BACKUP_DATA -> stringResource(Res.string.title_setting_backup)
    SettingMenuId.ABOUT_APP -> stringResource(Res.string.title_setting_about)
}

@Composable
private fun SettingMenuId.toSubtitle(value: SettingMenuValue): String = when (this) {
    SettingMenuId.PAYDAY_CYCLE -> {
        val payday = (value as? SettingMenuValue.PaydayCycle)?.day ?: SettingState.DEFAULT_PAYDAY
        if (payday <= 1) {
            stringResource(Res.string.label_setting_payday_first)
        } else {
            stringResource(
                Res.string.label_setting_payday_range,
                payday,
                payday - 1,
            )
        }
    }

    SettingMenuId.MANAGE_CATEGORY -> stringResource(Res.string.label_setting_category_subtitle)
    SettingMenuId.DAILY_REMINDER -> stringResource(Res.string.label_setting_reminder_subtitle)
    SettingMenuId.HIDE_BALANCE -> stringResource(Res.string.label_setting_hide_balance_subtitle)
    SettingMenuId.BACKUP_DATA -> stringResource(Res.string.label_setting_backup_subtitle)
    SettingMenuId.ABOUT_APP -> {
        val versionName = (value as? SettingMenuValue.AppVersion)?.versionName.orEmpty()
        stringResource(
            Res.string.label_setting_version,
            versionName.ifBlank { "-" },
        )
    }
}

@Composable
private fun SettingMenuBadge.toLabel(): String = when (this) {
    SettingMenuBadge.COMING_SOON -> stringResource(Res.string.label_setting_backup_coming_soon)
}

private fun previewSettingSections(
    payday: Int = 26,
    isDailyReminderEnabled: Boolean = true,
    isBalanceHidden: Boolean = false,
    versionName: String = "0.9.5",
    buildNumber: Long = 2,
): List<SettingMenuSection> = listOf(
    SettingMenuSection(
        id = SettingSectionId.CYCLE_AND_CATEGORY,
        items = listOf(
            SettingMenuItem.Navigation(
                id = SettingMenuId.PAYDAY_CYCLE,
                value = SettingMenuValue.PaydayCycle(day = payday),
            ),
            SettingMenuItem.Navigation(
                id = SettingMenuId.MANAGE_CATEGORY,
            ),
        ),
    ),
    SettingMenuSection(
        id = SettingSectionId.PREFERENCES_AND_NOTIFICATIONS,
        items = listOf(
            SettingMenuItem.Toggle(
                id = SettingMenuId.DAILY_REMINDER,
                checked = isDailyReminderEnabled,
            ),
            SettingMenuItem.Toggle(
                id = SettingMenuId.HIDE_BALANCE,
                checked = isBalanceHidden,
            ),
        ),
    ),
    SettingMenuSection(
        id = SettingSectionId.DATA_AND_APP,
        items = listOf(
            SettingMenuItem.Navigation(
                id = SettingMenuId.BACKUP_DATA,
                badge = SettingMenuBadge.COMING_SOON,
                showChevron = false,
            ),
            SettingMenuItem.Navigation(
                id = SettingMenuId.ABOUT_APP,
                value = SettingMenuValue.AppVersion(
                    versionName = versionName,
                    buildNumber = buildNumber,
                ),
                showChevron = false,
            ),
        ),
    ),
)

@Preview
@Composable
private fun SettingScreenPreview() {
    SainggikTheme {
        SettingScreen(
            state = SettingState(
                sections = previewSettingSections(),
                payday = 26,
                versionName = "0.9.5",
                buildNumber = 2,
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun SettingScreenAlternatePreview() {
    SainggikTheme {
        SettingScreen(
            state = SettingState(
                sections = previewSettingSections(
                    payday = 1,
                    isDailyReminderEnabled = false,
                    isBalanceHidden = true,
                ),
                payday = 1,
                versionName = "0.9.5",
                buildNumber = 2,
            ),
            onIntent = {},
        )
    }
}
