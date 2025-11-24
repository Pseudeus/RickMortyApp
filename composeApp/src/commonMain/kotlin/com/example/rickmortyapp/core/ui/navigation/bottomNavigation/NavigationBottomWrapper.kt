package com.example.rickmortyapp.core.ui.navigation.bottomNavigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.rickmortyapp.core.ui.navigation.Routes
import com.example.rickmortyapp.ui.home.tabs.characters.CharactersScreen
import com.example.rickmortyapp.ui.home.tabs.episodes.EpisodesScreen

@Composable
fun NavigationBottomWrapper(navHostController: NavHostController) {
    NavHost(navController = navHostController, startDestination = Routes.Episodes.route) {
        composable(Routes.Episodes.route) { EpisodesScreen() }
        composable(Routes.Characters.route) { CharactersScreen() }
    }
}