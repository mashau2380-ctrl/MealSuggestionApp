package com.example.mealsuggestionapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuDefaults.outlinedTextFieldColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mealsuggestionapp.ui.theme.MealSuggestionAppTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MealSuggestionAppTheme {

                    val timeofday = arrayOf(
                        "Morning", "Mid morning", "Afternoon",
                        "Afternoon Snack", "Dinner", "After dinner"
                    )
                    val mealdisplay = arrayOf(
                        "Scrambled Eggs, whole-grain toast & juice",
                        "Greek yogurt, berries & granola",
                        "Bunny chow, curry, sandwich",
                        "Naartjies, marula nuts",
                        "Steak, pap, stew",
                        "Ice cream, cake, donut"
                    )

                    var usertimeofday by remember { mutableStateOf("") }
                    var result by remember { mutableStateOf("") }


                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(Color(0xFFF5F7FA), Color(0xFFE4ECF7))
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                "Meal Suggestion App",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    color = Color(0xFF1E3A8A),
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(top = 32.dp, bottom = 40.dp)
                            )

                            OutlinedTextField(
                                value = usertimeofday,
                                onValueChange = { text -> usertimeofday = text },
                                label = { Text("Enter time of day") },
                                modifier = Modifier.fillMaxWidth(),
                                colors = outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF1E3A8A),
                                    unfocusedBorderColor = Color.Gray,
                                    focusedLabelColor = Color(0xFF1E3A8A),
                                    unfocusedLabelColor = Color.DarkGray,
                                    cursorColor = Color(0xFF1E3A8A),
                                )
                            )

                            Row(
                                modifier = Modifier
                                    .padding(top = 24.dp)
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Button(
                                    onClick = {
                                        if (usertimeofday in timeofday) {
                                            result = mealdisplay[timeofday.indexOf(usertimeofday)]
                                        } else {
                                            result = "Error! Please enter a valid time."
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB))
                                ) {
                                    Text("Suggest", color = Color.White)
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Button(
                                    onClick = { usertimeofday = ""; result = "" },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B7280))
                                ) {
                                    Text("Reset", color = Color.White)
                                }
                            }

                            Text(
                                "Suggestion: $result",
                                modifier = Modifier.padding(top = 32.dp),
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = Color(0xFF111827),
                                    fontWeight = FontWeight.Medium
                                )
                            )
                        }
                    }
                }

                }
            }



}



