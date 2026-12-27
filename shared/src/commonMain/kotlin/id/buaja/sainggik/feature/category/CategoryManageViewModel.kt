package id.buaja.sainggik.feature.category

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.ui.categoryIconOptions
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.core.utils.onLoading
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.model.category.CategoryOverview
import id.buaja.sainggik.domain.model.category.CategoryParam
import id.buaja.sainggik.domain.model.category.CategoryUpdateParam
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.usecase.categories.DeleteCategoriesUseCase
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesOverviewUseCase
import id.buaja.sainggik.domain.usecase.categories.SetCategoriesUseCase
import id.buaja.sainggik.domain.usecase.categories.UpdateCategoriesUseCase
import id.buaja.sainggik.feature.category.contract.CategoryIntent
import id.buaja.sainggik.feature.category.contract.CategorySideEffect
import id.buaja.sainggik.feature.category.contract.CategorySideEffect.ShowErrorBottomSheet.ErrorAction
import id.buaja.sainggik.feature.category.contract.CategoryState
import id.buaja.sainggik.feature.category.contract.CategoryState.CategoryContentState
import id.buaja.sainggik.feature.category.contract.CategoryState.FormState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CategoryManageViewModel(
    private val getCategoriesOverviewUseCase: GetCategoriesOverviewUseCase,
    private val setCategoriesUseCase: SetCategoriesUseCase,
    private val updateCategoriesUseCase: UpdateCategoriesUseCase,
    private val deleteCategoriesUseCase: DeleteCategoriesUseCase,
) : BaseViewModel<CategoryState, CategorySideEffect>(
    initialState = CategoryState(),
) {
    private var observeJob: Job? = null

    fun onIntent(intent: CategoryIntent) {
        when (intent) {
            CategoryIntent.Init -> {
                if (observeJob?.isActive != true) {
                    observeCategories()
                }
            }

            CategoryIntent.OnBackClick -> {
                sideEffect { CategorySideEffect.NavigateBack }
            }

            CategoryIntent.OnRetryClick -> {
                observeCategories()
            }

            is CategoryIntent.OnTypeSelected -> {
                updateState {
                    val nextContentState = if (hasLoadedOnce) {
                        resolveContentState(
                            categories = cachedCategories,
                            type = intent.type,
                        )
                    } else {
                        contentState
                    }
                    copy(
                        selectedType = intent.type,
                        contentState = nextContentState,
                    )
                }
            }

            CategoryIntent.OnAddCategoryClick -> {
                openAddForm()
            }

            is CategoryIntent.OnEditCategoryClick -> {
                openEditForm(intent.category)
            }

            is CategoryIntent.OnDeleteCategoryClick -> {
                handleDeleteClick(intent.category)
            }

            is CategoryIntent.OnNameChanged -> {
                updateFormName(intent.name)
            }

            is CategoryIntent.OnIconSelected -> {
                updateFormIcon(intent.resourceName)
            }

            CategoryIntent.OnSubmitFormClick -> {
                submitForm()
            }

            is CategoryIntent.OnConfirmDeleteClick -> {
                confirmDelete(intent.categoryId)
            }
        }
    }

    private fun observeCategories() {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            getCategoriesOverviewUseCase.invoke()
                .collectLatest { result ->
                    result
                        .onLoading {
                            updateState {
                                if (!hasLoadedOnce) {
                                    copy(contentState = CategoryContentState.Loading)
                                } else {
                                    this
                                }
                            }
                        }
                        .onSuccess { categories ->
                            updateState {
                                copy(
                                    cachedCategories = categories,
                                    hasLoadedOnce = true,
                                    contentState = resolveContentState(
                                        categories = categories,
                                        type = selectedType,
                                    ),
                                )
                            }
                        }
                        .onError { throwable ->
                            updateState {
                                if (!hasLoadedOnce) {
                                    copy(
                                        contentState = CategoryContentState.Error(
                                            message = throwable.message ?: "",
                                        ),
                                    )
                                } else {
                                    this
                                }
                            }
                        }
                }
        }
    }

    private fun resolveContentState(
        categories: List<CategoryOverview>,
        type: TypeCategory,
    ): CategoryContentState {
        val filtered = categories.filter { it.type == type }
        return if (filtered.isEmpty()) {
            CategoryContentState.Empty
        } else {
            CategoryContentState.Content(categories = filtered)
        }
    }

    private fun openAddForm() = intent {
        val defaultIcon = when (state.selectedType) {
            TypeCategory.EXPENSE -> DEFAULT_EXPENSE_ICON
            TypeCategory.INCOME -> DEFAULT_INCOME_ICON
        }
        reduce {
            state.copy(
                formState = FormState(
                    editingCategory = null,
                    name = "",
                    selectedIconResourceName = defaultIcon,
                    showNameError = false,
                    isSubmitting = false,
                ),
            )
        }
        postSideEffect(CategorySideEffect.ShowFormBottomSheet)
    }

    private fun openEditForm(category: CategoryOverview) = intent {
        val validIconNames = categoryIconOptions.map { it.resourceName }.toSet()
        val initialIcon = category.iconResourceName
            ?.takeIf { it in validIconNames }
            ?: defaultIconFor(category)

        reduce {
            state.copy(
                formState = FormState(
                    editingCategory = category,
                    name = category.name,
                    selectedIconResourceName = initialIcon,
                    showNameError = false,
                    isSubmitting = false,
                ),
            )
        }
        postSideEffect(CategorySideEffect.ShowFormBottomSheet)
    }

    private fun handleDeleteClick(category: CategoryOverview) {
        sideEffect {
            if (category.transactionCount > 0L) {
                CategorySideEffect.ShowDeleteBlockedBottomSheet(category = category)
            } else {
                CategorySideEffect.ShowDeleteConfirmBottomSheet(category = category)
            }
        }
    }

    private fun updateFormName(name: String) {
        updateState {
            copy(
                formState = formState.copy(
                    name = name,
                    showNameError = false,
                ),
            )
        }
    }

    private fun updateFormIcon(resourceName: String) {
        updateState {
            copy(
                formState = formState.copy(
                    selectedIconResourceName = resourceName,
                ),
            )
        }
    }

    private fun submitForm() = intent {
        val currentForm = state.formState
        if (currentForm.isSubmitting) return@intent

        val trimmedName = currentForm.name.trim()
        if (trimmedName.isEmpty()) {
            reduce {
                state.copy(
                    formState = currentForm.copy(showNameError = true),
                )
            }
            return@intent
        }

        reduce {
            state.copy(
                formState = currentForm.copy(
                    name = trimmedName,
                    showNameError = false,
                    isSubmitting = true,
                ),
            )
        }

        val editingCategory = currentForm.editingCategory
        val result = if (editingCategory == null) {
            setCategoriesUseCase.invoke(
                param = CategoryParam(
                    name = trimmedName,
                    typeCategory = state.selectedType,
                    iconResourceName = currentForm.selectedIconResourceName,
                ),
            )
        } else {
            updateCategoriesUseCase.invoke(
                param = CategoryUpdateParam(
                    id = editingCategory.id,
                    name = trimmedName,
                    typeCategory = editingCategory.type,
                    iconResourceName = currentForm.selectedIconResourceName,
                ),
            )
        }

        result
            .onSuccess {
                reduce {
                    state.copy(formState = FormState())
                }
                postSideEffect(CategorySideEffect.DismissFormBottomSheet)
            }
            .onError {
                reduce {
                    state.copy(
                        formState = state.formState.copy(isSubmitting = false),
                    )
                }
                postSideEffect(CategorySideEffect.DismissFormBottomSheet)
                postSideEffect(
                    CategorySideEffect.ShowErrorBottomSheet(
                        action = ErrorAction.SAVE,
                    ),
                )
            }
    }

    private fun confirmDelete(categoryId: Long) = intent {
        if (state.isDeleting) return@intent

        reduce {
            state.copy(isDeleting = true)
        }

        deleteCategoriesUseCase.invoke(id = categoryId)
            .onSuccess {
                reduce {
                    state.copy(isDeleting = false)
                }
                postSideEffect(CategorySideEffect.DismissDeleteConfirmBottomSheet)
            }
            .onError {
                reduce {
                    state.copy(isDeleting = false)
                }
                postSideEffect(CategorySideEffect.DismissDeleteConfirmBottomSheet)
                postSideEffect(
                    CategorySideEffect.ShowErrorBottomSheet(
                        action = ErrorAction.DELETE,
                    ),
                )
            }
    }

    private fun defaultIconFor(category: CategoryOverview): String {
        val normalized = category.name.lowercase()
        return when {
            normalized.contains("makan") || normalized.contains("minum") -> "ic_food"
            normalized.contains("kopi") || normalized.contains("kafe") || normalized.contains("jajan") -> "ic_cafe"
            normalized.contains("transport") -> "ic_transport"
            normalized.contains("belanja") -> "ic_shopping"
            normalized.contains("tagihan") -> "ic_bills"
            normalized.contains("hiburan") -> "ic_entertainment"
            normalized.contains("sehat") || normalized.contains("obat") -> "ic_health"
            normalized.contains("sekolah") || normalized.contains("didik") || normalized.contains("kursus") -> "ic_education"
            normalized.contains("olahraga") || normalized.contains("gym") -> "ic_fitness"
            normalized.contains("langganan") -> "ic_subscription"
            normalized.contains("donasi") || normalized.contains("amal") || normalized.contains("zakat") -> "ic_charity"
            normalized.contains("gaji") || category.type == TypeCategory.INCOME -> DEFAULT_INCOME_ICON
            else -> DEFAULT_EXPENSE_ICON
        }
    }

    private companion object {
        const val DEFAULT_EXPENSE_ICON = "ic_food"
        const val DEFAULT_INCOME_ICON = "ic_salary"
    }
}
