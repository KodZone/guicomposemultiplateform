package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun GreetingBox() {
    /* mutableStateOf("") creates a state object containing an empty string.
       remember keeps that same object across recompositions of GreetingBox(). */
    val nameState = remember { mutableStateOf("") }

    // Column places the text field above the greeting.
    Column {
        TextField(
            // value tells the text field what text to display.
            value = nameState.value,

            // TextField calls onValueChange whenever the user edits the text.
            onValueChange = {
                /* it is the lambda's implicit parameter and contains the full
                   updated text. Assigning it to .value updates the state. */
                nameState.value = it
            }
        )

        /* Kotlin inserts the current name into the greeting.
           Compose updates the greeting whenever the stored name changes. */
        Text("Hello ${nameState.value}!")
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the greeting box.
    MaterialTheme {
        GreetingBox()
    }
}