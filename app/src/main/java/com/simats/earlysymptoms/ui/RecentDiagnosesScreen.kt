package com.simats.earlysymptoms.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.earlysymptoms.ui.theme.ButtonBlue

data class DiagnosisHistory(
    val condition: String,
    val date: String,
    val riskLevel: String,
    val riskColor: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecentDiagnosesScreen(
    onBack: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSymptomsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "This Week", "This Month")

    val diagnoses = listOf(
        DiagnosisHistory("Common Cold", "Jan 15, 2024", "Low Risk", Color(0xFF4CAF50)),
        DiagnosisHistory("Mild Headache", "Jan 14, 2024", "Low Risk", Color(0xFF4CAF50)),
        DiagnosisHistory("Fatigue Assessment", "Jan 12, 2024", "Medium Risk", Color(0xFFFF9800)),
        DiagnosisHistory("Allergic Reaction", "Jan 8, 2024", "Low Risk", Color(0xFF4CAF50)),
        DiagnosisHistory("Fever", "Jan 5, 2024", "Medium Risk", Color(0xFFFF9800))
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Recent Diagnoses", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1D2939)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF1D2939))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = ButtonBlue,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Diagnosis")
            }
        },
        bottomBar = {
            BottomNavigationBar(
                currentScreen = "reports", // Mapping History to Reports for now as per image icons
                onHomeClick = onHomeClick,
                onSymptomsClick = onSymptomsClick,
                onReportsClick = onReportsClick,
                onProfileClick = onProfileClick
            )
        },
        containerColor = Color(0xFFF8F9FA)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Filters
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                filters.forEach { filter ->
                    FilterChip(
                        text = filter,
                        isSelected = selectedFilter == filter,
                        onClick = { selectedFilter = filter }
                    )
                }
            }

            // List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(diagnoses) { diagnosis ->
                    HistoryCard(diagnosis)
                }
            }
        }
    }
}

@Composable
fun FilterChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = if (isSelected) ButtonBlue else Color(0xFFF2F4F7),
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            color = if (isSelected) Color.White else Color(0xFF667085),
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
fun HistoryCard(diagnosis: DiagnosisHistory) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = diagnosis.condition,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1D2939)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = diagnosis.date,
                    color = Color(0xFF98A2B3),
                    fontSize = 14.sp
                )
            }
            
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = diagnosis.riskColor.copy(alpha = 0.1f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (diagnosis.riskLevel == "Low Risk") Icons.Default.CheckCircle else Icons.Default.Warning,
                        contentDescription = null,
                        tint = diagnosis.riskColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = diagnosis.riskLevel,
                        color = diagnosis.riskColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecentDiagnosesScreenPreview() {
    RecentDiagnosesScreen()
}
