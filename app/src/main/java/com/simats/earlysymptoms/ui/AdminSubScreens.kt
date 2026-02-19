package com.simats.earlysymptoms.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.earlysymptoms.ui.theme.ButtonBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminSubScreenTemplate(
    title: String,
    onBack: () -> Unit,
    headerColor: Color = Color(0xFF1A237E),
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = headerColor)
            )
        },
        floatingActionButton = floatingActionButton,
        containerColor = Color(0xFFF0F2F5),
        content = content
    )
}

@Composable
fun UserManagementScreen(onBack: () -> Unit) {
    val users = remember {
        mutableStateListOf(
            "Alex Morgan" to "alex.m@email.com",
            "Maria Garcia" to "maria.g@email.com",
            "John Smith" to "john.s@email.com",
            "Robert Fox" to "robert.fox@email.com",
            "Jane Cooper" to "jane.cooper@email.com"
        )
    }
    val themeColor = Color(0xFF2196F3)

    AdminSubScreenTemplate(
        title = "User Management",
        onBack = onBack,
        headerColor = themeColor,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { users.add("New User" to "new.user@email.com") },
                containerColor = themeColor,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                icon = { Icon(Icons.Default.PersonAdd, contentDescription = null) },
                text = { Text("Add User") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Search Area
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = themeColor,
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            ) {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Search by name or email...", color = Color.White.copy(alpha = 0.6f)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.White) },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White.copy(alpha = 0.15f),
                        focusedContainerColor = Color.White.copy(alpha = 0.2f),
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Color.White,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )
            }

            LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 80.dp)) {
                items(users) { (name, email) ->
                    AdminItemCard(borderColor = themeColor.copy(alpha = 0.2f)) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(themeColor.copy(alpha = 0.1f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(name.take(1), fontWeight = FontWeight.Bold, color = themeColor)
                            }
                            Spacer(Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(name, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
                                Text(email, fontSize = 13.sp, color = Color.Gray)
                            }
                            IconButton(onClick = { /* Implement edit */ }) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Gray)
                            }
                            IconButton(onClick = { users.remove(name to email) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Remove", tint = Color.Red.copy(alpha = 0.7f))
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun AnalyticsScreen(onBack: () -> Unit) {
    val themeColor = Color(0xFF9C27B0)
    AdminSubScreenTemplate(title = "Analytics", onBack = onBack, headerColor = themeColor) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Network Performance", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
            Spacer(Modifier.height(12.dp))
            
            Surface(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                border = BorderStroke(1.dp, themeColor.copy(alpha = 0.1f)),
                shadowElevation = 2.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.BarChart, contentDescription = null, modifier = Modifier.size(48.dp), tint = themeColor.copy(alpha = 0.3f))
                        Text("Live Activity Graph", color = Color.Gray, fontWeight = FontWeight.Medium)
                    }
                }
            }
            
            Spacer(Modifier.height(24.dp))
            Text("Platform Statistics", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
            Spacer(Modifier.height(16.dp))
            
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                VibrantMetricCard("Users", "1.2k", Icons.Default.Groups, Color(0xFF2196F3), Modifier.weight(1f))
                VibrantMetricCard("Growth", "+12%", Icons.Default.TrendingUp, Color(0xFF4CAF50), Modifier.weight(1f))
            }
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                VibrantMetricCard("Reports", "840", Icons.Default.ReceiptLong, Color(0xFFFF9800), Modifier.weight(1f))
                VibrantMetricCard("Server", "99%", Icons.Default.Speed, Color(0xFFE91E63), Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun VibrantMetricCard(title: String, value: String, icon: ImageVector, color: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, color.copy(alpha = 0.1f)),
        shadowElevation = 2.dp
    ) {
        Column(Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier.size(36.dp).background(color.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color(0xFF2C3E50))
            Text(title, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun AdminItemCard(borderColor: Color = Color.LightGray.copy(alpha = 0.5f), content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, borderColor),
        shadowElevation = 2.dp,
        content = content
    )
}

@Composable
fun SystemReportsScreen(onBack: () -> Unit) {
    val themeColor = Color(0xFF673AB7)
    val reports = remember {
        mutableStateListOf(
            "Security Audit" to "High",
            "User Engagement" to "Normal",
            "Database Sync" to "Normal",
            "Server Load" to "High"
        )
    }
    AdminSubScreenTemplate(title = "System Reports", onBack = onBack, headerColor = themeColor) { padding ->
        LazyColumn(contentPadding = padding, modifier = Modifier.padding(16.dp)) {
            items(reports) { (title, priority) ->
                AdminItemCard(borderColor = themeColor.copy(alpha = 0.2f)) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp).background(themeColor.copy(alpha = 0.1f), RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Description, contentDescription = null, tint = themeColor)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
                            Text("Priority: $priority", fontSize = 12.sp, color = if(priority=="High") Color.Red.copy(alpha=0.7f) else Color.Gray)
                        }
                        IconButton(onClick = { /* Implement download */ }) {
                            Icon(Icons.Default.FileDownload, contentDescription = "Download", tint = themeColor)
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun AppSettingsScreen(onBack: () -> Unit) {
    val themeColor = Color(0xFF607D8B)
    var maintenanceMode by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    AdminSubScreenTemplate(title = "App Settings", onBack = onBack, headerColor = themeColor) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Core Configuration", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = themeColor, modifier = Modifier.padding(start = 4.dp, bottom = 12.dp))
            
            AdminItemCard(borderColor = themeColor.copy(alpha = 0.2f)) {
                Column {
                    ColoredSettingRow("Maintenance Mode", "Limit access during updates", maintenanceMode, themeColor) { maintenanceMode = it }
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.LightGray.copy(alpha = 0.3f))
                    ColoredSettingRow("Global Notifications", "System-wide push alerts", notificationsEnabled, themeColor) { notificationsEnabled = it }
                }
            }
            
            Spacer(Modifier.height(24.dp))
            Text("Advanced Tools", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = themeColor, modifier = Modifier.padding(start = 4.dp, bottom = 12.dp))
            
            AdminItemCard(borderColor = themeColor.copy(alpha = 0.2f)) {
                Column {
                    SettingsActionRow("Clean Storage", Icons.Default.CleaningServices, themeColor)
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.LightGray.copy(alpha = 0.3f))
                    SettingsActionRow("Debug Logs", Icons.Default.Terminal, themeColor)
                }
            }
        }
    }
}

@Composable
fun ColoredSettingRow(title: String, subtitle: String, checked: Boolean, color: Color, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
        }
        Switch(
            checked = checked, 
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = color
            )
        )
    }
}

