package com.simats.earlysymptoms

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.simats.earlysymptoms.ui.* 
import com.simats.earlysymptoms.ui.theme.EarlySymptomsTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            
            EarlySymptomsTheme(darkTheme = isDarkMode) {
                var currentScreen by remember { mutableStateOf("splash") }
                var previousScreen by remember { mutableStateOf("home") }
                
                // Profile Data State
                var profileName by remember { mutableStateOf("Sarah Johnson") }
                var profileEmail by remember { mutableStateOf("sarah.johnson@email.com") }
                var profilePhone by remember { mutableStateOf("+1 (555) 123-4567") }
                var profileDob by remember { mutableStateOf("March 15, 1990") }
                var profileGender by remember { mutableStateOf("Female") }
                var profileImageUri by remember { mutableStateOf<Uri?>(null) }
                
                var userEmail by remember { mutableStateOf("user@example.com") }
                
                var affectedArea by remember { mutableStateOf("") }
                var selectedSymptomsState = remember { mutableStateListOf<String>() }
                var severityRating by remember { mutableIntStateOf(5) }
                var duration by remember { mutableStateOf("") }
                var hasFever by remember { mutableStateOf<Boolean?>(null) }
                var takenMedication by remember { mutableStateOf<Boolean?>(null) }
                var startType by remember { mutableStateOf<String?>(null) }
                var additionalDetails by remember { mutableStateOf("") }

                // Shared Data for Symptoms and Doctors
                val allSymptoms = remember {
                    mutableStateListOf(
                        "Headache", "Fever", "Cold", "Cough",
                        "Fatigue", "Nausea", 
                        "Stomach Pain", "Body Ache", "Sore Throat",
                        "Shortness of Breath", "Chest Pain", "Dizziness", "Loss of Appetite",
                        "Muscle Pain", "Joint Pain", "Rash", "Constipation",
                        "Heartburn", "Frequent Urination", 
                        "Sneezing", "Itchy Eyes", "Back Pain", 
                        "Blurred Vision",
                        "Weight Loss", "Dry Mouth", 
                        "Skin Redness",
                        "Yellow Eyes (Jaundice)", "Itchy Skin"
                    )
                }

                val allDoctors = remember {
                    mutableStateListOf(
                        Doctor("Dr. Sarah Johnson", "General Physician", 4.9, 128, 0.8, "Available today", true),
                        Doctor("Dr. Michael Chen", "Internal Medicine", 4.8, 95, 1.2, "Available today", true),
                        Doctor("Dr. Emily Williams", "Family Medicine", 4.7, 156, 2.5, "Next available: Tomorrow", false),
                        Doctor("Dr. James Brown", "Pulmonologist", 4.9, 87, 3.1, "Available today", true)
                    )
                }

                // Global notifications list
                val notificationsList = remember { mutableStateListOf<NotificationData>() }

                when (currentScreen) {
                    "splash" -> SplashScreen(onNext = { currentScreen = "detection" })
                    "detection" -> DetectionScreen(
                        onNext = { currentScreen = "smart_ai" },
                        onSkip = { currentScreen = "signup" }
                    )
                    "smart_ai" -> SmartAIScreen(
                        onNext = { currentScreen = "recommendations" },
                        onSkip = { currentScreen = "signup" }
                    )
                    "recommendations" -> RecommendationsScreen(
                        onGetStarted = { currentScreen = "signup" }
                    )
                    "signup" -> SignUpScreen(
                        onBack = { currentScreen = "splash" },
                        onLogin = { currentScreen = "login" },
                        onSignUpSuccess = { name, email, phone, dob, gender ->
                            profileName = name
                            profileEmail = email
                            profilePhone = phone
                            profileDob = dob
                            profileGender = gender
                            userEmail = email
                            currentScreen = "login"
                        }
                    )
                    "login" -> LoginScreen(
                        onBack = { currentScreen = "signup" },
                        onSignUp = { currentScreen = "signup" },
                        onLoginSuccess = { email, isAdmin ->
                            userEmail = email
                            if (isAdmin) {
                                currentScreen = "admin_home"
                            } else {
                                currentScreen = "home" 
                            }
                        },
                        onForgotPassword = { currentScreen = "forgot_password" }
                    )
                    "admin_home" -> AdminHomeScreen(
                        onLogout = { currentScreen = "login" },
                        onManageUsers = { currentScreen = "admin_users" },
                        onViewAnalytics = { currentScreen = "admin_analytics" },
                        onReports = { currentScreen = "admin_reports" },
                        onSystemSettings = { currentScreen = "admin_settings" },
                        onDatabase = { currentScreen = "admin_database" },
                        onNotifications = { currentScreen = "admin_notifications" },
                        onManageSymptoms = { currentScreen = "admin_symptoms" },
                        onManageDoctors = { currentScreen = "admin_doctors" }
                    )
                    "admin_users" -> UserManagementScreen(onBack = { currentScreen = "admin_home" })
                    "admin_analytics" -> AnalyticsScreen(onBack = { currentScreen = "admin_home" })
                    "admin_reports" -> SystemReportsScreen(onBack = { currentScreen = "admin_home" })
                    "admin_settings" -> AppSettingsScreen(onBack = { currentScreen = "admin_home" })
                    "admin_database" -> DatabaseScreen(onBack = { currentScreen = "admin_home" })
                    "admin_notifications" -> NotificationsManagementScreen(
                        onBack = { currentScreen = "admin_home" },
                        onBroadcast = { title, msg ->
                            val currentTime = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
                            notificationsList.add(NotificationData(title, msg, currentTime, "Alert"))
                        }
                    )
                    "admin_symptoms" -> SymptomManagementScreen(
                        onBack = { currentScreen = "admin_home" },
                        symptoms = allSymptoms
                    )
                    "admin_doctors" -> DoctorManagementScreen(
                        onBack = { currentScreen = "admin_home" },
                        doctors = allDoctors
                    )

                    "forgot_password" -> ForgotPasswordScreen(
                        onBack = { currentScreen = "login" },
                        onLogin = { currentScreen = "login" },
                        onSendOTP = { email -> 
                            userEmail = email
                            currentScreen = "verify_code"
                        }
                    )
                    "verify_code" -> VerifyCodeScreen(
                        onBack = { currentScreen = "forgot_password" },
                        onResetPassword = {
                            currentScreen = "login"
                        }
                    )
                    "home" -> HomeScreen(
                        name = profileName,
                        onNotificationClick = { currentScreen = "notifications" },
                        onSymptomCheckerClick = { currentScreen = "symptom_checker" },
                        onFindDoctorClick = { 
                            previousScreen = "home"
                            currentScreen = "find_doctor" 
                        },
                        onViewHistoryClick = { currentScreen = "upload_history" },
                        onReportsClick = { currentScreen = "upload_report" },
                        onProfileClick = { currentScreen = "profile" },
                        onSettingsClick = { currentScreen = "settings" },
                        onSignOutClick = { currentScreen = "login" }
                    )
                    "notifications" -> NotificationsScreen(
                        notifications = notificationsList,
                        onBack = { currentScreen = "home" },
                        onHomeClick = { currentScreen = "home" },
                        onSymptomsClick = { currentScreen = "symptom_checker" },
                        onReportsClick = { currentScreen = "upload_history" },
                        onProfileClick = { currentScreen = "profile" }
                    )
                    "symptom_checker" -> SymptomCheckerScreen(
                        onBack = { currentScreen = "home" },
                        onContinue = { area -> 
                            affectedArea = area
                            currentScreen = "describe_symptoms" 
                        }
                    )
                    "describe_symptoms" -> DescribeSymptomsScreen(
                        onBack = { currentScreen = "symptom_checker" },
                        onContinue = { symptoms -> 
                            selectedSymptomsState.clear()
                            selectedSymptomsState.addAll(symptoms)
                            currentScreen = "severity" 
                        },
                        availableSymptoms = allSymptoms
                    )
                    "severity" -> SeverityScreen(
                        symptomName = selectedSymptomsState.joinToString(", "),
                        onBack = { currentScreen = "describe_symptoms" },
                        onContinue = { rating -> 
                            severityRating = rating
                            currentScreen = "symptom_duration" 
                        }
                    )
                    "symptom_duration" -> SymptomDurationScreen(
                        symptomName = selectedSymptomsState.joinToString(", "),
                        onBack = { currentScreen = "severity" },
                        onContinue = { time -> 
                            duration = time
                            currentScreen = "additional_info" 
                        }
                    )
                    "additional_info" -> AdditionalInfoScreen(
                        onBack = { currentScreen = "symptom_duration" },
                        onContinue = { fever, medication, start, details -> 
                            hasFever = fever
                            takenMedication = medication
                            startType = start
                            additionalDetails = details
                            currentScreen = "review_input" 
                        }
                    )
                    "review_input" -> {
                        val severityText = when (severityRating) {
                            in 1..3 -> "Mild"
                            in 4..6 -> "Moderate"
                            else -> "Severe"
                        }
                        
                        val feverText = if (hasFever == true) "Fever: Yes" else "Fever: No"
                        val medText = if (takenMedication == true) "Medication: Yes" else "Medication: No"
                        
                        ReviewInputScreen(
                            affectedAreas = affectedArea,
                            symptoms = selectedSymptomsState.joinToString(", ") { "$it ($severityRating/10)" },
                            severity = "$severityRating/10 - $severityText",
                            duration = duration,
                            additionalInfo = "$feverText, $medText",
                            onBack = { currentScreen = "additional_info" },
                            onEdit = { screen ->
                                currentScreen = when(screen) {
                                    "affected_areas" -> "symptom_checker"
                                    "symptoms" -> "describe_symptoms"
                                    "severity" -> "severity"
                                    "duration" -> "symptom_duration"
                                    "additional_info" -> "additional_info"
                                    else -> "review_input"
                                }
                            },
                            onAnalyze = { currentScreen = "analyzing" }
                        )
                    }
                    "analyzing" -> AnalyzingSymptomsScreen(
                        onBack = { currentScreen = "review_input" },
                        onAnalysisComplete = { currentScreen = "analysis_result" }
                    )
                    "analysis_result" -> {
                        val result = if (selectedSymptomsState.any { it.contains("cold", ignoreCase = true) || it.contains("cough", ignoreCase = true) }) {
                            AnalysisResult(
                                condition = "Common Cold",
                                probability = 78,
                                description = "A viral infection of your nose and throat (upper respiratory tract). It's usually harmless, although it might not feel that way.",
                                riskLevel = "Low Risk",
                                keyFindings = listOf(
                                    "Symptoms consistent with viral upper respiratory infection",
                                    "No indicators of bacterial infection",
                                    "Duration and severity within normal range",
                                    "Self-care measures recommended"
                                )
                            )
                        } else {
                            AnalysisResult(
                                condition = "General Malaise",
                                probability = 60,
                                description = "A general feeling of discomfort, illness, or uneasiness whose exact cause is difficult to identify.",
                                riskLevel = "Low Risk",
                                keyFindings = listOf(
                                    "Symptoms are non-specific.",
                                    "No clear indicators of a specific condition.",
                                    "Monitoring symptoms is recommended."
                                )
                            )
                        }
                        AnalysisResultScreen(
                            result = result,
                            onBack = { currentScreen = "review_input" },
                            onConsultDoctor = { 
                                previousScreen = "analysis_result"
                                currentScreen = "find_doctor" 
                            },
                            onSaveReport = { currentScreen = "download_report" },
                            onShareResults = { currentScreen = "share_results" },
                            onBottomNavClick = { item ->
                                when(item) {
                                    "Home" -> currentScreen = "home"
                                    "Reports" -> currentScreen = "upload_history"
                                    "Profile" -> currentScreen = "profile"
                                }
                            }
                        )
                    }
                    "download_report" -> DownloadReportScreen(
                        onBack = { currentScreen = "analysis_result" },
                        onDownload = { /* Handle download action */ },
                        onBottomNavClick = { item ->
                            when(item) {
                                "Home" -> currentScreen = "home"
                                "Symptoms" -> currentScreen = "analysis_result"
                                "Reports" -> currentScreen = "upload_history"
                                "Profile" -> currentScreen = "profile"
                            }
                        }
                    )
                    "share_results" -> ShareResultsScreen(
                        onBack = { currentScreen = "analysis_result" },
                        onHomeClick = { currentScreen = "home" },
                        onReportsClick = { currentScreen = "upload_report" },
                        onProfileClick = { currentScreen = "profile" }
                    )
                    "find_doctor" -> FindDoctorScreen(
                        onBack = { currentScreen = previousScreen },
                        onHomeClick = { currentScreen = "home" },
                        onReportsClick = { currentScreen = "upload_report" },
                        onProfileClick = { currentScreen = "profile" },
                        doctors = allDoctors
                    )
                    "upload_report" -> UploadReportScreen(
                        onBack = { currentScreen = "home" },
                        onFileSelected = { uri -> 
                            // Here we could store the URI if needed
                            currentScreen = "report_analysis" 
                        },
                        onViewHistoryClick = { currentScreen = "upload_history" },
                        onHomeClick = { currentScreen = "home" },
                        onSymptomsClick = { currentScreen = "symptom_checker" },
                        onReportsClick = { currentScreen = "upload_history" },
                        onProfileClick = { currentScreen = "profile" }
                    )
                    "report_analysis" -> ReportAnalysisResultScreen(
                        onBack = { currentScreen = "upload_report" },
                        onSaveToHistory = { prediction ->
                            currentScreen = "upload_history"
                        },
                        onConsultDoctor = {
                            previousScreen = "report_analysis"
                            currentScreen = "find_doctor"
                        },
                        onBottomNavClick = { item ->
                            when(item) {
                                "Home" -> currentScreen = "home"
                                "Symptoms" -> currentScreen = "symptom_checker"
                                "Reports" -> currentScreen = "upload_history"
                                "Profile" -> currentScreen = "profile"
                            }
                        }
                    )
                    "upload_history" -> UploadHistoryScreen(
                        onBack = { currentScreen = "home" },
                        onAddClick = { currentScreen = "upload_report" },
                        onBottomNavClick = { item ->
                            when(item) {
                                "Home" -> currentScreen = "home"
                                "Symptoms" -> currentScreen = "symptom_checker"
                                "Reports" -> currentScreen = "upload_history"
                                "Profile" -> currentScreen = "profile"
                            }
                        }
                    )
                    "profile" -> ProfileScreen(
                        name = profileName,
                        email = profileEmail,
                        phone = profilePhone,
                        dob = profileDob,
                        gender = profileGender,
                        imageUri = profileImageUri,
                        onBack = { currentScreen = "home" },
                        onEditClick = { currentScreen = "edit_profile" },
                        onAppSettingsClick = { currentScreen = "settings" },
                        onHelpClick = { currentScreen = "help_faq" },
                        onLogout = { currentScreen = "login" },
                        onHomeClick = { currentScreen = "home" },
                        onSymptomsClick = { currentScreen = "symptom_checker" },
                        onReportsClick = { currentScreen = "upload_history" }
                    )
                    "help_faq" -> HelpAndFaqScreen(
                        onBack = { currentScreen = "profile" },
                        onContactSupport = { /* Handle */ },
                        onChat = { /* Handle */ }
                    )
                    "edit_profile" -> EditProfileScreen(
                        initialName = profileName,
                        initialEmail = profileEmail,
                        initialPhone = profilePhone,
                        initialDob = profileDob,
                        initialGender = profileGender,
                        initialImageUri = profileImageUri,
                        onBack = { currentScreen = "profile" },
                        onSave = { name, email, phone, dob, gender, imageUri ->
                            profileName = name
                            profileEmail = email
                            profilePhone = phone
                            profileDob = dob
                            profileGender = gender
                            profileImageUri = imageUri
                            currentScreen = "profile"
                        }
                    )
                    "settings" -> SettingsScreen(
                        isDarkMode = isDarkMode,
                        onThemeChange = { isDarkMode = it },
                        onBack = { currentScreen = "profile" },
                        onHomeClick = { currentScreen = "home" },
                        onSymptomsClick = { currentScreen = "symptom_checker" },
                        onReportsClick = { currentScreen = "upload_history" },
                        onProfileClick = { currentScreen = "profile" }
                    )
                }
            }
        }
    }
}
