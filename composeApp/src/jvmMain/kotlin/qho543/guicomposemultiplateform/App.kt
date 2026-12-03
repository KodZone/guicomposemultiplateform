package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/* @Composable marks a function that describes part of the interface.
   TwoTexts() is a custom composable that groups two Text elements. */
@Composable
fun TwoTexts() {
    /* Column arranges its contents vertically.
       The first Text appears above the second Text. */
    Column {
        Text("Hello World!")
        Text("Welcome to Compose Multiplatform Development")
    }
}

// App() defines the content displayed inside the window.
@Composable
fun App() {
    /* MaterialTheme provides default colours and text styles
       for the components inside this block. */
    MaterialTheme {
        // Calling TwoTexts() displays both messages inside the window.
        TwoTexts()
    }
}