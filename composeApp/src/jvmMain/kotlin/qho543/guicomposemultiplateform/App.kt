package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun StyledTextsColumn() {
    Column {
        Text(
            text = "Hello Class of QHO543",
            color = Color.Red,
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontSize = 24.sp
        )

        Text(
            text = "Solent University",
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
        StyledTextsColumn()
    }
}

