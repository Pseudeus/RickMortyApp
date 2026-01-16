package com.example.rickmortyapp.core.ui.navigation.ex

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

fun NavBackStack<NavKey>.navigateTo(screen: NavKey) {
    add(screen)
}

fun NavBackStack<NavKey>.back() {
    if (isEmpty()) return
    removeLastOrNull()
}

fun NavBackStack<NavKey>.backTo(targetScreen: NavKey) {
    if (isEmpty() || targetScreen !in this) return
    while (isNotEmpty() && last() != targetScreen) {
        removeLastOrNull()
    }
}