package com.prouserultra02.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProUserUltraApp()
        }
    }
}

@Composable
fun ProUserUltraApp() {
    var selectedTab by remember { mutableStateOf("Chats") }

    val purple = Color(0xFF9B5CFF)
    val black = Color(0xFF101014)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(black)
                .padding(20.dp)
        ) {
            Text(
                "ProUserUltra02",
                color = purple,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Welcome to your social world",
                color = Color.White,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            listOf("Chats", "Snaps", "Stories", "Music", "Profile")
                .forEach { tab ->
                    Button(
                        onClick = { selectedTab = tab },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedTab == tab)
                                purple else Color(0xFF29242F)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(tab, color = Color.White)
                    }
                }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                "$selectedTab screen",
                color = Color.White,
                fontSize = 22.sp
            )

            Text(
                "Your $selectedTab feature will appear here.",
                color = Color.LightGray,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
    }
}
