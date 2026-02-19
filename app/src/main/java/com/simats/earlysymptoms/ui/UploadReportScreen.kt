package com.simats.earlysymptoms.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun UploadReportScreen(
    onBack: () -> Unit = {},
    onFileSelected: (Uri) -> Unit = {},
    onViewHistoryClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSymptomsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    val pdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            onFileSelected(uri)
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Upload Medical Report", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1D2939)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF1D2939))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            BottomNavigationBar(
                currentScreen = "reports",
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
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            UploadOptionItem(
                icon = Icons.Outlined.Description,
                title = "Select PDF",
                subtitle = "Upload PDF document",
                iconColor = Color(0xFFFF9800),
                backgroundColor = Color(0xFFFFF9EE),
                onClick = { pdfLauncher.launch("application/pdf") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Supported formats: PDF (max 10MB)",
                textAlign = TextAlign.Center,
                color = Color(0xFF98A2B3),
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent Uploads", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1D2939))
                TextButton(onClick = onViewHistoryClick) {
                    Text("View All", color = ButtonBlue, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            RecentUploadItem(
                title = "Blood Test Report",
                date = "Jan 10, 2024",
                icon = Icons.Outlined.Description,
                iconColor = Color(0xFFF25A5A)
            )

            Spacer(modifier = Modifier.height(12.dp))

            RecentUploadItem(
                title = "Annual Health Checkup",
                date = "Dec 28, 2023",
                icon = Icons.Outlined.Description,
                iconColor = Color(0xFF2B67E9)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun UploadOptionItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    iconColor: Color,
    backgroundColor: Color,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1D2939))
                Text(subtitle, color = Color(0xFF667085), fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun RecentUploadItem(
    title: String,
    date: String,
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
            Spacer(modifier = Modifier.width(20.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1D2939))
                Text(date, color = Color(0xFF98A2B3), fontSize = 14.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UploadReportScreenPreview() {
    UploadReportScreen()
}
