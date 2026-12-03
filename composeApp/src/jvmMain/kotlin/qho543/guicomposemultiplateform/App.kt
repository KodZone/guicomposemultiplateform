package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Composable
fun GreetingApp() {
    // Stores the name currently entered in the text field.
    val nameState = remember { mutableStateOf("") }

    /* Stores the message currently displayed below the button.
       remember keeps both state objects across recompositions. */
    val greetingState = remember { mutableStateOf("Greeting will appear here") }

    // Column places the input field, button and message one below another.
    Column {
        OutlinedTextField(
            value = nameState.value,
            singleLine = true,

            /* Compose calls this lambda whenever the user edits the field.
               it contains the full updated text, which is stored in nameState. */
            onValueChange = { nameState.value = it },

            label = { Text("Enter your name") }
        )

        Button(
            onClick = {
                /* When clicked, the button reads the current name
                   and stores the resulting greeting in greetingState. */
                greetingState.value = "Hello ${nameState.value}!"
            }
        ) {
            Text("Show Greeting")
        }

        /* This Text reads the greeting from greetingState.
           Compose updates the blue, bold message when that value changes. */
        Text(
            greetingState.value,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the interface.
    MaterialTheme {
        GreetingApp()
    }
}