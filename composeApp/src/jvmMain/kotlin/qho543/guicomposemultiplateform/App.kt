package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// TwoTextsRow() is a custom composable that groups two Text elements.
@Composable
fun TwoTextsRow() {
    /* Row arranges its contents horizontally.
       In this example, the first Text appears to the left of the second. */
    Row {
        // The three spaces after "Left" create a visible gap.
        Text("Left   ")
        Text("Right")
    }
}

// App() defines the content displayed inside the window.
@Composable
fun App() {
    /* MaterialTheme provides default colours and text styles
       for the components inside this block. */
    MaterialTheme {
        // Calling TwoTextsRow() displays both labels side by side.
        TwoTextsRow()
    }
}

