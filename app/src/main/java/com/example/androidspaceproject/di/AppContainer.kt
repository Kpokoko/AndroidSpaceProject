package com.example.androidspaceproject.di

import android.content.Context
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.room.Room
import com.example.androidspaceproject.data.local.AppDatabase
import com.example.androidspaceproject.data.preferences.FilterCache
import com.example.androidspaceproject.data.preferences.FilterPreferences
import com.example.androidspaceproject.data.repository.ProfileRepositoryImpl
import com.example.androidspaceproject.domain.profile.ProfileRepository
import com.example.androidspaceproject.notifications.ClassReminder
import com.example.androidspaceproject.ui.profile.ProfileViewModel

class AppContainer(context: Context) {
    private val profileRepository: ProfileRepository = ProfileRepositoryImpl(context.applicationContext)
    val profileViewModelFactory = viewModelFactory {
        initializer { ProfileViewModel(profileRepository, ClassReminder(context.applicationContext)) }
    }

    val filterPreferences = FilterPreferences(context)

    val filterCache = FilterCache()

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "space_app_database"
        ).build()
    }

    val favoriteLaunchDao by lazy {
        database.favoriteLaunchDao()
    }
}
