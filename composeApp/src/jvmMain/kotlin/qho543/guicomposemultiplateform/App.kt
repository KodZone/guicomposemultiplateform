package qho543.guicomposemultiplateform

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/* HelloWorld() is a custom composable.
   It uses Compose's built-in Text() composable to display a message. */
@Composable
fun HelloWorld() {
    Text("Hello World from Custom Composable!")
}

// App() is the main composable for the window's content.
@Composable
fun App() {
    /* MaterialTheme provides default colours and text styles
       for the components inside this block. */
    MaterialTheme {
        // Calling HelloWorld() displays its message within the theme.
        HelloWorld()
    }
}