@Composable
fun SettingsActionRow(title: String, icon: ImageVector, color: Color) {
    Row(
        modifier = Modifier.clickable {}.padding(16.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(32.dp).background(color.copy(alpha = 0.1f), CircleShape), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.width(16.dp))
        Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50), modifier = Modifier.weight(1f))
        Icon(Icons.Default.ArrowForwardIos, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(14.dp))
    }
}

@Composable
fun DatabaseScreen(onBack: () -> Unit) {
    val themeColor = Color(0xFF795548)
    AdminSubScreenTemplate(title = "Database", onBack = onBack, headerColor = themeColor) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.dp, themeColor.copy(alpha = 0.1f)),
                shadowElevation = 4.dp
            ) {
                Column(Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.size(72.dp).background(themeColor.copy(alpha = 0.1f), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.CloudSync, contentDescription = null, tint = themeColor, modifier = Modifier.size(40.dp))
                    }
                    Spacer(Modifier.height(16.dp))
                    Text("System Database", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color(0xFF2C3E50))
                    Text("Connected & Optimized", fontSize = 14.sp, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(Modifier.height(32.dp))
            
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = themeColor)
            ) {
                Icon(Icons.Default.CloudUpload, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Backup Cloud Data", fontWeight = FontWeight.Bold)
            }
            
            Spacer(Modifier.height(16.dp))
            
            OutlinedButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, themeColor)
            ) {
                 Icon(Icons.Default.History, contentDescription = null, tint = themeColor)
                 Spacer(Modifier.width(8.dp))
                 Text("Recovery History", fontWeight = FontWeight.Bold, color = themeColor)
            }
        }
    }
}

