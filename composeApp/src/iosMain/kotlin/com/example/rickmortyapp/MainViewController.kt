package com.example.rickmortyapp

import androidx.compose.ui.window.ComposeUIViewController
import com.example.rickmortyapp.core.di.initKoin

fun MainViewController() = ComposeUIViewController(configure = { initKoin() }) { App() }