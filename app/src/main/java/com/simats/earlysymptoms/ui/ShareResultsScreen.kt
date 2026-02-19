package com.simats.earlysymptoms.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
fun ShareResultsScreen(
    onBack: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSymptomsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Share Results", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            BottomNavigationBar(
                currentScreen = "Symptoms",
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Choose how you'd like to share your health report",
                textAlign = TextAlign.Center,
                color = Color.Gray,
                fontSize = 15.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            ShareOptionItem(
                icon = Icons.Outlined.Email,
                title = "Email to Doctor",
                subtitle = "Send directly to your healthcare provider",
                iconColor = Color(0xFF4A80F0),
                backgroundColor = Color(0xFFE9F0FF)
            )

            Spacer(modifier = Modifier.height(16.dp))

            ShareOptionItem(
                icon = Icons.Outlined.People,
                title = "Share with Family",
                subtitle = "Send to family members",
                iconColor = Color(0xFF38A169),
                backgroundColor = Color(0xFFE0F7F5)
            )

            Spacer(modifier = Modifier.height(16.dp))

            ShareOptionItem(
                icon = Icons.Outlined.Link,
                title = "Copy Link",
                subtitle = "Get a shareable link",
                iconColor = Color(0xFF805AD5),
                backgroundColor = Color(0xFFF3E8FF)
            )

            Spacer(modifier = Modifier.height(16.dp))

            ShareOptionItem(
                icon = Icons.Outlined.Print,
                title = "Print Report",
                subtitle = "Print a physical copy",
                iconColor = Color.Gray,
                backgroundColor = Color(0xFFF3F4F6)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Security Info
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF0FFF4),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Icon(
                        Icons.Outlined.Shield,
                        contentDescription = null,
                        tint = Color(0xFF38A169),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            "Your Data is Secure",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF2F855A)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "All shared data is encrypted and can only be accessed by the intended recipient.",
                            color = Color(0xFF38A169),
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShareOptionItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    iconColor: Color,
    backgroundColor: Color,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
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
                    .background(backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(28.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(subtitle, color = Color.Gray, fontSize = 14.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShareResultsScreenPreview() {
    ShareResultsScreen()
}
