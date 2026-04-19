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
    val usernameState = remember { mutableStateOf("") }
    val passwordState = remember { mutableStateOf("") }
    val loggedInState = remember { mutableStateOf(false) }
    val errorState = remember { mutableStateOf("") }

    Column {
        if (loggedInState.value) {
            Text("Logged in as Admin")

            Button(onClick = {
                loggedInState.value = false
                usernameState.value = ""
                passwordState.value = ""
                errorState.value = ""
            }) {
                Text("Logout")
            }
        } else {
            OutlinedTextField(
                value = usernameState.value,
                singleLine = true,
                onValueChange = { usernameState.value = it },
                label = { Text("Username") }
            )

            OutlinedTextField(
                value = passwordState.value,
                singleLine = true,
                onValueChange = { passwordState.value = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation()
            )

            Button(onClick = {
                if (usernameState.value == "Admin" && passwordState.value == "Admin123") {
                    loggedInState.value = true
                    errorState.value = ""
                } else {
                    errorState.value = "Invalid username or password"
                }
            }) {
                Text("Login")
            }

            if (errorState.value.isNotEmpty()) {
                Text(errorState.value, color = Color.Red)
            }
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        LoginBox()
    }
}
