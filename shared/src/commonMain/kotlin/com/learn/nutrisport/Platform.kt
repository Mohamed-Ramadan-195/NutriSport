package com.learn.nutrisport

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform