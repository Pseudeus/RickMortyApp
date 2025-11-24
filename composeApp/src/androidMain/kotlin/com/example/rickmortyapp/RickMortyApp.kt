package com.example.rickmortyapp

import android.app.Application
import com.example.rickmortyapp.core.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.logger.Level

class RickMortyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger(Level.INFO)
            androidContext(this@RickMortyApp)
        }
    }
}