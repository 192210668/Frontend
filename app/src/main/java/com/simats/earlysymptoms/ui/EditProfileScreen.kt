package com.simats.earlysymptoms.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.simats.earlysymptoms.ui.theme.ButtonBlue
import com.simats.earlysymptoms.ui.theme.TextDark
import com.simats.earlysymptoms.ui.theme.TextGrey
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    initialName: String = "Sarah Johnson",
    initialEmail: String = "sarah.johnson@email.com",
    initialPhone: String = "+1 (555) 123-4567",
    initialDob: String = "March 15, 1990",
    initialGender: String = "Female",
    initialImageUri: Uri? = null,
    onBack: () -> Unit = {},
    onSave: (String, String, String, String, String, Uri?) -> Unit = { _, _, _, _, _, _ -> }
) {
    var fullName by remember { mutableStateOf(initialName) }
    var email by remember { mutableStateOf(initialEmail) }
    var phoneNumber by remember { mutableStateOf(initialPhone) }
    var dob by remember { mutableStateOf(initialDob) }
    var gender by remember { mutableStateOf(initialGender) }
    var imageUri by remember { mutableStateOf(initialImageUri) }
    
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        val sdf = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
                        dob = sdf.format(Date(it))
                    }
                    showDatePicker = false
                }) {
                    Text("OK", color = ButtonBlue)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel", color = Color.Black)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            imageUri = uri
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("Edit Profile", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
                    }
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Cancel", color = Color.Black, fontSize = 16.sp)
                    }
                },
                actions = {
                    TextButton(onClick = { 
                        onSave(fullName, email, phoneNumber, dob, gender, imageUri)
                    }) {
                        Text("Save", color = ButtonBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color(0xFFF8F9FA)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Photo with + Button
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(ButtonBlue.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    if (imageUri != null) {
                        AsyncImage(
                            model = imageUri,
                            contentDescription = "Profile Photo",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        val initials = if (fullName.isNotEmpty()) {
                            fullName.split(" ").filter { it.isNotEmpty() }.let {
                                if (it.size >= 2) "${it[0][0]}${it[1][0]}"
                                else if (it.isNotEmpty()) "${it[0][0]}"
                                else "SJ"
                            }
                        } else "SJ"
                        Text(initials.uppercase(), color = ButtonBlue, fontWeight = FontWeight.Bold, fontSize = 32.sp)
                    }
                }
                
                Surface(
                    onClick = { galleryLauncher.launch("image/*") },
                    shape = CircleShape,
                    color = ButtonBlue,
                    modifier = Modifier.size(32.dp).offset(x = (-4).dp, y = (-4).dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color.White)
                ) {
                    Icon(
                        Icons.Default.Add, 
                        contentDescription = "Change Photo", 
                        tint = Color.White,
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }
            
            TextButton(onClick = { galleryLauncher.launch("image/*") }) {
                Text("Change Photo", color = ButtonBlue, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    EditField(label = "Full Name", value = fullName, onValueChange = { fullName = it })
                    Spacer(modifier = Modifier.height(20.dp))
                    EditField(label = "Email", value = email, onValueChange = { email = it })
                    Spacer(modifier = Modifier.height(20.dp))
                    EditField(label = "Phone Number", value = phoneNumber, onValueChange = { phoneNumber = it })
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    Text("Date of Birth", color = Color.Black, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = dob,
                            onValueChange = { },
                            readOnly = true,
                            modifier = Modifier.fillMaxWidth(),
                            trailingIcon = { 
                                IconButton(onClick = { showDatePicker = true }) {
                                    Icon(Icons.Outlined.CalendarMonth, contentDescription = null, tint = Color.LightGray)
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color.LightGray,
                                focusedBorderColor = ButtonBlue,
                                unfocusedTextColor = Color.Black,
                                focusedTextColor = Color.Black,
                                disabledBorderColor = Color.LightGray,
                                disabledTextColor = Color.Black
                            ),
                            enabled = false
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .clickable { showDatePicker = true }
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text("Gender", color = Color.Black, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        GenderChip(
                            label = "Male",
                            selected = gender == "Male",
                            onClick = { gender = "Male" },
                            modifier = Modifier.weight(1f)
                        )
                        GenderChip(
                            label = "Female",
                            selected = gender == "Female",
                            onClick = { gender = "Female" },
                            modifier = Modifier.weight(1f)
                        )
                        GenderChip(
                            label = "Other",
                            selected = gender == "Other",
                            onClick = { gender = "Other" },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EditField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.LightGray,
                focusedBorderColor = ButtonBlue,
                unfocusedTextColor = Color.Black,
                focusedTextColor = Color.Black
            ),
            singleLine = true
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EditProfileScreenPreview() {
    EditProfileScreen()
}
