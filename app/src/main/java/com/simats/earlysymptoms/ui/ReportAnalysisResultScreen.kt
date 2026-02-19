package com.simats.earlysymptoms.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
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
import com.simats.earlysymptoms.ui.theme.ButtonBlue

data class DiseasePrediction(
    val disease: String,
    val probability: Int,
    val severity: String, // Low, Moderate, High
    val recommendation: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportAnalysisResultScreen(
    prediction: DiseasePrediction = DiseasePrediction(
        disease = "Mild Viral Infection",
        probability = 85,
        severity = "Moderate",
        recommendation = "Maintain hydration and monitor temperature. Consult a physician if symptoms persist beyond 3 days."
    ),
    onBack: () -> Unit = {},
    onSaveToHistory: (DiseasePrediction) -> Unit = {},
    onConsultDoctor: () -> Unit = {},
    onBottomNavClick: (String) -> Unit = {}
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Analysis Result", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            BottomNavigationBar(selectedItem = "Reports", onItemSelected = onBottomNavClick)
        },
        containerColor = Color(0xFFF8F9FA)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Diagnosis Card
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(ButtonBlue.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.MedicalServices,
                            contentDescription = null,
                            tint = ButtonBlue,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    Text(
                        "Potential Condition",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    
                    Text(
                        prediction.disease,
                        fontWeight = FontWeight.Black,
                        fontSize = 26.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PredictionStat(label = "Confidence", value = "${prediction.probability}%", color = ButtonBlue)
                        Spacer(modifier = Modifier.width(32.dp))
                        PredictionStat(
                            label = "Severity", 
                            value = prediction.severity, 
                            color = when(prediction.severity) {
                                "High" -> Color(0xFFF44336)
                                "Moderate" -> Color(0xFFFF9800)
                                else -> Color(0xFF4CAF50)
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Analysis Details Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Recommendation", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        prediction.recommendation,
                        color = Color.DarkGray,
                        fontSize = 15.sp,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            // Key Indicators Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Report Indicators", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    IndicatorRow("WBC Count", "11,500 /μL", true)
                    Spacer(modifier = Modifier.height(16.dp))
                    IndicatorRow("Hemoglobin", "14.2 g/dL", false)
                    Spacer(modifier = Modifier.height(16.dp))
                    IndicatorRow("CRP Level", "12 mg/L", true)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Action Buttons
            Button(
                onClick = { onSaveToHistory(prediction) },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue)
            ) {
                Text("Save Analysis to History", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onConsultDoctor,
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, ButtonBlue)
            ) {
                Icon(Icons.Default.PersonSearch, contentDescription = null, tint = ButtonBlue)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Consult Doctor", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun PredictionStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = color, fontWeight = FontWeight.Black, fontSize = 20.sp)
        Text(label, color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun IndicatorRow(label: String, value: String, isAbnormal: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color.DarkGray, fontSize = 15.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                value, 
                fontWeight = FontWeight.Bold, 
                fontSize = 15.sp, 
                color = if(isAbnormal) Color(0xFFF44336) else Color.Black
            )
            if(isAbnormal) {
                Icon(Icons.Default.ArrowUpward, contentDescription = null, tint = Color(0xFFF44336), modifier = Modifier.size(14.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReportAnalysisResultScreenPreview() {
    ReportAnalysisResultScreen()
}
