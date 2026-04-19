package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun FeetConverter() {
    val feetState = remember { mutableStateOf("") }

    val feetValue = feetState.value.toDoubleOrNull() ?: 0.0
    val metres = feetValue * 0.305

    Column {
        OutlinedTextField(
            value = feetState.value,
            singleLine = true,
            onValueChange = {
                feetState.value = it
            },
            label = { Text("Enter feet") }
        )

        Text("Metres: $metres")
    }
}

@Composable
fun App() {
    MaterialTheme {
        FeetConverter()
    }
}

