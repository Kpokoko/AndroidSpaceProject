package com.example.androidspaceproject.ui.detail

import androidx.lifecycle.ViewModel
import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.data.repository.LaunchesRepository
import com.example.androidspaceproject.ui.launchRequest
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LaunchDetailUiState(
    val isLoading: Boolean = false,
    val launch: Launch? = null,
    val error: String? = null
)

class LaunchDetailViewModel(
    private val repository: LaunchesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LaunchDetailUiState(isLoading = true))
    val uiState: StateFlow<LaunchDetailUiState> = _uiState.asStateFlow()
    private var launchJob: Job? = null

    fun loadLaunch(id: String) {
        launchJob?.cancel()
        _uiState.value = LaunchDetailUiState(isLoading = true)
        launchJob = launchRequest(
            fallbackMessage = "Ошибка загрузки запуска",
            onError = { message -> _uiState.value = LaunchDetailUiState(error = message) }
        ) {
            repository.getLaunchById(id).collect { launch ->
                _uiState.value = LaunchDetailUiState(
                    launch = launch,
                    error = if (launch == null) "Запуск с Id $id не найден" else null
                )
            }
        }
    }
}
