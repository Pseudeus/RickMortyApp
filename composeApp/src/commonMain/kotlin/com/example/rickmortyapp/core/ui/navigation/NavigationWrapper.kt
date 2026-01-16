package com.example.rickmortyapp.core.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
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
            val characterModel =
                Json.decodeFromString<CharacterModel>(characterDetailsEncoding.characterModel)
            CharacterDetailsScreen(characterModel)
        }
    }
}

@Composable
fun BasicNavigationWrapper() {
    val backStack = remember { mutableListOf<NavKey>(Home).toMutableStateList() }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is Home -> NavEntry(key) {
                    Text("Home Screen")
                }

                is CharacterDetails -> NavEntry(key) {
                    val characterModel = Json.decodeFromString<CharacterModel>(key.characterModel)
                    CharacterDetailsScreen(characterModel)
                }

                else -> NavEntry(Error) {
                    Text("Error :(")
                }
            }
        })
}

@Composable
fun MediumNavigationWrapper() {
    val backStack = rememberNavBackStack(configuration = SavedStateConfiguration.DEFAULT, Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is Home -> NavEntry(key) {
                    Text("Home Screen")
                }

                is CharacterDetails -> NavEntry(key) {
                    val characterModel = Json.decodeFromString<CharacterModel>(key.characterModel)
                    CharacterDetailsScreen(characterModel)
                }

                else -> NavEntry(Error) {
                    Text("Error :(")
                }
            }
        })
}

@Composable
fun AdvancedNavigationWrapper() {
    val backStack = rememberNavBackStack(configuration = SavedStateConfiguration.DEFAULT, Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Home> { Text("Home Screen") }
            entry<CharacterDetails> { key ->
                val characterModel = Json.decodeFromString<CharacterModel>(key.characterModel)
                CharacterDetailsScreen(characterModel)
            }
            entry<Error> { Text("Error :(") }
        }
    )
}

@Composable
fun AnimationNavigationWrapper() {
    val backStack = rememberNavBackStack(configuration = SavedStateConfiguration.DEFAULT, Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Home> { Text("Home Screen") }
            entry<CharacterDetails> { key ->
                val characterModel = Json.decodeFromString<CharacterModel>(key.characterModel)
                CharacterDetailsScreen(characterModel)
            }
            entry<Error> { Text("Error :(") }
        },
        transitionSpec = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(250)
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(250)
            )
        },
        popTransitionSpec = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(250)
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(250)
            )
        },
        predictivePopTransitionSpec = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(250)
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(250)
            )
        }
    )
}