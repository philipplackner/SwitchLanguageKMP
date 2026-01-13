package com.plcoding.switchlanguagekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform