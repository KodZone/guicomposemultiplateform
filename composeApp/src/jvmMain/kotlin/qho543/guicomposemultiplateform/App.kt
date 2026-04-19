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
    val clickedState = remember { mutableStateOf("Not Clicked!") }

    Column {
        Button(
            onClick = {
                clickedState.value = "Clicked!"
            }
        ) {
            Text("Click Me!")
        }

        Text(clickedState.value, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun App() {
    MaterialTheme {
        ButtonExample()
    }
}

