package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun StateExample() {
    val messageState = remember { mutableStateOf("Initial State") }

    Column {
        Text("Current value:")
        Text(messageState.value)
    }
}

@Composable
fun App() {
    MaterialTheme {
        StateExample()
    }
}