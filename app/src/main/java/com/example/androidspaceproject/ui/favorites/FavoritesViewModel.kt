package com.example.androidspaceproject.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.domain.model.FavoriteLaunch
import com.example.androidspaceproject.domain.usecase.ManageFavoritesUseCase
import com.example.androidspaceproject.ui.coroutineErrorHandler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

class FavoritesViewModel(private val manageFavorites: ManageFavoritesUseCase) : ViewModel() {

    private val errorHandler = coroutineErrorHandler("Ошибка работы с избранным")

    val favorites: StateFlow<List<FavoriteLaunch>> = manageFavorites.observeFavorites()
        .stateIn(
            scope = viewModelScope + errorHandler,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun isFavorite(launchId: String) = manageFavorites.observeIsFavorite(launchId)

    fun setFavorite(launch: Launch, isFavorite: Boolean) {
        viewModelScope.launch(errorHandler) {
            manageFavorites.setFavorite(launch, isFavorite)
        }
    }
}
