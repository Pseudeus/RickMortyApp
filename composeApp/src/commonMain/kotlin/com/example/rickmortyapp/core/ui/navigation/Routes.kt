package com.example.rickmortyapp.core.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data class CharacterDetails(val characterModel: String)


sealed interface HomeBottomNavPaths {

    @Serializable
    data object Episodes : HomeBottomNavPaths

    @Serializable
    data object Characters : HomeBottomNavPaths
}
