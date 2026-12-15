package com.example.androidspaceproject.ui

import android.util.Log
import kotlinx.coroutines.CoroutineExceptionHandler

internal fun coroutineErrorHandler(
    fallbackMessage: String,
    onError: (String) -> Unit = {}
): CoroutineExceptionHandler = CoroutineExceptionHandler { _, error ->
    Log.e("SpaceApp", fallbackMessage, error)
    onError(error.message ?: fallbackMessage)
}
