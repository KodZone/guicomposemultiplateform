package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/* message is the text to display, and nTimes is the number of repetitions.
   If the caller omits colour, it defaults to Color.Black. */
@Composable
fun MultiMessage(message: String, nTimes: Int, colour: Color = Color.Black) {
    // Column displays each copy on a separate line.
    Column {
        // The loop runs once for each number from 1 to nTimes, inclusive.
        for (i in 1..nTimes) {
            /* color is the name of the parameter in Compose's Text().
               colour is the value received by MultiMessage(). */
            Text(message, color = colour)
        }
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the content.
    MaterialTheme {
        // Displays "Hello Compose World!" three times in blue.
        MultiMessage("Hello Compose World!", 3, Color.Blue)
    }
}