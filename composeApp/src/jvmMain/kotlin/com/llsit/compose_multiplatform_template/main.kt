package com.llsit.compose_multiplatform_template

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.llsit.compose_multiplatform_template.di.initKoin

fun main() = application {
    initKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "Composemultiplatformtemplate",
    ) {
        App()
    }
}