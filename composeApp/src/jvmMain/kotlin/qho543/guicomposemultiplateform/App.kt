package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun BetterGreetingBox() {
    /* mutableStateOf("") creates a state object containing an empty string.
       remember keeps that same object across recompositions of BetterGreetingBox(). */
    val nameState = remember { mutableStateOf("") }

    // Column places the input field above the greeting.
    Column {
        // OutlinedTextField draws a border around the input field.
        OutlinedTextField(
            // Displays the name currently stored in the state.
            value = nameState.value,

            // Keeps the input on one line.
            singleLine = true,

            /* Compose calls this lambda whenever the user edits the field.
               it contains the full text after the edit. */
            onValueChange = {
                nameState.value = it
            },

            /* The label tells the user what to enter.
               It moves to the outline when the field gains focus or contains text. */
            label = { Text("Enter your name") }
        )

        /* Kotlin inserts the stored name into the greeting.
           Compose updates the greeting as the name changes. */
        Text("Hello ${nameState.value}!")
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the greeting box.
    MaterialTheme {
        BetterGreetingBox()
    }
}