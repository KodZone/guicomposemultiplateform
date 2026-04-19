package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun StyledTextsRow() {
    Row {
        Text(
            text = "Hello",
            color = Color.Red,
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontSize = 24.sp
        )

        Text(
            text = "Compose",
            color = Color.Blue,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp
        )
    }
}

@Composable
fun App() {
    MaterialTheme {
        StyledTextsRow()
    }
}
