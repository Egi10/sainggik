package id.buaja.sainggik.feature.activity.manage.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikDestructiveButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.BottomActionBar
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageState
import id.buaja.sainggik.feature.activity.manage.contract.OnActivityManageIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_delete
import sainggik.shared.generated.resources.button_save_changes
import sainggik.shared.generated.resources.button_save_income
import sainggik.shared.generated.resources.button_save_transaction

@Composable
internal fun ActivityBottomBar(
    state: ActivityManageState,
    onIntent: OnActivityManageIntent,
    modifier: Modifier = Modifier,
) {
    val submitButtonText = when {
        state.isEditMode -> stringResource(Res.string.button_save_changes)
        state.isIncome -> stringResource(Res.string.button_save_income)
        else -> stringResource(Res.string.button_save_transaction)
    }

    BottomActionBar(
        modifier = modifier,
        buttonText = submitButtonText,
        enabled = state.isSubmitEnabled,
        leadingAction = if (state.isEditMode) {
            {
                SainggikDestructiveButton(
                    text = stringResource(Res.string.button_delete),
                    leadingIcon = SainggikIcon.Delete,
                    enabled = !state.isSubmitting,
                    size = SainggikButtonSize.Large,
                    colors = SainggikButtonDefaults.destructiveColors(
                        containerColor = SainggikTheme.colors.errorContainer,
                        contentColor = SainggikTheme.colors.error,
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 20.dp,
                        vertical = 12.dp,
                    ),
                    onClick = {
                        onIntent.invoke(ActivityManageIntent.OnDeleteClick)
                    },
                )
            }
        } else {
            null
        },
        onClick = {
            onIntent.invoke(ActivityManageIntent.OnSubmitClick)
        },
    )
}

@Preview(name = "ActivityBottomBar - Catat Transaksi")
@Composable
private fun ActivityBottomBarExpensePreview() {
    SainggikTheme {
        ActivityBottomBar(
            state = ActivityManageState(
                selectedType = TypeCategory.EXPENSE,
                categories = listOf(
                    ActivityManageState.Category(
                        id = 1L,
                        name = "Makanan & Minuman",
                        type = TypeCategory.EXPENSE,
                    ),
                ),
                selectedCategoryId = 1L,
                amountInput = "45000",
                dateRaw = "2026-12-18",
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityBottomBar - Catat Pemasukan")
@Composable
private fun ActivityBottomBarIncomePreview() {
    SainggikTheme {
        ActivityBottomBar(
            state = ActivityManageState(
                selectedType = TypeCategory.INCOME,
                categories = listOf(
                    ActivityManageState.Category(
                        id = 6L,
                        name = "Gaji",
                        type = TypeCategory.INCOME,
                    ),
                ),
                selectedCategoryId = 6L,
                amountInput = "8500000",
                dateRaw = "2026-12-18",
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityBottomBar - Ubah Transaksi")
@Composable
private fun ActivityBottomBarEditPreview() {
    SainggikTheme {
        ActivityBottomBar(
            state = ActivityManageState(
                transactionId = 12L,
                selectedType = TypeCategory.EXPENSE,
                categories = listOf(
                    ActivityManageState.Category(
                        id = 1L,
                        name = "Makanan & Minuman",
                        type = TypeCategory.EXPENSE,
                    ),
                ),
                selectedCategoryId = 1L,
                amountInput = "45000",
                dateRaw = "2026-12-18",
            ),
            onIntent = {},
        )
    }
}
