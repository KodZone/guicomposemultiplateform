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
    val nameState = remember { mutableStateOf("") }
    val greetingState = remember { mutableStateOf("Greeting will appear here") }

    Column {
        OutlinedTextField(
            value = nameState.value,
            singleLine = true,
            onValueChange = { nameState.value = it },
            label = { Text("Enter your name") }
        )

        Button(
            onClick = {
                greetingState.value = "Hello ${nameState.value}!"
            }
        ) {
            Text("Show Greeting")
        }

        Text(
            greetingState.value,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun App() {
    MaterialTheme {
        GreetingApp()
    }
}

