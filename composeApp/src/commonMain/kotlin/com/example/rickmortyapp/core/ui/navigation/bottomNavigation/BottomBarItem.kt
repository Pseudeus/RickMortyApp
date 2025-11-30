package com.example.rickmortyapp.core.ui.navigation.bottomNavigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import com.example.rickmortyapp.core.ui.navigation.HomeBottomNavPaths

sealed class BottomBarItem {
    abstract val route: HomeBottomNavPaths
    abstract val title: String
    abstract val icon: @Composable () -> Unit

    data class Episodes(
        override val route: HomeBottomNavPaths = HomeBottomNavPaths.Episodes,
        override val title: String = "Episodes",
        override val icon: @Composable (() -> Unit) = {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = ""
            )
        }
    ) : BottomBarItem()

    data class Characters(
        override val route: HomeBottomNavPaths = HomeBottomNavPaths.Characters,
        override val title: String = "Characters",
        override val icon: @Composable (() -> Unit) = {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = ""
            )
        }
    ) : BottomBarItem()
}