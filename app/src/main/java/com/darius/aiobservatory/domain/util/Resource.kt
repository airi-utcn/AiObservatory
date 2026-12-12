package com.darius.aiobservatory.domain.util

/** Operation state shared across layers, so HTTP/SQL exceptions never leak into the UI. */
sealed interface Resource<out T> {
    data object Idle : Resource<Nothing>
    data object Loading : Resource<Nothing>
    data class Success<out T>(val data: T) : Resource<T>
    data class NoContent(val message: UiText? = null) : Resource<Nothing>
    data class Error(val message: UiText, val cause: Throwable? = null) : Resource<Nothing>
}
