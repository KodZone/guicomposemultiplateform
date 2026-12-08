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
    /* Store the text entered by the user, starting with an empty string.
       remember keeps the state object across recompositions. */
    val feetState = remember { mutableStateOf("") }

    /* toDoubleOrNull() tries to convert the input text to a number.
       The Elvis operator (?:) uses 0.0 if the input is empty or invalid. */
    val feetValue = feetState.value.toDoubleOrNull() ?: 0.0

    // Multiply by the approximate number of metres in one foot.
    val metres = feetValue * 0.305

    // Column places the input field above the conversion result.
    Column {
        OutlinedTextField(
            // Display the text currently stored in feetState.
            value = feetState.value,
            singleLine = true,

            /* onValueChange runs whenever the user edits the field.
               it contains the full updated text, which is stored in feetState. */
            onValueChange = {
                feetState.value = it
            },
            label = { Text("Enter feet") }
        )

        /* When feetState changes, Compose recomposes the affected UI.
           The conversion is recalculated and the result updates automatically. */
        Text("Metres: $metres")
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default styling for the converter.
    MaterialTheme {
        FeetConverter()
    }
}
