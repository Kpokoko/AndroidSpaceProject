package com.example.androidspaceproject.ui.launches

data class LaunchUiModel(
    val id: String,
    val providerName: String?,
    val statusName: String,
    val name: String,
    val rocketName: String?,
    val padName: String?,
    val date: String
)
