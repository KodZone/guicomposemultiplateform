package qho543.guicomposemultiplateform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

// main() is the entry point of the desktop application.
fun main() = application {
    Window(
        // Compose calls exitApplication when the user closes the window.
        onCloseRequest = ::exitApplication,
        title = "Feet to Meter Converter App"
    ) {
        // App() supplies the content displayed inside the window.
        App()
    }
}

