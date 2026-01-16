package com.example.rickmortyapp.core.di

import com.example.rickmortyapp.ui.details.CharacterDetailsViewModel
import com.example.rickmortyapp.ui.home.tabs.characters.CharactersViewModel
import com.example.rickmortyapp.ui.home.tabs.episodes.EpisodesViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val uiModule = module {
    viewModelOf(::EpisodesViewModel)
    viewModelOf(::CharactersViewModel)
    viewModelOf(::CharacterDetailsViewModel)
}