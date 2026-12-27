package id.buaja.sainggik.feature.category

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.buaja.sainggik.core.ui.FeedbackBottomSheet
import id.buaja.sainggik.core.ui.FeedbackBottomSheetType
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.feature.category.component.CategoryDeleteBottomSheet
import id.buaja.sainggik.feature.category.component.CategoryFormBottomSheet
import id.buaja.sainggik.feature.category.contract.CategoryIntent
import id.buaja.sainggik.feature.category.contract.CategorySideEffect
import id.buaja.sainggik.feature.category.contract.CategorySideEffect.ShowErrorBottomSheet.ErrorAction
import id.buaja.sainggik.feature.category.navigation.CategoryDestination
import id.buaja.sainggik.feature.category.navigation.OnCategoryDestination
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.button_understand
import sainggik.shared.generated.resources.desc_category_delete_blocked
import sainggik.shared.generated.resources.desc_category_delete_error
import sainggik.shared.generated.resources.desc_category_save_error
import sainggik.shared.generated.resources.title_category_delete_blocked
import sainggik.shared.generated.resources.title_category_delete_error
import sainggik.shared.generated.resources.title_category_save_error

@Composable
internal fun CategoryRoute(
    onCategoryDestination: OnCategoryDestination,
    modifier: Modifier = Modifier,
    viewModel: CategoryManageViewModel = koinViewModel(),
) {
    val state by viewModel.collectAsState()
    var showFormSheet by remember { mutableStateOf(false) }
    var deleteConfirmCategory by remember { mutableStateOf<CategoryOverview?>(null) }
    var deleteBlockedCategory by remember { mutableStateOf<CategoryOverview?>(null) }
    var errorAction by remember { mutableStateOf<ErrorAction?>(null) }

    LaunchedEffect(viewModel) {
        viewModel.onIntent(CategoryIntent.Init)
    }

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            CategorySideEffect.NavigateBack -> {
                onCategoryDestination.invoke(CategoryDestination.NavigateBack)
            }

            CategorySideEffect.ShowFormBottomSheet -> {
                showFormSheet = true
            }

            CategorySideEffect.DismissFormBottomSheet -> {
                showFormSheet = false
            }

            is CategorySideEffect.ShowDeleteConfirmBottomSheet -> {
                deleteConfirmCategory = sideEffect.category
            }

            CategorySideEffect.DismissDeleteConfirmBottomSheet -> {
                deleteConfirmCategory = null
            }

            is CategorySideEffect.ShowDeleteBlockedBottomSheet -> {
                deleteBlockedCategory = sideEffect.category
            }

            is CategorySideEffect.ShowErrorBottomSheet -> {
                errorAction = sideEffect.action
            }
        }
    }

    CategoryScreen(
        modifier = modifier,
        state = state,
        onIntent = viewModel::onIntent,
    )

    if (showFormSheet) {
        CategoryFormBottomSheet(
            form = state.formState,
            onNameChange = { viewModel.onIntent(CategoryIntent.OnNameChanged(it)) },
            onIconSelect = { viewModel.onIntent(CategoryIntent.OnIconSelected(it)) },
            onSubmitClick = { viewModel.onIntent(CategoryIntent.OnSubmitFormClick) },
            onDismiss = {
                if (!state.formState.isSubmitting) {
                    showFormSheet = false
                }
            },
        )
    }

    deleteConfirmCategory?.let { category ->
        CategoryDeleteBottomSheet(
            category = category,
            isDeleting = state.isDeleting,
            onConfirmDeleteClick = {
                viewModel.onIntent(CategoryIntent.OnConfirmDeleteClick(category.id))
            },
            onDismiss = {
                if (!state.isDeleting) {
                    deleteConfirmCategory = null
                }
            },
        )
    }

    deleteBlockedCategory?.let { category ->
        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Warning,
            title = stringResource(Res.string.title_category_delete_blocked),
            description = stringResource(
                Res.string.desc_category_delete_blocked,
                category.name,
                category.transactionCount,
            ),
            primaryButtonText = stringResource(Res.string.button_understand),
            onPrimaryClick = { deleteBlockedCategory = null },
            onDismiss = { deleteBlockedCategory = null },
        )
    }

    errorAction?.let { action ->
        val title = when (action) {
            ErrorAction.SAVE -> stringResource(Res.string.title_category_save_error)
            ErrorAction.DELETE -> stringResource(Res.string.title_category_delete_error)
        }
        val description = when (action) {
            ErrorAction.SAVE -> stringResource(Res.string.desc_category_save_error)
            ErrorAction.DELETE -> stringResource(Res.string.desc_category_delete_error)
        }

        FeedbackBottomSheet(
            type = FeedbackBottomSheetType.Error,
            title = title,
            description = description,
            primaryButtonText = stringResource(Res.string.button_understand),
            onPrimaryClick = { errorAction = null },
            onDismiss = { errorAction = null },
        )
    }
}
