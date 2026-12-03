package qho543.guicomposemultiplateform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

// main() is the entry point. It is the first function that runs.
fun main() = application {
    // application starts the Compose Desktop application.
    Window(
        /* ::exitApplication refers to the function that Compose calls
           when the user clicks the window's close button. */
        onCloseRequest = ::exitApplication,

        // This text appears in the window's title bar.
        title = "Hello World"
    ) {
        // App() defines the content displayed inside the window.
        App()
    }
}