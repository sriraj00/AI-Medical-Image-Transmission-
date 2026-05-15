package com.example.myapplication.ui.screens.results

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.navigation.Screen
import com.example.myapplication.ui.screens.upload.MedicalImageViewModel
import com.example.myapplication.ui.screens.upload.UploadUiState
import com.example.myapplication.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(navController: NavController, viewModel: MedicalImageViewModel) {
    val uiState = viewModel.uiState
    val metrics = (uiState as? UploadUiState.Success)?.response?.pipelineResults

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AddBox, contentDescription = null, tint = BrandBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "MedStream",
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = BrandBlue,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(Color.LightGray),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp))
                
                // Success Header
                SuccessHeader()
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Storage Reduction Card
                StorageReductionCard(percentage = metrics?.compressionPercentage?.toString() ?: "98.2")
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Mini Metrics Row
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    MiniMetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.VerifiedUser,
                        label = "QUALITY SCORE",
                        value = "0.992 SSIM"
                    )
                    MiniMetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Timer,
                        label = "EST. TRANSFER TIME",
                        value = "-45 sec"
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // AI Optimization Metrics Table
                AnalyticsTable(metrics)
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // File Details
                FileDetailsCard()
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Bottom Actions
                Button(
                    onClick = { /* TODO */ },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBlue)
                ) {
                    Icon(Icons.Default.Compare, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("View Comparison", fontWeight = FontWeight.Bold)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                OutlinedButton(
                    onClick = { /* TODO */ },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null, tint = Color.DarkGray)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share with Doctor", color = Color.DarkGray, fontWeight = FontWeight.Bold)
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                TextButton(onClick = { navController.navigate(Screen.Dashboard.route) }) {
                    Text("Back to Dashboard", color = Color.Gray)
                }
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun SuccessHeader() {
    Surface(
        color = Color(0xFFE8F5E9),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFF2E7D32), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Upload & Optimization\nSuccessful",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20),
                textAlign = TextAlign.Center,
                lineHeight = 26.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "AI processing is complete and saved\nto the patient record.",
                fontSize = 14.sp,
                color = Color(0xFF2E7D32),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun StorageReductionCard(percentage: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BrandBlue)
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "$percentage%",
                fontSize = 56.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "STORAGE REDUCTION ACHIEVED",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.8f),
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
fun MiniMetricCard(modifier: Modifier, icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = BrandBlue, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}

@Composable
fun AnalyticsTable(metrics: com.example.myapplication.network.PipelineResults?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF1F3F4))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Assessment, contentDescription = null, tint = BrandBlue, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("AI Optimization Metrics", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                MetricRow("Bandwidth", metrics?.predictedBandwidth ?: "Medium")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Speed", "${metrics?.predictedSpeedMbps ?: 7.92} Mbps")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Strategy", metrics?.compressionStrategy ?: "Medium Compression")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Compression", "${metrics?.compressionPercentage ?: 30.0}%")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Ratio", metrics?.compressionRatio?.toString() ?: "0.85")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Quality Score", "${metrics?.qualityScore ?: 1.0}/100")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Quality Status", metrics?.qualityStatus ?: "Acceptable")
                HorizontalDivider(color = Color(0xFFF1F3F4))
                MetricRow("Time Saved", "-${metrics?.uploadTimeSavedSeconds ?: 0.0}s")
            }
        }
    }
}

@Composable
fun MetricRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, fontSize = 14.sp)
        Text(value, fontWeight = FontWeight.Medium, color = Color.Black, fontSize = 14.sp)
    }
}

@Composable
fun FileDetailsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.FolderOpen, contentDescription = null, tint = BrandBlue, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("File Details", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                DetailRow("Patient ID", "PT-8924-A")
                DetailRow("Modality", "MRI Scan")
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Comparison Bars
                Surface(
                    color = Color(0xFFF8F9FA),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        ComparisonBar("Original Size", "120.0 MB", 1f, Color.Red)
                        Spacer(modifier = Modifier.height(16.dp))
                        ComparisonBar("Optimized Size", "2.4 MB", 0.02f, SuccessGreen)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, fontSize = 14.sp)
        Text(value, fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 14.sp)
    }
}

@Composable
fun ComparisonBar(label: String, size: String, progress: Float, color: Color) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            Text(size, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = Color.LightGray.copy(alpha = 0.2f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ResultsScreenPreview() {
    MyApplicationTheme {
        ResultsScreen(rememberNavController(), androidx.lifecycle.viewmodel.compose.viewModel())
    }
}
