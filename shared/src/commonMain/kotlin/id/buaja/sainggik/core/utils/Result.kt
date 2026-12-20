package id.buaja.sainggik.core.utils

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val exception: Throwable) : Result<Nothing>()
    data object Loading : Result<Nothing>()
}

suspend fun <T> executeWithResult(
    block: suspend () -> T
): Result<T> {
    return try {
        Result.Success(block())
    } catch (e: Throwable) {
        Result.Error(e)
    }
}

fun <T> executeWithResultFlow(
    block: suspend () -> T
): Flow<Result<T>> {
    return flow {
        emit(Result.Loading)
        val result = block()
        emit(Result.Success(result))
    }.catch { e ->
        emit(Result.Error(e))
    }
}

fun <T> executeWithResultStreamingFlow(
    block: () -> Flow<T>
): Flow<Result<T>> {
    return block()
        .map<T, Result<T>> {
            Result.Success(it)
        }
        .onStart {
            emit(Result.Loading)
        }
        .catch {
            emit(Result.Error(it))
        }
}

inline fun <T> Result<T>.onSuccess(action: (T) -> Unit): Result<T> {
    if (this is Result.Success) action(data)
    return this
}

inline fun <T> Result<T>.onError(action: (Throwable) -> Unit): Result<T> {
    if (this is Result.Error) action(exception)
    return this
}

inline fun <T> Result<T>.onLoading(action: () -> Unit): Result<T> {
    if (this is Result.Loading) action()
    return this
}

val <T> Result<T>.isSuccess get() = this is Result.Success
val <T> Result<T>.isError get() = this is Result.Error
val <T> Result<T>.isLoading get() = this is Result.Loading

fun <T> Result<T>.getOrNull(): T? = (this as? Result.Success)?.data

fun <T> Result<T>.getOrDefault(default: T): T = getOrNull() ?: default

fun <T> Result<T>.exceptionOrNull(): Throwable? = (this as? Result.Error)?.exception

inline fun <T, R> Result<T>.map(transform: (T) -> R): Result<R> = when (this) {
    is Result.Success -> Result.Success(transform(data))
    is Result.Error -> this
    Result.Loading -> Result.Loading
}

inline fun <T, R> Result<T>.fold(
    onSuccess: (T) -> R,
    onError: (Throwable) -> R,
    onLoading: () -> R,
): R = when (this) {
    is Result.Success -> onSuccess(data)
    is Result.Error -> onError(exception)
    Result.Loading -> onLoading()
}