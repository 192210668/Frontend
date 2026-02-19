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
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.earlysymptoms.ui.theme.ButtonBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewInputScreen(
    affectedAreas: String = "Head, Chest",
    symptoms: String = "Headache (6/10), Cough (4/10)",
    severity: String = "5/10 - Moderate",
    duration: String = "1-3 days",
    additionalInfo: String = "Fever: No, Medication: Yes",
    onBack: () -> Unit = {},
    onEdit: (String) -> Unit = {},
    onAnalyze: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val darkBlue = Color(0xFF4A80F0)
    val noteBackground = Color(0xFFFFF9EE)
    val noteText = Color(0xFFB0712E)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Review Your Input", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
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
                                    step < 6 -> ButtonBlue
                                    step == 6 -> ButtonBlue
                                    else -> Color(0xFFE9E9E9)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (step < 6) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        } else {
                            Text(
                                text = step.toString(),
                                color = if (step == 6) Color.White else Color.Black,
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
                                .background(if (step < 6) ButtonBlue else Color(0xFFF0F0F0))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Please review your information before we analyze your symptoms",
                fontSize = 15.sp,
                color = Color.Black.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Review Items
            ReviewItem(
                icon = Icons.Default.LocationOn,
                title = "Affected Areas",
                content = affectedAreas,
                onEditClick = { onEdit("affected_areas") }
            )
            
            ReviewItem(
                icon = Icons.Default.Vibration, // Nearest to vital signs icon
                title = "Symptoms",
                content = symptoms,
                onEditClick = { onEdit("symptoms") }
            )

            ReviewItem(
                icon = Icons.Default.Speed,
                title = "Average Severity",
                content = severity,
                onEditClick = { onEdit("severity") }
            )

            ReviewItem(
                icon = Icons.Default.AccessTime,
                title = "Duration",
                content = duration,
                onEditClick = { onEdit("duration") }
            )

            ReviewItem(
                icon = Icons.Default.ChatBubbleOutline,
                title = "Additional Info",
                content = additionalInfo,
                onEditClick = { onEdit("additional_info") }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Note Section
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = noteBackground
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Note: This analysis is for informational purposes only and should not replace professional medical advice.",
                        color = noteText,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = onAnalyze,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
            ) {
                Text("Analyze Symptoms", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ReviewItem(
    icon: ImageVector,
    title: String,
    content: String,
    onEditClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFE8F0FE)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = ButtonBlue, modifier = Modifier.size(24.dp))
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text(text = content, fontSize = 14.sp, color = Color.Black.copy(alpha = 0.6f))
        }
        
        IconButton(onClick = onEditClick) {
            Icon(Icons.Outlined.Edit, contentDescription = "Edit", tint = Color.LightGray)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReviewInputScreenPreview() {
    ReviewInputScreen()
}
