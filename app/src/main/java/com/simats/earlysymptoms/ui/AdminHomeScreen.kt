package com.simats.earlysymptoms.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminHomeScreen(
    onLogout: () -> Unit = {},
    onManageUsers: () -> Unit = {},
    onViewAnalytics: () -> Unit = {},
    onSystemSettings: () -> Unit = {},
    onReports: () -> Unit = {},
    onDatabase: () -> Unit = {},
    onNotifications: () -> Unit = {},
    onManageSymptoms: () -> Unit = {},
    onManageDoctors: () -> Unit = {}
) {
    val adminGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF1A237E), Color(0xFF3949AB))
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Admin Portal",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.Default.PowerSettingsNew,
                            contentDescription = "Logout",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF1A237E))
            )
        },
        containerColor = Color(0xFFF0F2F5)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Header Section with Gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(adminGradient, shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                    .padding(start = 24.dp, end = 24.dp, bottom = 40.dp, top = 16.dp)
            ) {
                Column {
                    Text(
                        text = "Hello, Administrator",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Everything looks good today!",
                        fontSize = 15.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                // Statistics Section (Elevated Cards)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = (-20).dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ModernStatCard(
                        title = "Total Users",
                        value = "1.2k",
                        icon = Icons.Default.People,
                        color = Color(0xFF4CAF50),
                        modifier = Modifier.weight(1f)
                    )
                    ModernStatCard(
                        title = "Reports",
                        value = "452",
                        icon = Icons.Default.Assignment,
                        color = Color(0xFFFF9800),
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    text = "System Control",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1A237E),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Grid Items
                val menuItems = listOf(
                    AdminMenuData("Users", Icons.Default.ManageAccounts, Color(0xFF2196F3), onManageUsers),
                    AdminMenuData("Analytics", Icons.Default.Insights, Color(0xFF9C27B0), onViewAnalytics),
                    AdminMenuData("Symptoms", Icons.Default.Medication, Color(0xFFE91E63), onManageSymptoms),
                    AdminMenuData("Doctors", Icons.Default.MedicalInformation, Color(0xFF009688), onManageDoctors),
                    AdminMenuData("Reports", Icons.Default.Assessment, Color(0xFF673AB7), onReports),
                    AdminMenuData("Settings", Icons.Default.SettingsSuggest, Color(0xFF607D8B), onSystemSettings),
                    AdminMenuData("Database", Icons.Default.CloudSync, Color(0xFF795548), onDatabase),
                    AdminMenuData("Alerts", Icons.Default.NotificationsActive, Color(0xFFF44336), onNotifications)
                )

                menuItems.chunked(2).forEach { row ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        row.forEach { item ->
                            ModernAdminCard(item, modifier = Modifier.weight(1f))
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ModernStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = value, fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color.Black)
            Text(text = title, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ModernAdminCard(item: AdminMenuData, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .height(120.dp)
            .clickable { item.onClick() },
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        border = BorderStroke(1.dp, item.color.copy(alpha = 0.2f)),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(item.color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = item.color,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2C3E50),
                textAlign = TextAlign.Center
            )
        }
    }
}

data class AdminMenuData(
    val title: String,
    val icon: ImageVector,
    val color: Color,
    val onClick: () -> Unit
)

@Preview(showBackground = true)
@Composable
fun AdminHomeScreenPreview() {
    AdminHomeScreen()
}
