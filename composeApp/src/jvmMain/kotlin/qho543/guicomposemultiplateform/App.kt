package qho543.guicomposemultiplateform

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// @Composable tells Compose that this function describes part of the interface.
@Composable
fun App() {
    /* MaterialTheme provides default colors and text styles
       for the components inside this block. */
    MaterialTheme {
        // Text displays the message inside the window.
        Text("Hello Compose World!")
    }
}

