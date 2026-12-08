package qho543.guicomposemultiplateform

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation

@Composable
fun LoginBox() {
    /* Store the current text in each input field.
       remember keeps the state objects across recompositions. */
    val usernameState = remember { mutableStateOf("") }
    val passwordState = remember { mutableStateOf("") }

    /* loggedInState controls which part of the interface is displayed.
       errorState holds the message shown after a failed login attempt. */
    val loggedInState = remember { mutableStateOf(false) }
    val errorState = remember { mutableStateOf("") }

    // Column places the visible components one below another.
    Column {
        if (loggedInState.value) {
            // Show the login confirmation and the Logout button.
            Text("Logged in as Admin")

            Button(onClick = {
                /* Return to the login form by setting loggedInState to false.
                   Clear both input fields and any stored error message. */
                loggedInState.value = false
                usernameState.value = ""
                passwordState.value = ""
                errorState.value = ""
            }) {
                Text("Logout")
            }
        } else {
            // Show the login form when the user is logged out.
            OutlinedTextField(
                value = usernameState.value,
                singleLine = true,

                /* onValueChange runs whenever the user edits the field.
                   it contains the full updated text. */
                onValueChange = { usernameState.value = it },
                label = { Text("Username") }
            )

            OutlinedTextField(
                value = passwordState.value,
                singleLine = true,
                onValueChange = { passwordState.value = it },
                label = { Text("Password") },

                /* Mask the password characters displayed on screen.
                   passwordState still holds the text entered by the user. */
                visualTransformation = PasswordVisualTransformation()
            )

            Button(onClick = {
                /* Compare both fields with the hard-coded demo credentials.
                   The && operator requires both case-sensitive comparisons to match. */
                if (usernameState.value == "Admin" && passwordState.value == "Admin123") {
                    // Compose switches to the logged-in view when this state changes.
                    loggedInState.value = true
                    errorState.value = ""
                } else {
                    // Store the error message so Compose can display it below the button.
                    errorState.value = "Invalid username or password"
                }
            }) {
                Text("Login")
            }

            // Display the error in red when errorState contains a message.
            if (errorState.value.isNotEmpty()) {
                Text(errorState.value, color = Color.Red)
            }
        }
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default colours and text styles for the interface.
    MaterialTheme {
        LoginBox()
    }
}
