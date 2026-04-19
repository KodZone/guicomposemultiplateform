package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun TwoTextsRow() {
    Row {
        Text("Left   ")
        Text("Right")
    }
}

@Composable
fun App() {
    MaterialTheme {
        TwoTextsRow()
    }
}

