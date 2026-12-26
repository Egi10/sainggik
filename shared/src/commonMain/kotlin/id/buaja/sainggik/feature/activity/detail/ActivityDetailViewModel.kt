package id.buaja.sainggik.feature.activity.detail

import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.AppLocale
import id.buaja.sainggik.core.utils.Result
import id.buaja.sainggik.core.utils.formatCurrency
import id.buaja.sainggik.core.utils.onError
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.usecase.transactions.DeleteTransactionsByIdUseCase
import id.buaja.sainggik.domain.usecase.transactions.GetTransactionDetailUseCase
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailIntent
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailSideEffect
import id.buaja.sainggik.feature.activity.detail.contract.ActivityDetailState
import id.buaja.sainggik.feature.activity.detail.contract.toUiLoadedState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlin.math.abs
import kotlin.math.roundToLong

class ActivityDetailViewModel(
    private val getTransactionDetailUseCase: GetTransactionDetailUseCase,
    private val deleteTransactionsByIdUseCase: DeleteTransactionsByIdUseCase,
) : BaseViewModel<ActivityDetailState, ActivityDetailSideEffect>(
    initialState = ActivityDetailState(),
) {
    private var observeDetailJob: Job? = null

    fun onIntent(intent: ActivityDetailIntent) {
        when (intent) {
            is ActivityDetailIntent.Init -> {
                initialize(transactionId = intent.transactionId)
            }

            ActivityDetailIntent.OnBackClick -> {
                sideEffect {
                    ActivityDetailSideEffect.NavigateBack
                }
            }

            ActivityDetailIntent.OnShareClick -> {
                shareTransaction()
            }

            ActivityDetailIntent.OnEditClick -> {
                editTransaction()
            }

            ActivityDetailIntent.OnDeleteClick -> {
                requestDeleteTransaction()
            }

            ActivityDetailIntent.OnConfirmDelete -> {
                confirmDeleteTransaction()
            }

            ActivityDetailIntent.OnRetryClick -> {
                retryObserveDetail()
            }
        }
    }

    private fun initialize(transactionId: Long) = intent {
        reduce {
            state.copy(
                transactionId = transactionId,
                isDeleting = false,
                hasLoadedTransaction = false,
                hasHandledDeletionNavigation = false,
                uiState = ActivityDetailState.UiState.Loading,
            )
        }
        observeDetailJob?.cancel()
        observeDetailJob = observeDetail(transactionId = transactionId)
    }

    private fun retryObserveDetail() = intent {
        val transactionId = state.transactionId
        if (transactionId <= 0L) return@intent
        reduce {
            state.copy(
                hasLoadedTransaction = false,
                uiState = ActivityDetailState.UiState.Loading,
            )
        }
        observeDetailJob?.cancel()
        observeDetailJob = observeDetail(transactionId = transactionId)
    }

    private fun observeDetail(transactionId: Long) = intent {
        getTransactionDetailUseCase(transactionId = transactionId).collectLatest { result ->
            when (result) {
                Result.Loading -> {
                    reduce {
                        if (state.uiState is ActivityDetailState.UiState.Loaded) {
                            state
                        } else {
                            state.copy(uiState = ActivityDetailState.UiState.Loading)
                        }
                    }
                }

                is Result.Success -> {
                    val detail = result.data
                    if (detail == null) {
                        when {
                            state.hasLoadedTransaction && !state.hasHandledDeletionNavigation -> {
                                reduce {
                                    state.copy(hasHandledDeletionNavigation = true)
                                }
                                postSideEffect(ActivityDetailSideEffect.NavigateBack)
                            }

                            !state.hasLoadedTransaction -> {
                                reduce {
                                    state.copy(
                                        uiState = ActivityDetailState.UiState.Error(),
                                    )
                                }
                            }
                        }
                    } else {
                        reduce {
                            state.copy(
                                hasLoadedTransaction = true,
                                uiState = detail.toUiLoadedState(),
                            )
                        }
                    }
                }

                is Result.Error -> {
                    reduce {
                        state.copy(
                            uiState = ActivityDetailState.UiState.Error(
                                message = result.exception.message.orEmpty(),
                            ),
                        )
                    }
                }
            }
        }
    }

    private fun shareTransaction() = intent {
        val loaded = state.uiState as? ActivityDetailState.UiState.Loaded ?: return@intent
        postSideEffect(
            ActivityDetailSideEffect.ShareTransaction(
                shareText = buildShareText(loaded = loaded),
            ),
        )
    }

    private fun editTransaction() = intent {
        val loaded = state.uiState as? ActivityDetailState.UiState.Loaded ?: return@intent
        if (state.isDeleting) return@intent
        postSideEffect(
            ActivityDetailSideEffect.NavigateToEditTransaction(
                transactionId = loaded.id,
            ),
        )
    }

    private fun requestDeleteTransaction() = intent {
        val loaded = state.uiState as? ActivityDetailState.UiState.Loaded ?: return@intent
        if (state.isDeleting) return@intent

        val amountFormatted = formatCurrency(
            amount = abs(loaded.amount).roundToLong(),
            locale = AppLocale.INDONESIA,
        )

        postSideEffect(
            ActivityDetailSideEffect.ShowDeleteConfirmationBottomSheet(
                amountFormatted = amountFormatted,
                title = loaded.title,
            ),
        )
    }

    private fun confirmDeleteTransaction() = intent {
        val loaded = state.uiState as? ActivityDetailState.UiState.Loaded ?: return@intent
        if (state.isDeleting) return@intent

        reduce {
            state.copy(isDeleting = true)
        }

        deleteTransactionsByIdUseCase(id = loaded.id)
            .onSuccess {
                reduce {
                    state.copy(
                        isDeleting = false,
                        hasHandledDeletionNavigation = true,
                    )
                }
                postSideEffect(ActivityDetailSideEffect.NavigateBack)
            }
            .onError {
                reduce {
                    state.copy(isDeleting = false)
                }
                postSideEffect(ActivityDetailSideEffect.ShowDeleteErrorBottomSheet)
            }
    }

    private fun buildShareText(loaded: ActivityDetailState.UiState.Loaded): String {
        val typeLabel = if (loaded.isIncome) "Pemasukan" else "Pengeluaran"
        val sign = if (loaded.isIncome) "+" else "-"
        val amountFormatted = "$sign${
            formatCurrency(
                amount = abs(loaded.amount).roundToLong(),
                locale = AppLocale.INDONESIA,
            )
        }"

        return buildString {
            appendLine("Detail Transaksi — Sainggik")
            appendLine("$typeLabel: ${loaded.title}")
            appendLine("Nominal: $amountFormatted")
            appendLine("Kategori: ${loaded.categoryName}")
            append("Tanggal: ${loaded.dateTimeLabel}")
            if (loaded.note.isNotBlank() && loaded.note != loaded.title) {
                appendLine()
                append("Catatan: ${loaded.note}")
            }
        }
    }
}
