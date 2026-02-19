package com.simats.earlysymptoms.ui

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
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    name: String = "User",
    onNotificationClick: () -> Unit = {},
    onSymptomCheckerClick: () -> Unit = {},
    onFindDoctorClick: () -> Unit = {},
    onViewHistoryClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onSignOutClick: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.White,
                drawerContentColor = Color.Black,
            ) {
                Spacer(modifier = Modifier.height(24.dp))
                // Drawer Header
                Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
                    Surface(
                        modifier = Modifier.size(64.dp),
                        shape = CircleShape,
                        color = ButtonBlue.copy(alpha = 0.1f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                if (name.isNotEmpty()) name.take(1) else "U",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = ButtonBlue
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Patient", color = Color.Gray, fontSize = 14.sp)
                }
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.5f))

                // Drawer Items
                NavigationDrawerItem(
                    label = { Text("Dashboard") },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = ButtonBlue.copy(alpha = 0.1f),
                        selectedIconColor = ButtonBlue,
                        selectedTextColor = ButtonBlue
                    )
                )
                NavigationDrawerItem(
                    label = { Text("Symptom Checker") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        onSymptomCheckerClick()
                    },
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Medical Reports") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        onReportsClick()
                    },
                    icon = { Icon(Icons.Default.History, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Find Doctors") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        onFindDoctorClick()
                    },
                    icon = { Icon(Icons.Default.PersonSearch, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                
                Spacer(modifier = Modifier.weight(1f))
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.5f))
                
                NavigationDrawerItem(
                    label = { Text("Settings") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        onSettingsClick()
                    },
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Sign Out") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        onSignOutClick()
                    },
                    icon = { Icon(Icons.Default.Logout, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    colors = NavigationDrawerItemDefaults.colors(unselectedTextColor = Color.Red, unselectedIconColor = Color.Red)
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    ) {
        Scaffold(
            bottomBar = {
                BottomNavigationBar(
                    currentScreen = "home",
                    onHomeClick = { /* Already here */ },
                    onSymptomsClick = onSymptomCheckerClick,
                    onReportsClick = onReportsClick,
                    onProfileClick = onProfileClick
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8FAFF))
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                Header(
                    name = name, 
                    onNotificationClick = onNotificationClick,
                    onMenuClick = { scope.launch { drawerState.open() } }
                )
                
                // Welcome Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "How are you feeling today?",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.Black
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Check your symptoms now and get instant insights.",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = onSymptomCheckerClick,
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue)
                            ) {
                                Text("Check Now")
                            }
                        }
                    }
                }

                QuickActions(
                    onSymptomCheckerClick = onSymptomCheckerClick,
                    onFindDoctorClick = onFindDoctorClick,
                    onViewHistoryClick = onViewHistoryClick,
                    onUploadReportClick = onReportsClick
                )
                RecentDiagnoses(onViewAllClick = onViewHistoryClick)
            }
        }
    }
}

@Composable
fun Header(name: String, onNotificationClick: () -> Unit, onMenuClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = ButtonBlue,
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
            .padding(top = 16.dp, bottom = 32.dp, start = 24.dp, end = 24.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onMenuClick, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Menu, contentDescription = "Dashboard Menu", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "EarlyCare", 
                        color = Color.White, 
                        fontWeight = FontWeight.Bold, 
                        fontSize = 20.sp
                    )
                }
                IconButton(onClick = onNotificationClick) {
                    Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(Color.White.copy(alpha = 0.2f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    val firstLetter = if (name.isNotEmpty()) name.take(1) else "U"
                    Text(firstLetter, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
                Column(modifier = Modifier.padding(start = 16.dp)) {
                    Text("Welcome back,", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                    Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                }
            }
        }
    }
}

@Composable
fun QuickActions(
    onSymptomCheckerClick: () -> Unit,
    onFindDoctorClick: () -> Unit,
    onViewHistoryClick: () -> Unit,
    onUploadReportClick: () -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            "Quick Actions",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ActionItem("Checker", Icons.Default.Search, onSymptomCheckerClick)
            ActionItem("Doctors", Icons.Default.PersonSearch, onFindDoctorClick)
            ActionItem("History", Icons.Default.History, onViewHistoryClick)
            ActionItem("Upload", Icons.Default.CloudUpload, onUploadReportClick)
        }
    }
}

@Composable
fun ActionItem(title: String, icon: ImageVector, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Surface(
            modifier = Modifier.size(60.dp),
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            shadowElevation = 2.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = title, tint = ButtonBlue)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(title, fontSize = 12.sp, color = Color.Black)
    }
}

@Composable
fun RecentDiagnoses(onViewAllClick: () -> Unit) {
    Column(modifier = Modifier.padding(24.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Recent Diagnoses",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Text(
                "View All",
                color = ButtonBlue,
                fontSize = 14.sp,
                modifier = Modifier.clickable { onViewAllClick() }
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Placeholder for diagnoses
        Text(
            "No recent diagnoses found.",
            color = Color.Gray,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp)
        )
    }
}

@Composable
fun BottomNavigationBar(
    currentScreen: String,
    onHomeClick: () -> Unit,
    onSymptomsClick: () -> Unit,
    onReportsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    val navColors = NavigationBarItemDefaults.colors(
        selectedIconColor = ButtonBlue,
        selectedTextColor = ButtonBlue,
        unselectedIconColor = Color.Gray,
        unselectedTextColor = Color.Gray,
        indicatorColor = ButtonBlue.copy(alpha = 0.1f)
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentScreen == "home",
            onClick = onHomeClick,
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            colors = navColors
        )
        NavigationBarItem(
            selected = currentScreen == "symptoms",
            onClick = onSymptomsClick,
            icon = { Icon(Icons.Default.MedicalServices, contentDescription = "Symptoms") },
            label = { Text("Symptoms") },
            colors = navColors
        )
        NavigationBarItem(
            selected = currentScreen == "reports",
            onClick = onReportsClick,
            icon = { Icon(Icons.Default.Description, contentDescription = "Reports") },
            label = { Text("Reports") },
            colors = navColors
        )
        NavigationBarItem(
            selected = currentScreen == "profile",
            onClick = onProfileClick,
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            colors = navColors
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
