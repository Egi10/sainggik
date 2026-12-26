package id.buaja.sainggik.feature.activity.detail.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.components.SainggikCard
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.label_category
import sainggik.shared.generated.resources.label_income_date
import sainggik.shared.generated.resources.label_note
import sainggik.shared.generated.resources.label_source_pocket
import sainggik.shared.generated.resources.label_transaction_date
import sainggik.shared.generated.resources.label_transaction_details

@Composable
internal fun ActivityDetailInfoSection(
    state: ActivityDetailState.UiState.Loaded,
    modifier: Modifier = Modifier,
) {
    val dateRowLabel = if (state.isIncome) {
        stringResource(Res.string.label_income_date)
    } else {
        stringResource(Res.string.label_transaction_date)
    }

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Text(
            text = stringResource(Res.string.label_transaction_details),
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        SainggikCard(
            modifier = Modifier
                .fillMaxWidth(),
            shape = SainggikTheme.shapes.extraLarge,
            contentPadding = PaddingValues(0.dp),
        ) {
            DetailInfoRow(
                label = stringResource(Res.string.label_category),
                value = state.categoryName,
            )

            state.sourcePocketName?.takeIf { it.isNotBlank() }?.let { pocketName ->
                HorizontalDivider(
                    color = SainggikTheme.colors.outlineVariant,
                )
                DetailInfoRow(
                    label = stringResource(Res.string.label_source_pocket),
                    value = pocketName,
                )
            }

            HorizontalDivider(
                color = SainggikTheme.colors.outlineVariant,
            )

            DetailInfoRow(
                label = dateRowLabel,
                value = state.transactionDateLabel,
            )

            if (state.note.isNotBlank()) {
                HorizontalDivider(
                    color = SainggikTheme.colors.outlineVariant,
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = SainggikTheme.spacing.gutterLg,
                            vertical = SainggikTheme.spacing.gutterMd,
                        ),
                ) {
                    Text(
                        text = stringResource(Res.string.label_note),
                        style = SainggikTheme.typography.bodyMedium,
                        color = SainggikTheme.colors.onSurfaceVariant,
                    )

                    Spacer(
                        modifier = Modifier
                            .height(SainggikTheme.spacing.gutterXs + 2.dp),
                    )

                    Text(
                        text = state.note,
                        style = SainggikTheme.typography.bodyMedium,
                        color = SainggikTheme.colors.onSurface,
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailInfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = SainggikTheme.spacing.gutterLg,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onSurfaceVariant,
        )

        Text(
            modifier = Modifier
                .weight(1f),
            text = value,
            style = SainggikTheme.typography.titleSmall,
            color = SainggikTheme.colors.onSurface,
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview(name = "ActivityDetailInfoSection")
@Composable
private fun ActivityDetailInfoSectionPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            ActivityDetailInfoSection(
                state = ActivityDetailState.UiState.Loaded(
                    id = 1L,
                    type = TypeCategory.EXPENSE,
                    amount = 28_000.0,
                    title = "Kopi Kenangan",
                    dateTimeLabel = "18 Des 2026 · 09:42",
                    categoryName = "Makanan & Minuman",
                    categoryIconResourceName = "ic_food",
                    sourcePocketName = "Kantong Utama",
                    transactionDateLabel = "18 Des 2026",
                    note = "Kopi Susu Gula Aren (QRIS) — cabang Stasiun Sudirman",
                ),
            )
        }
    }
}
