package com.example.myapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                //HelloScreen(name = "Анастасия")
                HelloScreen(name = null)
            }
        }
    }
}

@Composable
fun Hello(name: String?) {
    val text = if (name == null) "Имя не задано" else "Привет, $name!"
    Text(text = text)
}

@Composable
fun HelloScreen(name: String?) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Hello(name)
    }
}


// === Превью для проверки ===
@Preview(
    name = "portrait",
    device = "spec:parent=Galaxy Nexus,orientation=portrait",
    showSystemUi = true
)
@Composable
fun PortraitGreeting() {
    MaterialTheme {
        HelloScreen(null)
    }
}
