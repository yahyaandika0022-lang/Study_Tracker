
package com.dayflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DayFlowApp()
        }
    }
}

@Composable
fun DayFlowApp() {
    val background = Color(0xFFF5F6FA)
    val primary = Color(0xFF6558D3)

    MaterialTheme {
        Scaffold(
            containerColor = background,
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = { Text("⌂") },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Text("✓") },
                        label = { Text("Tasks") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Text("▦") },
                        label = { Text("Schedule") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Text("◉") },
                        label = { Text("Profile") }
                    )
                }
            }
        ) { padding ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item {
                    Text(
                        "DAYFLOW",
                        color = primary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "Good morning!",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Make today count.",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = primary,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp)
                        ) {
                            Text(
                                "YOUR DAILY PROGRESS",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 12.sp
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "0%",
                                color = Color.White,
                                fontSize = 38.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                "Let's get things done!",
                                color = Color.White
                            )
                        }
                    }
                }

                item {
                    Text(
                        "Overview",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OverviewCard("Tasks", "0", Modifier.weight(1f))
                        OverviewCard("Completed", "0", Modifier.weight(1f))
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OverviewCard("Deadlines", "0", Modifier.weight(1f))
                        OverviewCard("Schedule", "0", Modifier.weight(1f))
                    }
                }

                item {
                    Text(
                        "Today's activities",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text("No activities yet")
                            Text(
                                "Your daily schedule will appear here.",
                                color = Color.Gray,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun OverviewCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = Color.White,
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                value,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                title,
                color = Color.Gray,
                fontSize = 13.sp
            )
        }
    }
}
