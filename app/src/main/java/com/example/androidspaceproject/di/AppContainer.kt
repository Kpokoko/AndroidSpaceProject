package com.example.androidspaceproject.di

import android.content.Context
import androidx.room.Room
import com.example.androidspaceproject.data.api.RetrofitInstance
import com.example.androidspaceproject.data.local.AppDatabase
import com.example.androidspaceproject.data.preferences.FilterCache
import com.example.androidspaceproject.data.preferences.FilterPreferences
import com.example.androidspaceproject.data.repository.FavoritesRepositoryImpl
import com.example.androidspaceproject.data.repository.LaunchesRepository
import com.example.androidspaceproject.data.repository.LaunchesRepositoryImpl
import com.example.androidspaceproject.domain.repository.FavoritesRepository
import com.example.androidspaceproject.domain.usecase.ManageFavoritesUseCase

class AppContainer(context: Context) {

    val filterPreferences = FilterPreferences(context)

    val filterCache = FilterCache()

    private val database: AppDatabase by lazy {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "space_app_database"
        ).build()
    }

    val launchesRepository: LaunchesRepository by lazy {
        LaunchesRepositoryImpl(RetrofitInstance.api)
    }

    private val favoritesRepository: FavoritesRepository by lazy {
        FavoritesRepositoryImpl(database.favoriteLaunchDao())
    }

    val manageFavorites: ManageFavoritesUseCase by lazy {
        ManageFavoritesUseCase(favoritesRepository)
    }
}
