package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.sp

@Composable
fun FavouriteLanguageBox() {
    val languageState = remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = languageState.value,
            singleLine = true,
            onValueChange = {
                languageState.value = it
            },
            label = { Text("Enter your favourite programming language") }
        )

        Text(
            text = "Your favourite programming language is ${languageState.value}",
            fontSize = 24.sp
        )
    }
}

@Composable
fun App() {
    MaterialTheme {
        FavouriteLanguageBox()
    }
}

