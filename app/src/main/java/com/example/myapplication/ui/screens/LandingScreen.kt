package com.example.myapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Monitor
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.navigation.Screen
import com.example.myapplication.ui.theme.*

@Composable
fun LandingScreen(navController: NavController) {
    Scaffold(
        topBar = { LandingTopBar(navController) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item { HeroSection(navController) }
            item { OptimizationVisual() }
            item { EngineeredForExtremes() }
            item { FeaturesSection() }
            item { StatsSection() }
            item { CTASection(navController) }
            item { FooterSection() }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LandingTopBar(navController: NavController) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Placeholder for MedStream Logo
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(BrandBlue, CircleShape)
                )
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
            IconButton(onClick = { navController.navigate(Screen.Login.route) }) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color.Black, CircleShape)
                )
            }
        }
    )
}

@Composable
fun HeroSection(navController: NavController) {
    Column(
        modifier = Modifier
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = BrandLightBlue,
            shape = RoundedCornerShape(50),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Box(modifier = Modifier.size(12.dp).background(BrandBlue, CircleShape))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "AI-Powered Optimization for Rural Connectivity",
                    fontSize = 12.sp,
                    color = BrandBlue
                )
            }
        }

        Text(
            text = "Fast & Reliable\nMedical Image\nSharing for\nRural\nHealthcare",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 42.sp,
                lineHeight = 48.sp,
                textAlign = TextAlign.Center
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Bridge the diagnostic gap with our intelligent DICOM optimization. Transmit high-fidelity clinical images over 2G/3G connections without losing critical detail.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { navController.navigate(Screen.Login.route) },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandBlue)
        ) {
            Icon(Icons.Default.Upload, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Upload Image", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { /* TODO */ },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(8.dp),
            border = ButtonDefaults.outlinedButtonBorder.copy(width = 0.5.dp)
        ) {
            Text("Learn More", color = Color.Black)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Social proof placeholder
        Row(verticalAlignment = Alignment.CenterVertically) {
            Row {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(Color.LightGray)
                    )
                    if (it < 2) Spacer(modifier = Modifier.width((-8).dp))
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Trusted by 500+ clinics across rural East Africa",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun OptimizationVisual() {
    Box(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
            .height(400.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.LightGray) // Placeholder for landscape image
    ) {
        // Overlay Card
        Card(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(24.dp)
                .fillMaxWidth(0.9f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(32.dp).background(BrandLightBlue, RoundedCornerShape(8.dp)))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Optimizing...", fontWeight = FontWeight.Bold)
                        Text("Chest X-ray (DICOM)", fontSize = 12.sp, color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Surface(color = SuccessGreen.copy(alpha = 0.1f), shape = RoundedCornerShape(4.dp)) {
                        Text("Active", color = SuccessGreen, fontSize = 10.sp, modifier = Modifier.padding(4.dp))
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = { 0.7f },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = BrandBlue,
                    trackColor = BrandLightBlue
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("DICOM LOSSLESS - 85% COMPRESSED", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Using AI to preserve clinically relevant areas at 10 bit depth.", fontSize = 10.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun EngineeredForExtremes() {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Engineered for\nExtremes",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Our technology adapts to local environment, ensuring that high-quality diagnostic data reaches specialists regardless of your infrastructure.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = Color.Gray
        )
    }
}

@Composable
fun FeaturesSection() {
    Column(modifier = Modifier.padding(24.dp)) {
        FeatureItem(
            icon = Icons.Default.VpnKey,
            title = "Lossless-Adaptive Compression",
            description = "Our proprietary AI identifies regions of clinical interest (ROIs) to maintain maximum fidelity while aggressively compressing non-critical background data."
        )
        // Placeholder for the technical visual
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SectionDark)
        )
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = BrandBlue),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.CloudOff, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("Offline First", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Capture images locally. Our system queues and intelligently syncs whenever a connection becomes available.",
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        FeatureItemSimple(
            icon = Icons.Default.Lock,
            iconColor = SuccessGreen,
            title = "HIPAA Compliant",
            description = "End-to-end encryption for every patient link across the network."
        )

        Spacer(modifier = Modifier.height(24.dp))

        FeatureItemSimple(
            icon = Icons.Default.Monitor,
            iconColor = Color.Black,
            title = "Universal Viewer",
            description = "Specialists can view DICOM images on any device (tablet, mobile, or desktop) without installing heavy software."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Icon(Icons.Default.Monitor, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(32.dp))
            Icon(Icons.Default.Monitor, contentDescription = null, modifier = Modifier.size(24.dp))
        }
    }
}

@Composable
fun FeatureItem(icon: ImageVector, title: String, description: String) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Icon(icon, contentDescription = null, tint = BrandBlue)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = description, color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun FeatureItemSimple(icon: ImageVector, iconColor: Color, title: String, description: String) {
    Column {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(iconColor.copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = iconColor)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = description, color = Color.Gray)
    }
}

@Composable
fun StatsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SectionDark)
            .padding(48.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            StatItem(modifier = Modifier.weight(1f), value = "95%", label = "BANDWIDTH REDUCTION")
            StatItem(modifier = Modifier.weight(1f), value = "2.4s", label = "AVG. UPLOAD")
        }
        Spacer(modifier = Modifier.height(32.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            StatItem(modifier = Modifier.weight(1f), value = "1.2M", label = "IMAGES SHARED")
            StatItem(modifier = Modifier.weight(1f), value = "14k", label = "LIVES IMPACTED")
        }
    }
}

@Composable
fun StatItem(modifier: Modifier, value: String, label: String) {
    Column(modifier = modifier) {
        Text(text = value, color = SuccessGreen, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text(text = label, color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CTASection(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(BrandBlueSecondary)
            .padding(48.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Ready to\nempower\nyour clinic?",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 36.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Join the network of rural healthcare providers delivering world-class diagnostics in any condition.",
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate(Screen.Register.route) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Get Started Free", color = BrandBlue)
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = { navController.navigate(Screen.Login.route) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(8.dp),
                border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp, brush = androidx.compose.ui.graphics.SolidColor(Color.White))
            ) {
                Text("Schedule Demo", color = Color.White)
            }
        }
    }
}

@Composable
fun FooterSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SectionDarker)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(20.dp).background(Color.White, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Text("MedStream", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(32.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            FooterLink("Privacy Policy")
            FooterLink("Terms of Service")
            FooterLink("Contact Us")
            FooterLink("Relief Support")
        }
        Spacer(modifier = Modifier.height(32.dp))
        Row {
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.Gray) // Placeholder for social
            Spacer(modifier = Modifier.width(24.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.Gray) // Placeholder for social
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "© 2024 MedStream Technologies. All rights reserved.",
            color = Color.Gray,
            fontSize = 10.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        FloatingActionButton(
            onClick = { /* TODO */ },
            containerColor = BrandBlue,
            contentColor = Color.White,
            shape = CircleShape,
            modifier = Modifier.size(48.dp).align(Alignment.End)
        ) {
            Icon(Icons.Default.Upload, contentDescription = null)
        }
    }
}

@Composable
fun FooterLink(text: String) {
    Text(text = text, color = Color.Gray, fontSize = 10.sp)
}

@Preview(showBackground = true)
@Composable
fun LandingScreenPreview() {
    MyApplicationTheme {
        LandingScreen(navController = rememberNavController())
    }
}
