package id.buaja.sainggik.feature.activity.manage.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.components.SainggikSelectableTextField
import id.buaja.sainggik.core.designsystem.components.SainggikTextField
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikTextFieldSize
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CalendarToday
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.domain.model.category.TypeCategory
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_income_date
import sainggik.shared.generated.resources.label_note_optional
import sainggik.shared.generated.resources.label_transaction_date
import sainggik.shared.generated.resources.placeholder_income_note
import sainggik.shared.generated.resources.placeholder_transaction_note
import sainggik.shared.generated.resources.title_select_date

@Composable
internal fun ActivityDetailsSection(
    selectedType: TypeCategory,
    dateLabel: String,
    note: String,
    onDateClick: () -> Unit,
    onNoteChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isIncome = selectedType == TypeCategory.INCOME
    val fieldColors = SainggikTextFieldDefaults.colors(
        containerColor = SainggikTheme.colors.surfaceContainerLow,
        labelColor = SainggikTheme.colors.onSurfaceVariant,
        iconColor = SainggikTheme.colors.primary,
    )

    SainggikCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            all = SainggikTheme.spacing.gutterLg,
        ),
    ) {
        SainggikSelectableTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = dateLabel,
            label = if (isIncome) {
                stringResource(Res.string.label_income_date)
            } else {
                stringResource(Res.string.label_transaction_date)
            },
            placeholder = stringResource(Res.string.title_select_date),
            trailingIcon = SainggikIcon.CalendarToday,
            onTrailingIconClick = onDateClick,
            shape = SainggikTheme.shapes.full,
            labelStyle = SainggikTheme.typography.labelMedium,
            trailingIconSize = 18.dp,
            colors = fieldColors,
            size = SainggikTextFieldSize.Small,
        )

        Spacer(
            modifier = Modifier
                .height(SainggikTheme.spacing.gutterMd),
        )

        SainggikTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = note,
            onValueChange = onNoteChanged,
            label = stringResource(Res.string.label_note_optional),
            placeholder = if (isIncome) {
                stringResource(Res.string.placeholder_income_note)
            } else {
                stringResource(Res.string.placeholder_transaction_note)
            },
            size = SainggikTextFieldSize.Small,
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done,
            ),
            shape = SainggikTheme.shapes.full,
            labelStyle = SainggikTheme.typography.labelMedium,
            colors = fieldColors,
        )
    }
}

@Preview
@Composable
private fun ActivityDetailsSectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            ActivityDetailsSection(
                selectedType = TypeCategory.EXPENSE,
                dateLabel = "18 Des 2026",
                note = "Makan siang nasi padang",
                onDateClick = {},
                onNoteChanged = {},
            )

            ActivityDetailsSection(
                selectedType = TypeCategory.INCOME,
                dateLabel = "18 Des 2026",
                note = "Gaji bulan Desember",
                onDateClick = {},
                onNoteChanged = {},
            )
        }
    }
}
