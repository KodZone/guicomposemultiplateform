package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun StateExample() {
    /* mutableStateOf() creates a state object with an initial value.
       remember keeps that same object when Compose recomposes this part of the UI. */
    val messageState = remember { mutableStateOf("Initial State") }

    /* val keeps messageState pointing to the same state object.
       The value inside that object can still change through messageState.value. */

    // Column places the label above the current value.
    Column {
        Text("Current value:")

        /* .value reads the text currently stored in messageState.
           If the value changes, Compose updates the text that reads it. */
        Text(messageState.value)
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the content.
    MaterialTheme {
        StateExample()
    }
}