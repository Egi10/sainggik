package id.buaja.sainggik.feature.activity.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.core.ui.rememberShareText
import id.buaja.sainggik.feature.activity.detail.component.ActivityDetailDeleteBottomSheet
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailSideEffect
import id.buaja.sainggik.feature.activity.navigation.ActivityDetailDestination
import id.buaja.sainggik.feature.activity.navigation.OnActivityDetailDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_understand
import sainggik.shared.generated.resources.desc_error_delete_transaction
import sainggik.shared.generated.resources.title_error_delete_transaction

@Composable
internal fun ActivityDetailRoute(
    transactionId: Long,
    onActivityDetailDestination: OnActivityDetailDestination,
    modifier: Modifier = Modifier,
    viewModel: ActivityDetailViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    val shareText = rememberShareText()
    var deleteConfirmationSheet by remember {
        mutableStateOf<ActivityDetailSideEffect.ShowDeleteConfirmationBottomSheet?>(null)
    }
    var showDeleteErrorSheet by remember { mutableStateOf(false) }

    LaunchedEffect(transactionId) {
        viewModel.onIntent(
            intent = ActivityDetailIntent.Init(transactionId = transactionId),
        )
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            ActivityDetailSideEffect.NavigateBack -> {
                onActivityDetailDestination.invoke(ActivityDetailDestination.NavigateBack)
            }

            is ActivityDetailSideEffect.NavigateToEditTransaction -> {
                onActivityDetailDestination.invoke(
                    ActivityDetailDestination.NavigateToEditTransaction(
                        transactionId = sideEffect.transactionId,
                    ),
                )
            }

            is ActivityDetailSideEffect.ShareTransaction -> {
                shareText(sideEffect.shareText)
            }

            is ActivityDetailSideEffect.ShowDeleteConfirmationBottomSheet -> {
                deleteConfirmationSheet = sideEffect
            }

            ActivityDetailSideEffect.ShowDeleteErrorBottomSheet -> {
                showDeleteErrorSheet = true
            }
        }
    }

    ActivityDetailScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    deleteConfirmationSheet?.let { deleteInfo ->
        ActivityDetailDeleteBottomSheet(
            amountFormatted = deleteInfo.amountFormatted,
            title = deleteInfo.title,
            onConfirmDelete = {
                deleteConfirmationSheet = null
                viewModel.onIntent(intent = ActivityDetailIntent.OnConfirmDelete)
            },
            onDismiss = {
                deleteConfirmationSheet = null
            },
        )
    }

    if (showDeleteErrorSheet) {
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            title = stringResource(Res.string.title_error_delete_transaction),
            description = stringResource(Res.string.desc_error_delete_transaction),
            primaryButtonText = stringResource(Res.string.button_understand),
            onPrimaryClick = {
                showDeleteErrorSheet = false
            },
            onDismiss = {
                showDeleteErrorSheet = false
            },
        )
    }
}
