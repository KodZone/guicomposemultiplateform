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

    Column {
        if (!loggedInState.value) {
            // Show the login form while the user is logged out.
            OutlinedTextField(
                value = usernameState.value,
                singleLine = true,

                /* onValueChange runs whenever the user edits the field.
                   The implicit parameter it contains the full updated text. */
                onValueChange = { usernameState.value = it },
                label = { Text("Username") }
            )

            OutlinedTextField(
                value = passwordState.value,
                singleLine = true,
                onValueChange = { passwordState.value = it },
                label = { Text("Password") },

                // Mask the password characters displayed on screen.
                visualTransformation = PasswordVisualTransformation()
            )

            Button(onClick = {
                /* Compare the entered details with the demo credentials.
                   The && operator requires both comparisons to be true. */
                if (usernameState.value == "Admin" && passwordState.value == "Admin123") {
                    // Changing this state makes Compose display the else branch.
                    loggedInState.value = true
                    errorState.value = ""
                } else {
                    errorState.value = "Invalid username or password"
                }
            }) {
                Text("Login")
            }

            // Show the error in red when there is a message to display.
            if (errorState.value.isNotEmpty()) {
                Text(errorState.value, color = Color.Red)
            }
        } else {
            // Show the confirmation and Logout button after a successful login.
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
        }
    }
}

@Composable
fun App() {
    // MaterialTheme provides the default colours and text styles.
    MaterialTheme {
        LoginBox()
    }
}