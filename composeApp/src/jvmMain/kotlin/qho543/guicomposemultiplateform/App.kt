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
    val nameState = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = nameState.value,
            singleLine = true,
            onValueChange = {
                nameState.value = it
            },
            label = { Text("Enter your name") }
        )

        Text("Hello ${nameState.value}!")
    }
}

@Composable
fun App() {
    MaterialTheme {
        BetterGreetingBox()
    }
}

