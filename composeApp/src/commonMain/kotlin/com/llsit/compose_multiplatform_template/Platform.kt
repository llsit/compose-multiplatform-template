package com.llsit.compose_multiplatform_template

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform