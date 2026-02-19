package com.simats.earlysymptoms.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.earlysymptoms.ui.theme.ButtonBlue

data class AnalysisResult(
    val condition: String,
    val probability: Int,
    val description: String,
    val riskLevel: String,
    val keyFindings: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalysisResultScreen(
    result: AnalysisResult,
    onBack: () -> Unit = {},
    onConsultDoctor: () -> Unit = {},
    onSaveReport: () -> Unit = {},
    onShareResults: () -> Unit = {},
    onBottomNavClick: (String) -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val darkBlue = Color(0xFF4A80F0)

    val riskColor = when(result.riskLevel) {
        "Low Risk" -> Color(0xFF38A169)
        "Medium Risk" -> Color(0xFFDD6B20)
        else -> Color(0xFFC53030)
    }
    val riskBackgroundColor = riskColor.copy(alpha = 0.1f)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Analysis Results", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Color.Black)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Handle bookmark */ }) {
                        Icon(Icons.Outlined.BookmarkBorder, contentDescription = "Bookmark", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            BottomNavigationBar(selectedItem = "Symptoms", onItemSelected = onBottomNavClick)
        },
        containerColor = Color(0xFFF8F9FA) 
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Risk Chip
            Surface(
                shape = CircleShape,
                color = riskBackgroundColor,
            ) {
                Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = riskColor, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(result.riskLevel, color = riskColor, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))

            // Main Condition Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(result.condition, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = result.description,
                        textAlign = TextAlign.Center,
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Key Findings Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Key Findings", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(16.dp))
                    result.keyFindings.forEach {
                        Text("• $it", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action buttons
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                ActionCard(
                    icon = Icons.Default.LocalHospital, 
                    text = "Consult Doctor", 
                    modifier = Modifier.fillMaxWidth(0.6f), 
                    onClick = onConsultDoctor
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Main buttons
            Button(
                onClick = onSaveReport,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
            ) {
                Text("Save Report", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onShareResults,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp, brush = SolidColor(Color.Gray))
            ) {
                Icon(Icons.Default.Share, contentDescription = null, tint = darkBlue, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Share Results", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = darkBlue)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ActionCard(icon: ImageVector, text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(ButtonBlue.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = ButtonBlue, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text, fontWeight = FontWeight.SemiBold, color = Color.Black)
        }
    }
}

@Composable
fun BottomNavigationBar(selectedItem: String, onItemSelected: (String) -> Unit) {
    val items = listOf("Home", "Symptoms", "Reports", "Profile")
    val icons = listOf(Icons.Default.Home, Icons.Default.MedicalServices, Icons.Default.Article, Icons.Default.Person)

    NavigationBar(containerColor = Color.White) {
        items.forEachIndexed { index, screen ->
            NavigationBarItem(
                icon = { Icon(icons[index], contentDescription = screen) },
                label = { Text(screen, fontWeight = FontWeight.SemiBold) },
                selected = screen == selectedItem,
                onClick = { onItemSelected(screen) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ButtonBlue,
                    selectedTextColor = ButtonBlue,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = ButtonBlue.copy(alpha = 0.1f)
                )
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AnalysisResultScreenPreview() {
    AnalysisResultScreen(
        result = AnalysisResult(
            condition = "Common Cold",
            probability = 78,
            description = "A viral infection of your nose and throat (upper respiratory tract). It\'s usually harmless, although it might not feel that way.",
            riskLevel = "Low Risk",
            keyFindings = listOf(
                "Symptoms consistent with viral upper respiratory infection",
                "No indicators of bacterial infection",
                "Duration and severity within normal range",
                "Self-care measures recommended"
            )
        )
    )
}
