package com.example.myapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Task10Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { AuthScreen() } }
    }
}

private enum class AuthMode { Login, Register }

@Composable
fun AuthScreen() {
    var mode by rememberSaveable { mutableStateOf(AuthMode.Login) }

    var savedEmail by rememberSaveable { mutableStateOf<String?>(null) }
    var savedPassword by rememberSaveable { mutableStateOf<String?>(null) }

    val onRegister: (String, String) -> Unit = { email, pass ->
        savedEmail = email; savedPassword = pass
    }
    val onLogin: (String, String) -> Boolean = { email, pass ->
        savedEmail != null && email == savedEmail && pass == savedPassword
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        if (mode == AuthMode.Login) {
            LoginForm(
                onLogin = onLogin,
                onNavigateToRegister = { mode = AuthMode.Register }
            )
        } else {
            RegisterForm(
                onRegister = {
                    onRegister(it.first, it.second)
                    mode = AuthMode.Login
                },
                onNavigateToLogin = { mode = AuthMode.Login }
            )
        }
    }
}

@Composable
private fun LoginForm(
    onLogin: (String, String) -> Boolean,
    onNavigateToRegister: () -> Unit
) {
    val ctx = LocalContext.current
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hello Again!", fontSize = 28.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Text("Welcome Back you’ve been missed", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))

        // Поля уже и с закруглёнными углами
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Enter Email") },
            singleLine = true,
            modifier = Modifier
                .width(300.dp),
            shape = RoundedCornerShape(12.dp)
        )

        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            modifier = Modifier
                .width(300.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = null
                    )
                }
            },
            shape = RoundedCornerShape(12.dp)
        )

        TextButton(onClick = { Toast.makeText(ctx, "Forgot Password? (demo)", Toast.LENGTH_SHORT).show() }) {
            Text("Forgot Password?")
        }

        Button(
            onClick = {
                when {
                    email.isBlank() || password.isBlank() ->
                        Toast.makeText(ctx, "Введите email и пароль", Toast.LENGTH_SHORT).show()
                    onLogin(email, password) ->
                        Toast.makeText(ctx, "Вход выполнен", Toast.LENGTH_SHORT).show()
                    else ->
                        Toast.makeText(ctx, "Неверные данные", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .width(300.dp)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) { Text("Log In") }

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Don’t have an account? ")
            TextButton(onClick = onNavigateToRegister) {
                Text("Sign Up", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun RegisterForm(
    onRegister: (Pair<String, String>) -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val ctx = LocalContext.current
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome!", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Register an account with Us", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        listOf(
            "First name" to firstName,
            "Last name" to lastName,
            "Enter Email" to email
        ).forEachIndexed { index, (label, value) ->
            OutlinedTextField(
                value = value,
                onValueChange = {
                    when (index) {
                        0 -> firstName = it
                        1 -> lastName = it
                        2 -> email = it
                    }
                },
                label = { Text(label) },
                singleLine = true,
                modifier = Modifier.width(300.dp),
                shape = RoundedCornerShape(12.dp)
            )
        }

        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            modifier = Modifier.width(300.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = null
                    )
                }
            },
            shape = RoundedCornerShape(12.dp)
        )

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank() || firstName.isBlank() || lastName.isBlank()) {
                    Toast.makeText(ctx, "Заполните все поля", Toast.LENGTH_SHORT).show()
                } else {
                    onRegister(email to password)
                    Toast.makeText(ctx, "Регистрация успешна! Теперь войдите", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .width(300.dp)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) { Text("Register") }

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Already have an account? ")
            TextButton(onClick = onNavigateToLogin) {
                Text("Login", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewLogin() { MaterialTheme { LoginForm(onLogin = { _, _ -> true }, onNavigateToRegister = {}) } }

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewRegister() { MaterialTheme { RegisterForm(onRegister = {}, onNavigateToLogin = {}) } }
