package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class Task2Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                HelloScreen2("Анастасия")
            }
        }
    }
}

@Composable
fun Hello2(name: String?) {
    val text = if (name == null) "Имя не задано" else "Привет, $name!"
    Text(text = text)
}

@Composable
fun HelloScreen2(name: String?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Hello2(name)
    }
}

@Preview(
    name = "portrait",
    device = "spec:parent=Galaxy Nexus,orientation=portrait",
    showSystemUi = true
)
@Composable
fun PortraitPreview2() {
    MaterialTheme {
        HelloScreen2("Анастасия")
    }
}

@Preview(
    name = "landscape",
    device = "spec:parent=Galaxy Nexus,orientation=landscape",
    showSystemUi = true
)
@Composable
fun LandscapePreview2() {
    MaterialTheme {
        HelloScreen2("Анастасия")
    }
}

@Preview(
    name = "round",
    device = "spec:parent=Galaxy Nexus",
    showSystemUi = true,
    widthDp = 200,
    heightDp = 200,
    showBackground = true
)
@Composable
fun RoundPreview2() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape)
                .background(Color.Yellow),
            contentAlignment = Alignment.Center
        ) {
            Hello2("Анастасия")
        }
    }
}
