package com.vocab.flow.presentation.utils

sealed class Resources<out T> {
    data object Loading : Resources<Nothing>()
    data class Success<out T>(val data: T): Resources<T>()
    data class Failed(val message: String): Resources<Nothing>()
}