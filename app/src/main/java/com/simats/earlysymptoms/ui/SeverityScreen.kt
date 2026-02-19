package com.simats.earlysymptoms.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeverityScreen(
    symptomName: String = "Headache",
    onBack: () -> Unit = {},
    onContinue: (Int) -> Unit = {}
) {
    var severity by remember { mutableIntStateOf(5) }
    val scrollState = rememberScrollState()
    val darkBlue = Color(0xFF4A80F0)

    val severityText = when (severity) {
        in 1..3 -> "Mild"
        in 4..6 -> "Moderate"
        else -> "Severe"
    }

    val severityColor = when (severity) {
        in 1..3 -> Color(0xFF4CAF50) // Green for Mild
        in 4..6 -> Color(0xFFFFC107) // Yellow for Moderate
        else -> Color(0xFFD32F2F)    // Red for Severe
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Rate Severity", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Step Indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                (1..7).forEach { step ->
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    step < 3 -> ButtonBlue
                                    step == 3 -> ButtonBlue
                                    else -> Color(0xFFE9E9E9)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (step < 3) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        } else {
                            Text(
                                text = step.toString(),
                                color = if (step == 3) Color.White else Color.Black,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    if (step < 7) {
                        Box(
                            modifier = Modifier
                                .height(1.dp)
                                .weight(1f)
                                .background(if (step < 3) ButtonBlue else Color(0xFFF0F0F0))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = symptomName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center, 
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "How severe is this symptom?",
                fontSize = 16.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = severity.toString(),
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Text(
                text = severityText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = severityColor
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Scale Labels
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("1", color = Color.Black, fontSize = 14.sp)
                Text("5", color = Color.Black, fontSize = 14.sp)
                Text("10", color = Color.Black, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Rating Selection
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                (1..10).forEach { rating ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (severity == rating) ButtonBlue else Color(0xFFF5F5F5))
                            .clickable { severity = rating },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = rating.toString(),
                            color = if (severity == rating) Color.White else Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Info Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF9F9F9)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "What does this mean?",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    InfoRow(color = Color(0xFF4CAF50), range = "1-3 Mild:", desc = "Noticeable but doesn\'t interfere with daily activities")
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoRow(color = Color(0xFFFFC107), range = "4-6 Moderate:", desc = "Affects some daily activities")
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoRow(color = Color(0xFFD32F2F), range = "7-10 Severe:", desc = "Significantly impacts daily life")
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { onContinue(severity) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
            ) {
                Text("Continue", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun InfoRow(color: Color, range: String, desc: String) {
    Row(verticalAlignment = Alignment.Top) {
        Text("• ", color = Color.Black)
        Text(
            text = range,
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = desc,
            color = Color.Black,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SeverityScreenPreview() {
    SeverityScreen()
}
