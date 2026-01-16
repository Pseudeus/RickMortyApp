package com.example.rickmortyapp.core.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Error : NavKey

@Serializable
data object Home : NavKey

@Serializable
data class CharacterDetails(val characterModel: String) : NavKey


sealed interface HomeBottomNavPaths : NavKey {

    @Serializable
    data object Episodes : HomeBottomNavPaths

    @Serializable
    data object Characters : HomeBottomNavPaths
}
