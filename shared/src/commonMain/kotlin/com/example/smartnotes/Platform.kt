package com.example.smartnotes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
