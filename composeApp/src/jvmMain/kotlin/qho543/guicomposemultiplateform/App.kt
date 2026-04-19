package qho543.guicomposemultiplateform

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun HelloWorld() {
    Text("Hello World from Custom Composable!")
}

@Composable
fun App() {
    MaterialTheme {
        HelloWorld()
    }
}

