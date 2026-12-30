package id.buaja.sainggik.feature.activity.manage

import androidx.lifecycle.viewModelScope
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionsParam
import id.buaja.sainggik.domain.model.transactions.TransactionsUpdateParam
import id.buaja.sainggik.domain.usecase.categories.GetCategoriesUseCase
import id.buaja.sainggik.domain.usecase.transactions.DeleteTransactionsByIdUseCase
import id.buaja.sainggik.domain.usecase.transactions.GetTransactionsByIdUseCase
import id.buaja.sainggik.domain.usecase.transactions.SetTransactionsUseCase
import id.buaja.sainggik.domain.usecase.transactions.UpdateTransactionsUseCase
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageIntent
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageSideEffect
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageSideEffect.ShowErrorBottomSheet.ErrorType
import id.buaja.sainggik.feature.activity.manage.contract.ActivityManageState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlin.math.roundToLong

class ActivityManageViewModel(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getTransactionsByIdUseCase: GetTransactionsByIdUseCase,
    private val setTransactionsUseCase: SetTransactionsUseCase,
    private val updateTransactionsUseCase: UpdateTransactionsUseCase,
    private val deleteTransactionsByIdUseCase: DeleteTransactionsByIdUseCase,
) : BaseViewModel<ActivityManageState, ActivityManageSideEffect>(
    initialState = ActivityManageState(),
) {
    private var observeCategoriesJob: Job? = null

    fun onIntent(intent: ActivityManageIntent) {
        when (intent) {
            is ActivityManageIntent.Init -> {
                initialize(
                    transactionId = intent.transactionId,
                    referenceDate = intent.referenceDate,
                    initialType = intent.initialType,
                    initialDateRaw = intent.initialDateRaw,
                )
            }

            ActivityManageIntent.OnBackClick -> {
                sideEffect {
                    ActivityManageSideEffect.NavigateBack
                }
            }

            is ActivityManageIntent.OnTypeSelected -> {
                selectType(
                    type = intent.type,
                )
            }

            is ActivityManageIntent.OnAmountChanged -> {
                val sanitized = sanitizeAmountInput(raw = intent.value)
                updateState {
                    copy(amountInput = sanitized)
                }
            }

            is ActivityManageIntent.OnAmountPresetAdded -> {
                addAmountPreset(
                    delta = intent.delta,
                )
            }

            is ActivityManageIntent.OnCategorySelected -> {
                updateState {
                    copy(selectedCategoryId = intent.categoryId)
                }
            }

            ActivityManageIntent.OnAddCategoryClick -> {
                sideEffect {
                    ActivityManageSideEffect.NavigateToAddCategory
                }
            }

            ActivityManageIntent.OnDateClick -> {
                sideEffect {
                    ActivityManageSideEffect.ShowDatePickerBottomSheet
                }
            }

            is ActivityManageIntent.OnDateSelected -> {
                updateState {
                    copy(
                        dateRaw = intent.dateRaw,
                        dateLabel = formatDisplayDate(rawDate = intent.dateRaw),
                    )
                }
            }

            is ActivityManageIntent.OnNoteChanged -> {
                updateState {
                    copy(note = intent.value)
                }
            }

            ActivityManageIntent.OnSubmitClick -> {
                submitTransaction()
            }

            ActivityManageIntent.OnDeleteClick -> {
                requestDeleteTransaction()
            }

            ActivityManageIntent.OnConfirmDeleteTransaction -> {
                deleteTransaction()
            }
        }
    }

    private fun initialize(
        transactionId: Long?,
        referenceDate: LocalDate,
        initialType: TypeCategory?,
        initialDateRaw: String?,
    ) = intent {
        val defaultDateRaw = if (!initialDateRaw.isNullOrBlank()) {
            initialDateRaw
        } else {
            DateTimeHelper.formatDate(
                date = referenceDate,
                outputFormat = DateTimeHelper.Formats.DATE,
            )
        }
        val defaultDateLabel = formatDisplayDate(rawDate = defaultDateRaw)

        reduce {
            state.copy(
                transactionId = transactionId,
                selectedType = if (transactionId == null && initialType != null) {
                    initialType
                } else {
                    state.selectedType
                },
                dateRaw = state.dateRaw.ifBlank { defaultDateRaw },
                dateLabel = state.dateLabel.ifBlank { defaultDateLabel },
            )
        }

        observeCategories()

        if (transactionId != null) {
            loadTransactionForEdit(transactionId = transactionId)
        }
    }

    private fun observeCategories() {
        observeCategoriesJob?.cancel()
        observeCategoriesJob = viewModelScope.launch {
            getCategoriesUseCase.invoke().collectLatest { result ->
                when (result) {
                    Result.Loading -> Unit

                    is Result.Success -> {
                        val mappedCategories = result.data.map { category ->
                            ActivityManageState.Category(
                                id = category.id,
                                name = category.name,
                                type = category.type,
                                iconResourceName = category.iconResourceName,
                            )
                        }

                        updateState {
                            val selectedCategory = mappedCategories.firstOrNull {
                                it.id == selectedCategoryId
                            }
                            val resolvedType = selectedCategory?.type ?: selectedType
                            val resolvedCategoryId = selectedCategory?.id
                                ?: mappedCategories.firstOrNull { it.type == resolvedType }?.id

                            copy(
                                selectedType = resolvedType,
                                categories = mappedCategories,
                                selectedCategoryId = resolvedCategoryId,
                            )
                        }
                    }

                    is Result.Error -> {
                        sideEffect {
                            ActivityManageSideEffect.ShowErrorBottomSheet(
                                type = ErrorType.LOAD_CATEGORIES,
                            )
                        }
                    }
                }
            }
        }
    }

    private fun loadTransactionForEdit(
        transactionId: Long,
    ) = intent {
        getTransactionsByIdUseCase.invoke(id = transactionId)
            .onSuccess { transaction ->
                val amountLong = transaction.amount.roundToLong()
                reduce {
                    val matchedCategory = state.categories.firstOrNull {
                        it.id == transaction.categoryId
                    }
                    state.copy(
                        selectedType = matchedCategory?.type ?: state.selectedType,
                        selectedCategoryId = transaction.categoryId,
                        amountInput = if (amountLong > 0L) amountLong.toString() else "",
                        dateRaw = transaction.transactionDate,
                        dateLabel = formatDisplayDate(rawDate = transaction.transactionDate),
                        note = transaction.note,
                    )
                }
            }
            .onError {
                postSideEffect(
                    ActivityManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.LOAD_TRANSACTION,
                    ),
                )
            }
    }

    private fun selectType(
        type: TypeCategory,
    ) {
        updateState {
            if (selectedType == type) {
                this
            } else {
                val nextCategoryId = categories.firstOrNull { it.type == type }?.id
                copy(
                    selectedType = type,
                    selectedCategoryId = nextCategoryId,
                )
            }
        }
    }

    private fun addAmountPreset(
        delta: Long,
    ) {
        if (delta <= 0L) return
        updateState {
            val current = amountInput.toLongOrNull() ?: 0L
            val next = (current + delta).coerceAtMost(MAX_AMOUNT)
            copy(amountInput = next.toString())
        }
    }

    private fun submitTransaction() = intent {
        val currentState = state
        val categoryId = currentState.selectedCategoryId ?: return@intent
        val amount = currentState.amountInput.toLongOrNull() ?: return@intent
        if (!currentState.isSubmitEnabled) return@intent

        reduce {
            state.copy(isSubmitting = true)
        }

        val transactionId = currentState.transactionId
        val sanitizedNote = currentState.note.trim()

        if (transactionId == null) {
            setTransactionsUseCase.invoke(
                param = TransactionsParam(
                    amount = amount.toDouble(),
                    categoryId = categoryId,
                    note = sanitizedNote,
                    transactionDate = currentState.dateRaw,
                ),
            ).onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(ActivityManageSideEffect.NavigateBack)
            }.onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    ActivityManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.SAVE_TRANSACTION,
                    ),
                )
            }
        } else {
            updateTransactionsUseCase.invoke(
                param = TransactionsUpdateParam(
                    id = transactionId,
                    amount = amount.toDouble(),
                    categoryId = categoryId,
                    note = sanitizedNote,
                    transactionDate = currentState.dateRaw,
                ),
            ).onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(ActivityManageSideEffect.NavigateBack)
            }.onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    ActivityManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.UPDATE_TRANSACTION,
                    ),
                )
            }
        }
    }

    private fun requestDeleteTransaction() = intent {
        val currentState = state
        if (!currentState.isEditMode || currentState.isSubmitting) return@intent

        postSideEffect(
            ActivityManageSideEffect.ShowDeleteConfirmationBottomSheet(
                categoryName = currentState.selectedCategory?.name.orEmpty(),
                dateLabel = currentState.dateLabel,
            ),
        )
    }

    private fun deleteTransaction() = intent {
        val currentState = state
        val transactionId = currentState.transactionId ?: return@intent
        if (currentState.isSubmitting) return@intent

        reduce {
            state.copy(isSubmitting = true)
        }

        deleteTransactionsByIdUseCase.invoke(id = transactionId)
            .onSuccess {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(ActivityManageSideEffect.NavigateBack)
            }
            .onError {
                reduce { state.copy(isSubmitting = false) }
                postSideEffect(
                    ActivityManageSideEffect.ShowErrorBottomSheet(
                        type = ErrorType.DELETE_TRANSACTION,
                    ),
                )
            }
    }

    private fun sanitizeAmountInput(raw: String): String {
        val digitsOnly = raw.filter { it.isDigit() }
            .trimStart('0')
        return digitsOnly.take(MAX_AMOUNT_DIGITS)
    }

    private fun formatDisplayDate(rawDate: String): String {
        if (rawDate.isBlank()) return ""
        return runCatching {
            DateTimeHelper.formatDate(
                date = rawDate,
                inputFormat = DateTimeHelper.Formats.DATE,
                outputFormat = DateTimeHelper.Formats.DATE_SHORT,
            )
        }.getOrDefault(rawDate)
    }

    private companion object {
        const val MAX_AMOUNT_DIGITS = 12
        const val MAX_AMOUNT = 999_999_999_999L
    }
}
