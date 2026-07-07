package com.example.speedreader

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform