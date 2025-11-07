package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Task8Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                WaterTracker()
            }
        }
    }
}

@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable { mutableStateOf(0) }   // количество воды за день (мл)
    var streakDays by rememberSaveable { mutableStateOf(0) }   // количество дней подряд >= 1500 мл

    val primaryColor = Color(0xFF35507A)
    val secondaryColor = Color(0xFF5B6677)
    val buttonTextColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { waterCount += 250 },
            colors = ButtonDefaults.buttonColors(
                containerColor = primaryColor,
                contentColor = buttonTextColor
            )
        ) {
            Text(
                text = "+250 мл",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (waterCount >= 1500) {
                    streakDays += 1
                } else {
                    streakDays = 0
                }
                waterCount = 0
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF607D8B),
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Завершить день",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        //количество успешных дней подряд
        Text(
            text = "Дней подряд ≥ 1500 мл: $streakDays",
            fontSize = 14.sp,
            color = secondaryColor
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WaterTrackerPreview() {
    MaterialTheme {
        WaterTracker()
    }
}
