package com.simats.earlysymptoms.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.*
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
fun SymptomCheckerScreen(
    onBack: () -> Unit = {},
    onContinue: (String) -> Unit = {}
) {
    var selectedPart by remember { mutableStateOf<String?>(null) }

    val bodyParts = listOf(
        BodyPartData("Head & Face", Icons.Default.Face, "Brain, Eyes, Ears"),
        BodyPartData("Neck & Throat", Icons.Default.RecordVoiceOver, "Throat, Neck"),
        BodyPartData("Chest", Icons.Default.Favorite, "Heart, Lungs"),
        BodyPartData("Abdomen", Icons.Default.Spa, "Stomach, Digestion"),
        BodyPartData("Arms & Hands", Icons.Default.PanTool, "Shoulders, Hands"),
        BodyPartData("Back & Spine", Icons.Default.AccessibilityNew, "Spine, Lower Back"),
        BodyPartData("Legs & Feet", Icons.Default.DirectionsWalk, "Knees, Ankles"),
        BodyPartData("General", Icons.Default.HealthAndSafety, "Fever, Fatigue")
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Symptom Checker", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = ButtonBlue)
            )
        },
        containerColor = Color(0xFFF8FAFF)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Sub-header with theme consistency (Matching HomeScreen Header)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = ButtonBlue,
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(bottom = 32.dp, start = 24.dp, end = 24.dp)
            ) {
                Column {
                    Text(
                        "Where is the discomfort?",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Please select the body part to help us provide an accurate analysis.",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Body Parts Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(bodyParts) { part ->
                    ThemeBodyPartCard(
                        data = part,
                        isSelected = selectedPart == part.name,
                        onClick = { selectedPart = part.name }
                    )
                }
            }

            // Bottom Action Button
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .navigationBarsPadding()
                ) {
                    Button(
                        onClick = { selectedPart?.let { onContinue(it) } },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedPart != null) ButtonBlue else ButtonBlue.copy(alpha = 0.5f)
                        ),
                        enabled = selectedPart != null
                    ) {
                        Text("Continue", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    TextButton(
                        onClick = { onContinue("General") },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            "Skip to General Search",
                            color = Color.Gray,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ThemeBodyPartCard(
    data: BodyPartData,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) ButtonBlue.copy(alpha = 0.1f) else Color.White
        ),
        border = if (isSelected) BorderStroke(2.dp, ButtonBlue) else BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f)),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 0.dp else 2.dp),
        modifier = Modifier.height(140.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier.size(52.dp),
                shape = CircleShape,
                color = if (isSelected) ButtonBlue else Color(0xFFF8FAFF)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = data.icon,
                        contentDescription = null,
                        tint = if (isSelected) Color.White else ButtonBlue,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = data.name,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = if (isSelected) ButtonBlue else Color.Black,
                textAlign = TextAlign.Center
            )
            Text(
                text = data.subText,
                fontSize = 11.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

data class BodyPartData(
    val name: String,
    val icon: ImageVector,
    val subText: String
)

@Preview(showBackground = true)
@Composable
fun SymptomCheckerScreenPreview() {
    SymptomCheckerScreen()
}
