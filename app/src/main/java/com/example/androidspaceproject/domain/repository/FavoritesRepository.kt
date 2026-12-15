package com.example.androidspaceproject.domain.repository

import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.domain.model.FavoriteLaunch
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun observeFavorites(): Flow<List<FavoriteLaunch>>
    fun observeIsFavorite(launchId: String): Flow<Boolean>
    suspend fun addFavorite(launch: Launch)
    suspend fun removeFavorite(launch: Launch)
}
