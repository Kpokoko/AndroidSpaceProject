package com.example.androidspaceproject.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

internal fun ViewModel.launchRequest(
    fallbackMessage: String,
    onError: (String) -> Unit,
    block: suspend CoroutineScope.() -> Unit
): Job {
    val handler = CoroutineExceptionHandler { _, error ->
        Log.e("LaunchAPI", fallbackMessage, error)
        onError(error.message ?: fallbackMessage)
    }
    return viewModelScope.launch(handler, block = block)
}
