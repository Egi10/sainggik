package id.buaja.sainggik.feature.activity.detail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.buaja.sainggik.core.designsystem.components.SainggikButton
import id.buaja.sainggik.core.designsystem.components.SainggikButtonDefaults
import id.buaja.sainggik.core.designsystem.components.SainggikButtonSize
import id.buaja.sainggik.core.designsystem.components.SainggikDestructiveButton
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Delete
import id.buaja.sainggik.core.designsystem.icon.collection.Edit
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.contract.OnActivityDetailIntent
import org.jetbrains.compose.resources.stringResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_delete
import sainggik.shared.generated.resources.title_edit_income
import sainggik.shared.generated.resources.title_edit_transaction

@Composable
internal fun ActivityDetailBottomBar(
    isIncome: Boolean,
    isDeleting: Boolean,
    onIntent: OnActivityDetailIntent,
    modifier: Modifier = Modifier,
) {
    val editButtonText = if (isIncome) {
        stringResource(Res.string.title_edit_income)
    } else {
        stringResource(Res.string.title_edit_transaction)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = SainggikTheme.colors.background)
            .navigationBarsPadding()
            .padding(
                horizontal = SainggikTheme.spacing.pageMargin,
                vertical = SainggikTheme.spacing.gutterMd,
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterMd,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SainggikDestructiveButton(
            modifier = Modifier
                .weight(1f),
            text = stringResource(Res.string.button_delete),
            leadingIcon = SainggikIcon.Delete,
            enabled = !isDeleting,
            size = SainggikButtonSize.Large,
            colors = SainggikButtonDefaults.destructiveColors(
                containerColor = SainggikTheme.colors.errorContainer,
                contentColor = SainggikTheme.colors.error,
            ),
            onClick = {
                onIntent.invoke(ActivityDetailIntent.OnDeleteClick)
            },
        )

        SainggikButton(
            modifier = Modifier
                .weight(1f),
            text = editButtonText,
            leadingIcon = SainggikIcon.Edit,
            enable = !isDeleting,
            size = SainggikButtonSize.Large,
            onClick = {
                onIntent.invoke(ActivityDetailIntent.OnEditClick)
            },
        )
    }
}

@Preview(name = "ActivityDetailBottomBar")
@Composable
private fun ActivityDetailBottomBarPreview() {
    SainggikTheme {
        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.background),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterMd,
            ),
        ) {
            ActivityDetailBottomBar(
                isIncome = false,
                isDeleting = false,
                onIntent = {},
            )

            ActivityDetailBottomBar(
                isIncome = true,
                isDeleting = false,
                onIntent = {},
            )
        }
    }
}
