package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontWeight

@Composable
fun ButtonExample() {
    /* mutableStateOf() stores the initial message "Not Clicked!".
       remember keeps the state object across recompositions of ButtonExample(). */
    val clickedState = remember { mutableStateOf("Not Clicked!") }

    // Column places the button above the status message.
    Column {
        Button(
            /* Compose runs the onClick lambda each time the button is clicked.
               The assignment changes the stored message to "Clicked!". */
            onClick = {
                clickedState.value = "Clicked!"
            }
        ) {
            // This Text supplies the label displayed inside the button.
            Text("Click Me!")
        }

        /* This Text reads the current message and displays it in bold.
           When the stored message changes, Compose updates the displayed text. */
        Text(clickedState.value, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the content.
    MaterialTheme {
        ButtonExample()
    }
}