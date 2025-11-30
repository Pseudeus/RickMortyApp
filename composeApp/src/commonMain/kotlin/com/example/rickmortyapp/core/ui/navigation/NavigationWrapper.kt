package com.example.rickmortyapp.core.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.rickmortyapp.domain.model.CharacterModel
import com.example.rickmortyapp.ui.details.CharacterDetailsScreen
import com.example.rickmortyapp.ui.home.HomeScreen
import kotlinx.serialization.json.Json

@Composable
fun NavigationWrapper() {
    val mainNavController = rememberNavController()

    NavHost(navController = mainNavController, startDestination = Home) {
        composable<Home> {
            HomeScreen(mainNavController)
        }
        composable<CharacterDetails> { navBackStackEntry ->
            val characterDetailsEncoding = navBackStackEntry.toRoute<CharacterDetails>()
            val characterModel = Json.decodeFromString<CharacterModel>(characterDetailsEncoding.characterModel)
            CharacterDetailsScreen(characterModel)
        }
    }
}