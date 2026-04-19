package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun CounterBox() {
    val counterState = remember { mutableStateOf(0) }

    Column {
        Text(
            text = "Counter: ${counterState.value}",
            color = Color.Red,
            fontSize = 32.sp
        )

        Button(
            onClick = {
                counterState.value = counterState.value + 1
            }
        ) {
            Text("Increase Counter")
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        CounterBox()
    }
}

