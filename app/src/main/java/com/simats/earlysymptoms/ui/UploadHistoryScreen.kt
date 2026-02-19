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
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.earlysymptoms.ui.theme.ButtonBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadHistoryScreen(
    onBack: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onBottomNavClick: (String) -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("All") }
    val tabs = listOf("All", "This Month", "Last 3 Months")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Upload History", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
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
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = ButtonBlue,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.padding(bottom = 16.dp, end = 16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Report", modifier = Modifier.size(32.dp))
            }
        },
        containerColor = Color(0xFFF8F9FA)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Filter Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                tabs.forEach { tab ->
                    FilterTab(
                        text = tab,
                        isSelected = selectedTab == tab,
                        onClick = { selectedTab = tab }
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HistoryItem(
                    title = "Blood Test Report",
                    date = "Jan 10, 2024",
                    status = "Analyzed",
                    icon = Icons.Outlined.Description,
                    iconColor = Color(0xFFF25A5A)
                )
                HistoryItem(
                    title = "X-Ray Scan",
                    date = "Dec 28, 2023",
                    status = "Analyzed",
                    icon = Icons.Outlined.Image,
                    iconColor = Color(0xFF2B67E9)
                )
                HistoryItem(
                    title = "Prescription",
                    date = "Dec 15, 2023",
                    status = "Pending",
                    statusColor = Color(0xFFFF9800),
                    icon = Icons.Outlined.Image,
                    iconColor = Color(0xFF2B67E9)
                )
                HistoryItem(
                    title = "MRI Report",
                    date = "Nov 20, 2023",
                    status = "Analyzed",
                    icon = Icons.Outlined.Description,
                    iconColor = Color(0xFFF25A5A)
                )
                HistoryItem(
                    title = "Allergy Test",
                    date = "Oct 5, 2023",
                    status = "Analyzed",
                    icon = Icons.Outlined.Description,
                    iconColor = Color(0xFFF25A5A)
                )
                Spacer(modifier = Modifier.height(80.dp)) // Space for FAB
            }
        }
    }
}

@Composable
fun FilterTab(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = if (isSelected) ButtonBlue else Color(0xFFF0F0F0),
        modifier = Modifier.height(44.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = if (isSelected) Color.White else Color.Gray,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun HistoryItem(
    title: String,
    date: String,
    status: String,
    statusColor: Color = Color(0xFF4CAF50),
    icon: ImageVector,
    iconColor: Color
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(date, color = Color.Gray, fontSize = 14.sp)
            }
            Surface(
                shape = CircleShape,
                color = statusColor.copy(alpha = 0.1f)
            ) {
                Text(
                    text = status,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    color = statusColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UploadHistoryScreenPreview() {
    UploadHistoryScreen()
}
