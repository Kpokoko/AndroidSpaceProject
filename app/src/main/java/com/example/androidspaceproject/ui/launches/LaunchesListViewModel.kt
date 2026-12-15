package com.example.androidspaceproject.ui.launches

import androidx.lifecycle.ViewModel
import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.data.repository.LaunchesRepository
import com.example.androidspaceproject.ui.launchRequest
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LaunchesUiState(
    val isLoading: Boolean = false,
    val launches: List<LaunchUiModel> = emptyList(),
    val searchQuery: String = "",
    val error: String? = null
)

class LaunchesListViewModel(
    private val repository: LaunchesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LaunchesUiState(isLoading = true))
    val uiState: StateFlow<LaunchesUiState> = _uiState.asStateFlow()
    private var launchesJob: Job? = null

    init {
        loadLaunches()
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        loadLaunches(query)
    }

    private fun loadLaunches(query: String? = null) {
        launchesJob?.cancel()
        launchesJob = launchRequest(
            fallbackMessage = if (query == null) "Ошибка загрузки данных" else "Ошибка поиска",
            onError = { message ->
                _uiState.update { it.copy(isLoading = false, error = message) }
            }
        ) {
            val launches = if (query == null) {
                repository.getLaunches()
            } else {
                repository.searchLaunches(query)
            }
            launches.collect { items ->
                val launchCards = items.map { it.toUiModel() }
                _uiState.update {
                    it.copy(isLoading = false, launches = launchCards, error = null)
                }
            }
        }
    }

    private fun Launch.toUiModel(): LaunchUiModel {
        return LaunchUiModel(
            id = id,
            providerName = launchServiceProvider?.name,
            statusName = status.name,
            name = name,
            rocketName = rocket?.configuration?.name,
            padName = pad?.name,
            date = net
                .replace("T", " ")
                .replace("Z", " UTC")
        )
    }
}
