package id.buaja.sainggik.feature.activity.manage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikSegmentedToggle
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.SouthWest
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.ui.AmountInputCard
import id.buaja.sainggik.core.ui.AmountInputCardDefaults
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.manage.component.ActivityBottomBar
import id.buaja.sainggik.feature.activity.manage.component.ActivityTopBar
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageState
import id.buaja.sainggik.feature.activity.manage.contract.OnActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.section.ActivityCategorySection
import id.buaja.sainggik.feature.activity.manage.section.ActivityDetailsSection
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_expenses
import sainggik.shared.generated.resources.label_income
import sainggik.shared.generated.resources.label_income_amount
import sainggik.shared.generated.resources.label_money_in
import sainggik.shared.generated.resources.label_transaction_amount

private val TransactionTypes = listOf(
    TypeCategory.EXPENSE,
    TypeCategory.INCOME,
)

@Composable
internal fun ActivityManageScreen(
    state: ActivityManageState,
    onIntent: OnActivityManageIntent,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.background,
        topBar = {
            ActivityTopBar(
                state = state,
                onIntent = onIntent,
            )
        },
        bottomBar = {
            ActivityBottomBar(
                state = state,
                onIntent = onIntent,
            )
        },
    ) { innerPadding ->
        ActivityManageContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
                .verticalScroll(state = rememberScrollState())
                .padding(
                    horizontal = SainggikTheme.spacing.pageMargin,
                    vertical = SainggikTheme.spacing.gutterSm,
                ),
            state = state,
            onIntent = onIntent,
        )
    }
}

@Composable
private fun ActivityManageContent(
    state: ActivityManageState,
    onIntent: OnActivityManageIntent,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        SainggikSegmentedToggle(
            items = TransactionTypes,
            selectedItem = state.selectedType,
            onItemSelected = { type ->
                onIntent.invoke(ActivityManageIntent.OnTypeSelected(type = type))
            },
            itemLabel = { type ->
                when (type) {
                    TypeCategory.EXPENSE -> stringResource(Res.string.label_expenses)
                    TypeCategory.INCOME -> stringResource(Res.string.label_income)
                }
            },
        )

        AmountInputCard(
            label = if (state.isIncome) {
                stringResource(Res.string.label_income_amount)
            } else {
                stringResource(Res.string.label_transaction_amount)
            },
            amountInput = state.amountInput,
            onAmountChanged = { value ->
                onIntent.invoke(ActivityManageIntent.OnAmountChanged(value = value))
            },
            presets = state.amountPresets,
            onPresetClick = { delta ->
                onIntent.invoke(ActivityManageIntent.OnAmountPresetAdded(delta = delta))
            },
            badgeText = if (state.isIncome) {
                stringResource(Res.string.label_money_in)
            } else {
                null
            },
            badgeLeadingIcon = if (state.isIncome) {
                SainggikIcon.SouthWest
            } else {
                null
            },
            colors = if (state.isIncome) {
                AmountInputCardDefaults.incomeColors()
            } else {
                AmountInputCardDefaults.defaultColors()
            },
        )

        ActivityCategorySection(
            selectedType = state.selectedType,
            categories = state.filteredCategories,
            selectedCategoryId = state.selectedCategoryId,
            onCategorySelected = { categoryId ->
                onIntent.invoke(ActivityManageIntent.OnCategorySelected(categoryId = categoryId))
            },
            onAddCategoryClick = {
                onIntent.invoke(ActivityManageIntent.OnAddCategoryClick)
            },
        )

        ActivityDetailsSection(
            selectedType = state.selectedType,
            dateLabel = state.dateLabel,
            note = state.note,
            onDateClick = {
                onIntent.invoke(ActivityManageIntent.OnDateClick)
            },
            onNoteChanged = { value ->
                onIntent.invoke(ActivityManageIntent.OnNoteChanged(value = value))
            },
        )
    }
}

@Preview(name = "Catat Transaksi - Pengeluaran")
@Composable
private fun ActivityManageScreenExpensePreview() {
    SainggikTheme {
        ActivityManageScreen(
            state = sampleActivityManageState(
                selectedType = TypeCategory.EXPENSE,
                selectedCategoryId = 1L,
                amountInput = "45000",
                note = "Makan siang nasi padang",
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Catat Transaksi - Pemasukan")
@Composable
private fun ActivityManageScreenIncomePreview() {
    SainggikTheme {
        ActivityManageScreen(
            state = sampleActivityManageState(
                selectedType = TypeCategory.INCOME,
                selectedCategoryId = 6L,
                amountInput = "8500000",
                note = "Gaji bulan Desember",
            ),
            onIntent = {},
        )
    }
}

@Preview(name = "Ubah Transaksi")
@Composable
private fun ActivityManageScreenEditPreview() {
    SainggikTheme {
        ActivityManageScreen(
            state = sampleActivityManageState(
                transactionId = 12L,
                selectedType = TypeCategory.EXPENSE,
                selectedCategoryId = 2L,
                amountInput = "24500",
                note = "GoRide ke Stasiun",
            ),
            onIntent = {},
        )
    }
}

private fun sampleActivityManageState(
    transactionId: Long? = null,
    selectedType: TypeCategory = TypeCategory.EXPENSE,
    selectedCategoryId: Long = 1L,
    amountInput: String = "45000",
    note: String = "",
): ActivityManageState = ActivityManageState(
    transactionId = transactionId,
    selectedType = selectedType,
    categories = listOf(
        ActivityManageState.Category(
            id = 1L,
            name = "Makanan & Minuman",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_food",
        ),
        ActivityManageState.Category(
            id = 2L,
            name = "Transportasi",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_transport",
        ),
        ActivityManageState.Category(
            id = 3L,
            name = "Belanja",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_shopping",
        ),
        ActivityManageState.Category(
            id = 4L,
            name = "Tagihan",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_bills",
        ),
        ActivityManageState.Category(
            id = 5L,
            name = "Hiburan",
            type = TypeCategory.EXPENSE,
            iconResourceName = "ic_entertainment",
        ),
        ActivityManageState.Category(
            id = 6L,
            name = "Gaji",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_salary",
        ),
        ActivityManageState.Category(
            id = 7L,
            name = "Bonus",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_bonus",
        ),
        ActivityManageState.Category(
            id = 8L,
            name = "Investasi",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_investment",
        ),
        ActivityManageState.Category(
            id = 9L,
            name = "Hadiah",
            type = TypeCategory.INCOME,
            iconResourceName = "ic_gift",
        ),
    ),
    selectedCategoryId = selectedCategoryId,
    amountInput = amountInput,
    dateRaw = "2026-12-18",
    dateLabel = "18 Des 2026",
    note = note,
)
