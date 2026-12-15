package com.example.androidspaceproject.data.mapper

import com.example.androidspaceproject.data.dto.LaunchDto
import com.example.androidspaceproject.data.model.Launch
import com.example.androidspaceproject.data.model.LaunchServiceProvider
import com.example.androidspaceproject.data.model.LaunchStatus
import com.example.androidspaceproject.data.model.Location
import com.example.androidspaceproject.data.model.Mission
import com.example.androidspaceproject.data.model.Orbit
import com.example.androidspaceproject.data.model.Pad
import com.example.androidspaceproject.data.model.Rocket
import com.example.androidspaceproject.data.model.RocketConfiguration

fun LaunchDto.toDomain(): Launch {
    return Launch(
        id = id,
        name = name,

        status = LaunchStatus(
            id = status.id,
            name = status.name,
            abbrev = status.abbrev,
            description = status.description
        ),

        net = net,

        launchServiceProvider = launch_service_provider?.let { provider ->
            LaunchServiceProvider(
                id = provider.id,
                name = provider.name,
                type = provider.type?.name
            )
        },

        rocket = rocket?.let { rocket ->
            Rocket(
                id = rocket.id,
                configuration = rocket.configuration?.let { configuration ->
                    RocketConfiguration(
                        id = configuration.id,
                        name = configuration.name,
                        family = configuration.family,
                        fullName = configuration.full_name,
                        variant = configuration.variant
                    )
                }
            )
        },

        mission = mission?.let {
            Mission(
                id = it.id,
                name = it.name,
                description = it.description,
                type = it.type,
                orbit = it.orbit?.let { orbit ->
                    Orbit(
                        id = orbit.id,
                        name = orbit.name,
                        abbrev = orbit.abbrev
                    )
                }
            )
        },

        pad = pad?.let { pad ->
            Pad(
                id = pad.id,
                name = pad.name,
                location = pad.location?.let {
                    Location(
                        id = it.id,
                        name = it.name
                    )
                },
                latitude = pad.latitude,
                longitude = pad.longitude
            )
        },

        image = image?.image_url,
        probability = probability,
        failreason = failreason,
        webcastLive = webcast_live
    )
}
