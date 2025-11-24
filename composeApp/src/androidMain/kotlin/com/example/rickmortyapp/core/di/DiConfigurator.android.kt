package com.example.rickmortyapp.core.di

import com.example.rickmortyapp.data.database.RickMortyDatabase
import com.example.rickmortyapp.data.database.getDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module {
    return module {
        single<RickMortyDatabase> { getDatabase(get()) }
    }
}