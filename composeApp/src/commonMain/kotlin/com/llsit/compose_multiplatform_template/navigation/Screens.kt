package com.llsit.compose_multiplatform_template.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Home : Screen()

    @Serializable
    data class Detail(val id: String, val title: String) : Screen()

    @Serializable
    data object Settings : Screen()
}