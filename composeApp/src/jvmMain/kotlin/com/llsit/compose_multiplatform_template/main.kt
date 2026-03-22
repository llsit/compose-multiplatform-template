package com.llsit.compose_multiplatform_template

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Composemultiplatformtemplate",
    ) {
        App()
    }
}