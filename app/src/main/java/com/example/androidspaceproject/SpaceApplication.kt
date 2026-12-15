package com.example.androidspaceproject

import android.app.Application
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.androidspaceproject.data.api.RetrofitInstance
import com.example.androidspaceproject.data.repository.LaunchesRepository
import com.example.androidspaceproject.data.repository.LaunchesRepositoryImpl
import com.example.androidspaceproject.ui.detail.LaunchDetailViewModel
import com.example.androidspaceproject.ui.launches.LaunchesListViewModel

class SpaceApplication : Application() {
    private val launchesRepository: LaunchesRepository by lazy {
        LaunchesRepositoryImpl(RetrofitInstance(this).api)
    }

    val launchesViewModelFactory = viewModelFactory {
        initializer { LaunchesListViewModel(launchesRepository) }
        initializer { LaunchDetailViewModel(launchesRepository) }
    }
}
