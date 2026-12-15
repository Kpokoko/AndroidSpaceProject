package com.example.androidspaceproject.data.repository

import com.example.androidspaceproject.data.local.FavoriteLaunchDao
import com.example.androidspaceproject.data.local.FavoriteLaunchEntity
import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.domain.model.FavoriteLaunch
import com.example.androidspaceproject.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.map

class FavoritesRepositoryImpl(private val dao: FavoriteLaunchDao) : FavoritesRepository {
    override fun observeFavorites() = dao.getAllFavorites().map { launches ->
        launches.map { launch ->
            FavoriteLaunch(
                id = launch.id,
                name = launch.name,
                providerName = launch.providerName,
                statusName = launch.statusName,
                rocketName = launch.rocketName,
                padName = launch.padName,
                date = launch.date,
                image = launch.image
            )
        }
    }

    override fun observeIsFavorite(launchId: String) = dao.isFavorite(launchId)

    override suspend fun addFavorite(launch: Launch) {
        dao.addFavorite(launch.toEntity())
    }

    override suspend fun removeFavorite(launch: Launch) {
        dao.removeFavorite(launch.toEntity())
    }

    private fun Launch.toEntity() = FavoriteLaunchEntity(
        id = id,
        name = name,
        providerName = launchServiceProvider.name,
        statusName = status.name,
        rocketName = rocket.configuration.name,
        padName = pad.name,
        date = net.replace("T", " ").replace("Z", " UTC")
    )
}
