package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun TwoTexts() {
    Column {
        Text("Hello World!")
        Text("Welcome to Compose Multiplatform Development")
    }
}

@Composable
fun App() {
    MaterialTheme {
        TwoTexts()
    }
}