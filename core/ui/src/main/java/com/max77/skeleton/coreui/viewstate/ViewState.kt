package com.max77.skeleton.coreui.viewstate

sealed class ViewState<out T> {
    object Loading : ViewState<Nothing>()
    data class Success<out T>(val data: T) : ViewState<T>()
    data class Error(val error: Throwable?) : ViewState<Nothing>()

    companion object {
        fun <T, R> fromResult(result: Result<T>, mapper: (T) -> R): ViewState<R> =
            result.fold(
                { Success(mapper(it)) },
                { Error(it) }
            )
    }
}