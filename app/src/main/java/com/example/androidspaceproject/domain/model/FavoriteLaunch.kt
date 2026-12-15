package com.example.androidspaceproject.domain.model

data class FavoriteLaunch(
    val id: String,
    val name: String,
    val providerName: String,
    val statusName: String,
    val rocketName: String,
    val padName: String,
    val date: String,
    val image: String?
)