@Composable
fun NotificationsManagementScreen(onBack: () -> Unit, onBroadcast: (String, String) -> Unit = { _, _ -> }) {
    val themeColor = Color(0xFFF44336)
    var title by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    AdminSubScreenTemplate(title = "Alert Center", onBack = onBack, headerColor = themeColor) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
        ) {
            Text("Send Broadcast", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color(0xFF2C3E50))
            Text("Notify all active users instantly", fontSize = 14.sp, color = Color.Gray)
            
            Spacer(Modifier.height(32.dp))
            
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Announcement Title") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = themeColor, focusedLabelColor = themeColor)
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                label = { Text("Message Details") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = themeColor, focusedLabelColor = themeColor)
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = { 
                    onBroadcast(title, message)
                    title = ""
                    message = ""
                    onBack()
                },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                enabled = title.isNotBlank() && message.isNotBlank(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = themeColor)
            ) {
                Icon(Icons.Default.SendTimeExtension, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Broadcast Now", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun SymptomManagementScreen(onBack: () -> Unit, symptoms: MutableList<String>) {
    val themeColor = Color(0xFFE91E63)
    var showAddSymptomDialog by remember { mutableStateOf(false) }
    var newSymptom by remember { mutableStateOf("") }

    if (showAddSymptomDialog) {
        AlertDialog(
            onDismissRequest = { showAddSymptomDialog = false },
            title = { Text("Add Symptom", fontWeight = FontWeight.Bold, color = themeColor) },
            text = {
                OutlinedTextField(
                    value = newSymptom,
                    onValueChange = { newSymptom = it },
                    label = { Text("Name") },
                    shape = RoundedCornerShape(12.dp)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newSymptom.isNotBlank()) {
                            symptoms.add(newSymptom)
                            newSymptom = ""
                            showAddSymptomDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = themeColor)
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddSymptomDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }

    AdminSubScreenTemplate(
        title = "Symptoms",
        onBack = onBack,
        headerColor = themeColor,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddSymptomDialog = true },
                containerColor = themeColor,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                icon = { Icon(Icons.Default.AddCircleOutline, contentDescription = null) },
                text = { Text("New Symptom") }
            )
        }
    ) { padding ->
        LazyColumn(contentPadding = padding, modifier = Modifier.padding(16.dp)) {
            items(symptoms) { symptom ->
                AdminItemCard(borderColor = themeColor.copy(alpha = 0.2f)) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(40.dp).background(themeColor.copy(alpha = 0.1f), CircleShape), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.HealthAndSafety, contentDescription = null, modifier = Modifier.size(20.dp), tint = themeColor)
                            }
                            Spacer(Modifier.width(16.dp))
                            Text(symptom, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
                        }
                        IconButton(onClick = { symptoms.remove(symptom) }) {
                            Icon(Icons.Default.DeleteSweep, contentDescription = "Remove", tint = Color.Red.copy(alpha = 0.6f))
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun DoctorManagementScreen(onBack: () -> Unit, doctors: MutableList<Doctor>) {
    val themeColor = Color(0xFF009688)
    var showAddDoctorDialog by remember { mutableStateOf(false) }
    var newDocName by remember { mutableStateOf("") }
    var newDocSpecialty by remember { mutableStateOf("") }

    if (showAddDoctorDialog) {
        AlertDialog(
            onDismissRequest = { showAddDoctorDialog = false },
            title = { Text("Register Provider", fontWeight = FontWeight.Bold, color = themeColor) },
            text = {
                Column {
                    OutlinedTextField(
                        value = newDocName,
                        onValueChange = { newDocName = it },
                        label = { Text("Name") },
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = newDocSpecialty,
                        onValueChange = { newDocSpecialty = it },
                        label = { Text("Specialization") },
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newDocName.isNotBlank() && newDocSpecialty.isNotBlank()) {
                            doctors.add(Doctor(newDocName, newDocSpecialty, 4.5, 0, 1.0, "Available today", true))
                            newDocName = ""
                            newDocSpecialty = ""
                            showAddDoctorDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = themeColor)
                ) {
                    Text("Register")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDoctorDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }

    AdminSubScreenTemplate(
        title = "Doctors",
        onBack = onBack,
        headerColor = themeColor,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddDoctorDialog = true },
                containerColor = themeColor,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                icon = { Icon(Icons.Default.MedicalInformation, contentDescription = null) },
                text = { Text("Add Doctor") }
            )
        }
    ) { padding ->
        LazyColumn(contentPadding = padding, modifier = Modifier.padding(16.dp)) {
            items(doctors) { doctor ->
                AdminItemCard(borderColor = themeColor.copy(alpha = 0.2f)) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(themeColor.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(32.dp), tint = themeColor)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(doctor.name, fontWeight = FontWeight.Black, color = Color(0xFF2C3E50), fontSize = 16.sp)
                            Text(doctor.specialty, fontSize = 13.sp, color = themeColor, fontWeight = FontWeight.Bold)
                        }
                        IconButton(onClick = { /* Implement edit */ }) {
                            Icon(Icons.Default.EditNote, contentDescription = "Edit", tint = Color.Gray)
                        }
                        IconButton(onClick = { doctors.remove(doctor) }) {
                            Icon(Icons.Default.DeleteOutline, contentDescription = "Remove", tint = Color.Red.copy(alpha = 0.6f))
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
