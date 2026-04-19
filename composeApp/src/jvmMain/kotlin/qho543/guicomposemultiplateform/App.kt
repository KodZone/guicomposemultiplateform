package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight

@Composable
fun TwoTextsStyled() {
    Column {
        Text(
            "Hello World!",
            color = Color.Red,
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.Serif
        )
        Text(
            "Welcome to Compose Multiplatform Development",
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun App() {
    MaterialTheme {
        TwoTextsStyled()
    }
}

