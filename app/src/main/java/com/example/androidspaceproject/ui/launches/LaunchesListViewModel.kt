
package com.example.androidspaceproject.ui.launches

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.data.preferences.FilterCache
import com.example.androidspaceproject.data.preferences.LaunchFilters
import com.example.androidspaceproject.data.repository.LaunchesRepository
import com.example.androidspaceproject.ui.coroutineErrorHandler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class LaunchesUiState(
    val isLoading: Boolean = false,
    val launches: List<LaunchUiModel> = emptyList(),
    val searchQuery: String = "",
    val activeFilters: LaunchFilters = LaunchFilters(),
    val error: String? = null
) {
    val activeFilterCount: Int
        get() = with(activeFilters) {
            listOf(status, rocket, provider).count { it.isNotBlank() }
        }
}

class LaunchesListViewModel(
    private val repository: LaunchesRepository,
    private val filters: Flow<LaunchFilters>,
    private val filterCache: FilterCache
) : ViewModel() {

    private var allLaunches: List<LaunchUiModel> = emptyList()

    private val _uiState = MutableStateFlow(
        LaunchesUiState(isLoading = true, activeFilters = filterCache.filters.value)
    )

    val uiState: StateFlow<LaunchesUiState> =
        _uiState.asStateFlow()

    private val loadErrorHandler = coroutineErrorHandler("Ошибка загрузки данных") { message ->
        _uiState.value = _uiState.value.copy(isLoading = false, error = message)
    }

    private val filterErrorHandler = coroutineErrorHandler("Ошибка загрузки фильтров") { message ->
        _uiState.value = _uiState.value.copy(error = message)
    }

    init {
        observeFilters()
        loadLaunches()
    }

    private fun Launch.toUiModel(): LaunchUiModel {
        return LaunchUiModel(
            id = id,
            providerName = launchServiceProvider.name,
            statusName = status.name,
            name = name,
            rocketName = rocket.configuration.name,
            padName = pad.name,
            date = net
                .replace("T", " ")
                .replace("Z", " UTC")
        )
    }

    private fun observeFilters() {
        viewModelScope.launch(filterErrorHandler) {
            filters.collectLatest { filters ->
                filterCache.update(filters)

                _uiState.value = _uiState.value.copy(
                    activeFilters = filters
                )

                applyFilters()
            }
        }
    }

    private fun loadLaunches() {
        viewModelScope.launch(loadErrorHandler) {
            repository.getLaunches().collectLatest { launches ->
                Log.d("LaunchAPI", "Получено запусков: ${launches.size}")
                allLaunches = launches.map { it.toUiModel() }
                applyFilters()
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(
            searchQuery = query
        )

        applyFilters()
    }

    private fun applyFilters() {
        val state = _uiState.value
        val query = state.searchQuery.trim()
        val filters = state.activeFilters

        val filtered = allLaunches.filter { launch ->

            val matchesSearch =
                query.isBlank() ||
                        launch.name.contains(query, ignoreCase = true) ||
                        launch.providerName.contains(query, ignoreCase = true) ||
                        launch.rocketName.contains(query, ignoreCase = true)

            val matchesStatus =
                filters.status.isBlank() ||
                        launch.statusName.contains(
                            filters.status.trim(),
                            ignoreCase = true
                        )

            val matchesRocket =
                filters.rocket.isBlank() ||
                        launch.rocketName.contains(
                            filters.rocket.trim(),
                            ignoreCase = true
                        )

            val matchesProvider =
                filters.provider.isBlank() ||
                        launch.providerName.contains(
                            filters.provider.trim(),
                            ignoreCase = true
                        )

            matchesSearch &&
                    matchesStatus &&
                    matchesRocket &&
                    matchesProvider
        }

        _uiState.value = _uiState.value.copy(
            launches = filtered
        )
    }
}
