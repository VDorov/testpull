package org.example.testpull

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
