package id.buaja.sainggik.feature.category.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikModalBottomSheet
import id.buaja.sainggik.core.designsystem.components.SainggikTextField
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldDefaults
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import id.buaja.sainggik.core.ui.BottomSheetHeader
import id.buaja.sainggik.core.ui.CategoryIconOption
import id.buaja.sainggik.core.ui.categoryIconOptions
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.category.contract.CategoryState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_category_save
import sainggik.shared.generated.resources.button_category_save_changes
import sainggik.shared.generated.resources.error_category_name_empty
import sainggik.shared.generated.resources.label_category_name
import sainggik.shared.generated.resources.label_category_pick_icon
import sainggik.shared.generated.resources.placeholder_category_name
import sainggik.shared.generated.resources.title_category_add
import sainggik.shared.generated.resources.title_category_edit

private const val ICON_GRID_COLUMNS = 4

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CategoryFormBottomSheet(
    form: CategoryState.FormState,
    onNameChange: (String) -> Unit,
    onIconSelect: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SainggikModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentPadding = PaddingValues(all = SainggikTheme.spacing.section),
        content = {
            CategoryFormBottomSheetContent(
                form = form,
                onNameChange = onNameChange,
                onIconSelect = onIconSelect,
                onSubmitClick = onSubmitClick,
                onDismiss = onDismiss,
            )
        },
    )
}

@Composable
private fun CategoryFormBottomSheetContent(
    form: CategoryState.FormState,
    onNameChange: (String) -> Unit,
    onIconSelect: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val title = if (form.isEditMode) {
        stringResource(Res.string.title_category_edit)
    } else {
        stringResource(Res.string.title_category_add)
    }
    val submitText = if (form.isEditMode) {
        stringResource(Res.string.button_category_save_changes)
    } else {
        stringResource(Res.string.button_category_save)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
    ) {
        BottomSheetHeader(
            title = title,
            onCloseClick = onDismiss,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        SainggikTextField(
            modifier = Modifier.fillMaxWidth(),
            value = form.name,
            onValueChange = onNameChange,
            label = stringResource(Res.string.label_category_name),
            placeholder = stringResource(Res.string.placeholder_category_name),
            enabled = !form.isSubmitting,
            singleLine = true,
            shape = SainggikTheme.shapes.full,
            isError = form.showNameError,
            supportingText = if (form.showNameError) {
                stringResource(Res.string.error_category_name_empty)
            } else {
                null
            },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = { onSubmitClick() },
            ),
            colors = SainggikTextFieldDefaults.colors(
                containerColor = SainggikTheme.colors.surfaceContainerLow,
                borderColor = SainggikTheme.colors.outlineVariant,
            ),
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterLg))

        Text(
            text = stringResource(Res.string.label_category_pick_icon),
            style = SainggikTheme.typography.labelLarge,
            color = SainggikTheme.colors.onSurface,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterSm))

        CategoryIconGrid(
            options = categoryIconOptions,
            selectedResourceName = form.selectedIconResourceName,
            enabled = !form.isSubmitting,
            onIconSelect = onIconSelect,
        )

        Spacer(modifier = Modifier.height(SainggikTheme.spacing.gutterXl))

        SainggikButton(
            modifier = Modifier.fillMaxWidth(),
            text = submitText,
            size = SainggikButtonSize.Large,
            enable = !form.isSubmitting,
            onClick = onSubmitClick,
        )
    }
}

@Composable
private fun CategoryIconGrid(
    options: List<CategoryIconOption>,
    selectedResourceName: String,
    enabled: Boolean,
    onIconSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val rows = options.chunked(size = ICON_GRID_COLUMNS)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
    ) {
        rows.forEach { rowOptions ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SainggikTheme.spacing.gutterSm),
            ) {
                rowOptions.forEach { option ->
                    CategoryIconGridItem(
                        modifier = Modifier.weight(1f),
                        option = option,
                        isSelected = option.resourceName == selectedResourceName,
                        enabled = enabled,
                        onClick = { onIconSelect(option.resourceName) },
                    )
                }

                repeat(ICON_GRID_COLUMNS - rowOptions.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun CategoryIconGridItem(
    option: CategoryIconOption,
    isSelected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val containerColor by animateColorAsState(
        targetValue = if (isSelected) {
            SainggikTheme.colors.primary
        } else {
            SainggikTheme.colors.surfaceContainerLow
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "categoryIconContainerColor",
    )
    val iconTint by animateColorAsState(
        targetValue = if (isSelected) {
            SainggikTheme.colors.onPrimary
        } else {
            SainggikTheme.colors.onSurface
        },
        animationSpec = SainggikTheme.motion.stateChange.tween(),
        label = "categoryIconTint",
    )

    Box(
        modifier = modifier
            .height(50.dp)
            .clip(shape = SainggikTheme.shapes.large)
            .background(
                color = containerColor,
                shape = SainggikTheme.shapes.large,
            )
            .semantics {
                selected = isSelected
            }
            .rippleClickable(
                enabled = enabled,
                onClick = onClick,
                role = Role.RadioButton,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            modifier = Modifier.size(22.dp),
            imageVector = option.icon,
            contentDescription = null,
            tint = iconTint,
        )
    }
}

@Preview
@Composable
private fun CategoryFormBottomSheetAddPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            CategoryFormBottomSheetContent(
                form = CategoryState.FormState(
                    name = "",
                    selectedIconResourceName = "ic_food",
                ),
                onNameChange = {},
                onIconSelect = {},
                onSubmitClick = {},
                onDismiss = {},
            )
        }
    }
}

@Preview
@Composable
private fun CategoryFormBottomSheetEditPreview() {
    SainggikTheme {
        Box(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLowest)
                .padding(all = SainggikTheme.spacing.pageMargin),
        ) {
            CategoryFormBottomSheetContent(
                form = CategoryState.FormState(
                    editingCategory = CategoryOverview(
                        id = 9L,
                        name = "Kopi & Jajan",
                        type = TypeCategory.EXPENSE,
                        iconResourceName = "ic_cafe",
                        transactionCount = 0L,
                        isDefault = false,
                    ),
                    name = "Kopi & Jajan",
                    selectedIconResourceName = "ic_cafe",
                ),
                onNameChange = {},
                onIconSelect = {},
                onSubmitClick = {},
                onDismiss = {},
            )
        }
    }
}
