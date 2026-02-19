package com.simats.earlysymptoms.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.MedicalServices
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
fun DescribeSymptomsScreen(
    onBack: () -> Unit = {},
    onContinue: (List<String>) -> Unit = {},
    availableSymptoms: List<String> = emptyList()
) {
    val displaySymptoms = if (availableSymptoms.isEmpty()) {
        listOf(
            "Headache", "Fever", "Cold", "Cough",
            "Fatigue", "Nausea", 
            "Stomach Pain", "Body Ache", "Sore Throat",
            "Shortness of Breath", "Chest Pain", "Dizziness", "Loss of Appetite",
            "Muscle Pain", "Joint Pain", "Rash", "Constipation",
            "Heartburn", "Frequent Urination", 
            "Sneezing", "Itchy Eyes", "Back Pain", 
            "Blurred Vision",
            "Weight Loss", "Dry Mouth", 
            "Skin Redness",
            "Yellow Eyes (Jaundice)", "Itchy Skin"
        )
    } else {
        availableSymptoms
    }.sorted()

    val selectedSymptoms = remember { mutableStateListOf<String>() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Select Symptoms", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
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
                .padding(horizontal = 24.dp),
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
                            .background(if (step <= 2) ButtonBlue else Color(0xFFE9E9E9)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = step.toString(),
                            color = if (step <= 2) Color.White else Color.Black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (step < 7) {
                        Box(
                            modifier = Modifier
                                .height(1.dp)
                                .weight(1f)
                                .background(if (step < 2) ButtonBlue else Color(0xFFF0F0F0))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Simple Logo
            Icon(
                imageVector = Icons.Default.MedicalServices,
                contentDescription = "Medical Logo",
                tint = ButtonBlue,
                modifier = Modifier.size(56.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "Common Symptoms",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Select all symptoms you are experiencing",
                fontSize = 14.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(displaySymptoms) { symptom ->
                    val isSelected = selectedSymptoms.contains(symptom)
                    Surface(
                        onClick = {
                            if (isSelected) selectedSymptoms.remove(symptom)
                            else selectedSymptoms.add(symptom)
                        },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) ButtonBlue.copy(alpha = 0.1f) else Color(0xFFF8FAFF),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) ButtonBlue else Color(0xFFE0E0E0)
                        )
                    ) {
                        Box(
                            modifier = Modifier.padding(14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = symptom,
                                color = if (isSelected) ButtonBlue else Color.Black,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { onContinue(selectedSymptoms.toList()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedSymptoms.isNotEmpty()) ButtonBlue else ButtonBlue.copy(alpha = 0.5f)
                ),
                enabled = selectedSymptoms.isNotEmpty()
            ) {
                Text("Continue", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
