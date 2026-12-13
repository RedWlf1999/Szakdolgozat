package com.example.varosivandor

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
