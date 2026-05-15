package com.example.myapplication.ui.screens.processing

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.ui.navigation.Screen
import kotlinx.coroutines.delay

@Composable
fun ProcessingScreen(navController: NavController) {
    var currentStep by remember { mutableIntStateOf(0) }
    val steps = listOf(
        "Measuring Bandwidth...",
        "Linear Regression Prediction...",
        "Decision Tree Level Selection...",
        "Autoencoder Compression...",
        "CNN Quality Validation...",
        "Preparing Cloud Upload..."
    )

    LaunchedEffect(Unit) {
        for (i in steps.indices) {
            currentStep = i
            delay(1500L)
        }
        navController.navigate(Screen.Results.route)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(80.dp),
            strokeWidth = 6.dp,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "AI Pipeline Processing",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        steps.forEachIndexed { index, step ->
            ProcessingStepItem(
                text = step,
                isActive = index == currentStep,
                isCompleted = index < currentStep
            )
        }
    }
}

@Composable
fun ProcessingStepItem(text: String, isActive: Boolean, isCompleted: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isCompleted) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32))
        } else if (isActive) {
            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
        } else {
            Box(modifier = Modifier.size(20.dp)) // Placeholder
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = text,
            color = if (isActive) MaterialTheme.colorScheme.primary else if (isCompleted) Color.Black else Color.Gray,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
            fontSize = 16.sp
        )
    }
}
