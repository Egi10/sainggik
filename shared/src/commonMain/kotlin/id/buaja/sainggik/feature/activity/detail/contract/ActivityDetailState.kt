package id.buaja.sainggik.feature.activity.detail.contract

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.domain.model.category.TypeCategory
import id.buaja.sainggik.domain.model.transactions.TransactionDetail

@Stable
data class ActivityDetailState(
    val transactionId: Long = 0L,
    val isDeleting: Boolean = false,
    val hasLoadedTransaction: Boolean = false,
    val hasHandledDeletionNavigation: Boolean = false,
    val uiState: UiState = UiState.Loading,
) {
    @Stable
    sealed interface UiState {
        @Immutable
        data object Loading : UiState

        @Immutable
        data class Loaded(
            val id: Long,
            val type: TypeCategory,
            val amount: Double,
            val title: String,
            val dateTimeLabel: String,
            val categoryName: String,
            val categoryIconResourceName: String?,
            val sourcePocketName: String? = null,
            val transactionDateLabel: String,
            val note: String,
            val budgetImpact: BudgetImpact? = null,
        ) : UiState {
            val isIncome: Boolean
                get() = type == TypeCategory.INCOME
        }

        @Immutable
        data class Error(
            val message: String = "",
        ) : UiState
    }

    @Immutable
    data class BudgetImpact(
        val budgetId: Long,
        val categoryName: String,
        val budgetAmount: Double,
        val spentAmount: Double,
        val remainingAmount: Double,
        val progress: Int,
        val warningThreshold: Int,
    ) {
        val status: Status
            get() = when {
                progress >= 100 || remainingAmount < 0.0 -> Status.EXCEEDED
                progress >= warningThreshold -> Status.WARNING
                else -> Status.SAFE
            }

        enum class Status {
            SAFE,
            WARNING,
            EXCEEDED,
        }
    }
}

internal fun TransactionDetail.toUiLoadedState(): ActivityDetailState.UiState.Loaded {
    return ActivityDetailState.UiState.Loaded(
        id = transaction.id,
        type = transaction.categoryType,
        amount = transaction.amount,
        title = transaction.note.ifBlank { transaction.categoryName },
        dateTimeLabel = DateTimeHelper.formatDateTimeLabel(
            date = transaction.transactionDate,
            createdAt = transaction.createdAt,
        ),
        categoryName = transaction.categoryName,
        categoryIconResourceName = transaction.categoryIconResourceName,
        transactionDateLabel = DateTimeHelper.formatDateOrRaw(
            date = transaction.transactionDate,
        ),
        note = transaction.note,
        budgetImpact = budgetImpact?.toUiBudgetImpact(),
    )
}

private fun TransactionDetail.BudgetImpact.toUiBudgetImpact(): ActivityDetailState.BudgetImpact {
    return ActivityDetailState.BudgetImpact(
        budgetId = budgetId,
        categoryName = categoryName,
        budgetAmount = budgetAmount,
        spentAmount = spentAmount,
        remainingAmount = remainingAmount,
        progress = progress,
        warningThreshold = warningThreshold,
    )
}
