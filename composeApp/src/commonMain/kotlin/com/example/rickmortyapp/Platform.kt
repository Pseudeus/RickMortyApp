package com.example.rickmortyapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform