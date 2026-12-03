package qho543.guicomposemultiplateform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

// main() is the entry point of the program.
fun main() = application {
    /* Window opens a desktop window with the title "Hello World".
       Compose calls exitApplication when the user closes the window. */
    Window(onCloseRequest = ::exitApplication, title = "Hello World") {
        // App() defines what appears inside the window.
        App()
    }
}

