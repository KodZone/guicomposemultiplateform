package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun MultiMessage(message: String, nTimes: Int, colour: Color = Color.Black) {
    Column {
        for (i in 1..nTimes) {
            Text(message, color = colour)
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        MultiMessage("Hello Compose World!", 3, Color.Blue)
    }
}