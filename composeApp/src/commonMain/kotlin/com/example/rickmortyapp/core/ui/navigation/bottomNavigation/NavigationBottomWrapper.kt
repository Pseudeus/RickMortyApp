package com.example.rickmortyapp.core.ui.navigation.bottomNavigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.rickmortyapp.core.ui.navigation.CharacterDetails
import com.example.rickmortyapp.core.ui.navigation.HomeBottomNavPaths
import com.example.rickmortyapp.ui.home.tabs.characters.CharactersScreen
import com.example.rickmortyapp.ui.home.tabs.episodes.EpisodesScreen
import kotlinx.serialization.json.Json

@Composable
fun NavigationBottomWrapper(
    navHostController: NavHostController,
    mainNavController: NavHostController
) {
    NavHost(navController = navHostController, startDestination = HomeBottomNavPaths.Episodes) {
        composable<HomeBottomNavPaths.Episodes> { EpisodesScreen() }
        composable<HomeBottomNavPaths.Characters> {
            CharactersScreen(navigateToDetails = {
                val encode = Json.encodeToString(it)
                mainNavController.navigate(
                    CharacterDetails(encode)
                )
            })
        }
    }
}