package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// TwoTextsStyled() is a custom composable that displays two styled messages.
@Composable
fun TwoTextsStyled() {
    // Column places the first message above the second.
    Column {
        /* The first message is red, italic and 30 sp in size.
           sp means scale-independent pixels, a unit used for text size. */
        Text(
            "Hello World!",
            color = Color.Red,
            fontStyle = FontStyle.Italic,
            fontSize = 30.sp
        )

        // fontWeight makes the second message bold.
        Text(
            "Welcome to Compose Multiplatform Development",
            fontWeight = FontWeight.Bold
        )
    }
}

// App() defines the content displayed inside the window.
@Composable
fun App() {
    /* MaterialTheme provides default colours and text styles.
       Each Text can override individual settings, such as its colour or size. */
    MaterialTheme {
        TwoTextsStyled()
    }
}