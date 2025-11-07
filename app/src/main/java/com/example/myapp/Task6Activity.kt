package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class Task6Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Task6Screen() } }
    }
}

@Composable
fun Task6Screen() {
    CircleTopRight()
    CircleCenterPurple()
}

@Composable
fun CircleTopRight() {
    Box(
        modifier = Modifier
            .size(240.dp, 120.dp)
            .background(Color.Black)
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Circle",
            modifier = Modifier
                .size(48.dp)
                .align(Alignment.TopEnd)
        )
    }
}

@Composable
fun CircleCenterPurple() {
    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF8A2BE2))
        )
    }
}


/* ==== Превью ==== */
@Preview(
    name = "Photo 1",
    device = "spec:parent=Galaxy Nexus,orientation=portrait",
    showSystemUi = true,
    showBackground = true
)
@Composable
fun Task6PreviewPhoto1() {
    MaterialTheme { CircleTopRight() }
}

@Preview(
    name = "Photo 2",
    device = "spec:parent=Galaxy Nexus,orientation=portrait",
    showSystemUi = true,
    showBackground = true
)
@Composable
fun Task6PreviewPhoto2() {
    MaterialTheme { CircleCenterPurple() }
}
