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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.earlysymptoms.ui.theme.ButtonBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdditionalInfoScreen(
    onBack: () -> Unit = {},
    onContinue: (Boolean?, Boolean?, String?, String) -> Unit = { _, _, _, _ -> }
) {
    var hasFever by remember { mutableStateOf<Boolean?>(null) }
    var takenMedication by remember { mutableStateOf<Boolean?>(null) }
    var startType by remember { mutableStateOf<String?>(null) }
    var additionalDetails by remember { mutableStateOf("") }
    
    val scrollState = rememberScrollState()
    val darkBlue = Color(0xFF4A80F0)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Additional Information", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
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
            horizontalAlignment = Alignment.Start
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
                                    step < 5 -> ButtonBlue
                                    step == 5 -> ButtonBlue
                                    else -> Color(0xFFE9E9E9)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (step < 5) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        } else {
                            Text(
                                text = step.toString(),
                                color = if (step == 5) Color.White else Color.Black,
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
                                .background(if (step < 5) ButtonBlue else Color(0xFFF0F0F0))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Please answer a few more questions to help us better understand your symptoms",
                fontSize = 15.sp,
                color = Color.Black.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Do you have a fever?
            Text("Do you have a fever?", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SelectionButton("Yes", isSelected = hasFever == true, modifier = Modifier.weight(1f)) { hasFever = true }
                SelectionButton("No", isSelected = hasFever == false, modifier = Modifier.weight(1f)) { hasFever = false }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Have you taken any medication?
            Text("Have you taken any medication?", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SelectionButton("Yes", isSelected = takenMedication == true, modifier = Modifier.weight(1f)) { takenMedication = true }
                SelectionButton("No", isSelected = takenMedication == false, modifier = Modifier.weight(1f)) { takenMedication = false }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // When did it start?
            Text("When did it start?", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SelectionButton("Suddenly", isSelected = startType == "Suddenly", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start) { startType = "Suddenly" }
                SelectionButton("Gradually", isSelected = startType == "Gradually", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start) { startType = "Gradually" }
                SelectionButton("After an activity", isSelected = startType == "After an activity", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start) { startType = "After an activity" }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Any additional details?
            Text("Any additional details?", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = additionalDetails,
                onValueChange = { additionalDetails = it },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                placeholder = { Text("Type your answer here...", color = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                textStyle = TextStyle(color = Color.Black),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ButtonBlue,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { onContinue(hasFever, takenMedication, startType, additionalDetails) },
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
fun SelectionButton(
    text: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Center,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) ButtonBlue.copy(alpha = 0.1f) else Color(0xFFF8FAFF),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = if (isSelected) ButtonBlue else Color(0xFFE0E0E0).copy(alpha = 0.5f)
        ),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 16.dp),
            contentAlignment = if (textAlign == TextAlign.Start) Alignment.CenterStart else Alignment.Center
        ) {
            Text(
                text = text,
                color = if (isSelected) ButtonBlue else Color.Black.copy(alpha = 0.7f),
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                fontSize = 15.sp,
                textAlign = textAlign
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AdditionalInfoScreenPreview() {
    AdditionalInfoScreen()
}
