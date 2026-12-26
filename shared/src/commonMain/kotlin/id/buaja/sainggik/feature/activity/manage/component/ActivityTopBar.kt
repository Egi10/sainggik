package id.buaja.sainggik.feature.activity.manage.component

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikTopBar
import id.buaja.sainggik.core.designsystem.components.SainggikTopBarMode
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageState
import id.buaja.sainggik.feature.activity.manage.contract.OnActivityManageIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_close
import sainggik.shared.generated.resources.title_edit_income
import sainggik.shared.generated.resources.title_edit_transaction
import sainggik.shared.generated.resources.title_record_income
import sainggik.shared.generated.resources.title_record_transaction

@Composable
internal fun ActivityTopBar(
    state: ActivityManageState,
    onIntent: OnActivityManageIntent,
    modifier: Modifier = Modifier,
) {
    val title = when {
        state.isEditMode && state.isIncome -> stringResource(Res.string.title_edit_income)
        state.isEditMode -> stringResource(Res.string.title_edit_transaction)
        state.isIncome -> stringResource(Res.string.title_record_income)
        else -> stringResource(Res.string.title_record_transaction)
    }

    SainggikTopBar(
        modifier = modifier
            .statusBarsPadding(),
        title = title,
        mode = SainggikTopBarMode.CLOSE,
        navigationContentDescription = stringResource(Res.string.label_close),
        onNavigationClick = {
            onIntent.invoke(ActivityManageIntent.OnBackClick)
        },
    )
}

@Preview(name = "ActivityTopBar - Catat Transaksi")
@Composable
private fun ActivityTopBarExpensePreview() {
    SainggikTheme {
        ActivityTopBar(
            state = ActivityManageState(
                selectedType = TypeCategory.EXPENSE,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityTopBar - Catat Pemasukan")
@Composable
private fun ActivityTopBarIncomePreview() {
    SainggikTheme {
        ActivityTopBar(
            state = ActivityManageState(
                selectedType = TypeCategory.INCOME,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityTopBar - Ubah Transaksi")
@Composable
private fun ActivityTopBarEditExpensePreview() {
    SainggikTheme {
        ActivityTopBar(
            state = ActivityManageState(
                transactionId = 1L,
                selectedType = TypeCategory.EXPENSE,
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "ActivityTopBar - Ubah Pemasukan")
@Composable
private fun ActivityTopBarEditIncomePreview() {
    SainggikTheme {
        ActivityTopBar(
            state = ActivityManageState(
                transactionId = 1L,
                selectedType = TypeCategory.INCOME,
            ),
            onIntent = {},
        )
    }
}
