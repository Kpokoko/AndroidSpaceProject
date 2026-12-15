package com.example.androidspaceproject.domain.usecase

import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.domain.repository.FavoritesRepository

class ManageFavoritesUseCase(private val repository: FavoritesRepository) {
    fun observeFavorites() = repository.observeFavorites()

    fun observeIsFavorite(launchId: String) = repository.observeIsFavorite(launchId)

    suspend fun setFavorite(launch: Launch, isFavorite: Boolean) {
        if (isFavorite) {
            repository.addFavorite(launch)
        } else {
            repository.removeFavorite(launch)
        }
    }
}
