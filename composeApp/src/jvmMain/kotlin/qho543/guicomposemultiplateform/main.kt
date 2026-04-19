package qho543.guicomposemultiplateform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Favourite Programming Language"
    ) {
        App()
    }
}

