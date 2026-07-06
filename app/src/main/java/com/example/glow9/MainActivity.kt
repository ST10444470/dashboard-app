package com.example.glow9

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.glow9.notifications.NotificationHelper
import com.example.glow9.ui.dashboard.DashboardScreen
import com.example.glow9.ui.dashboard.DashboardViewModel
import com.example.glow9.ui.theme.Glow9Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Glow9Theme {
                val context = LocalContext.current
                val notificationHelper = remember { NotificationHelper(context) }
                
                var hasNotificationPermission by remember {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        mutableStateOf(
                            ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.POST_NOTIFICATIONS
                            ) == PackageManager.PERMISSION_GRANTED
                        )
                    } else {
                        mutableStateOf(true)
                    }
                }

                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission(),
                    onResult = { isGranted ->
                        hasNotificationPermission = isGranted
                    }
                )

                LaunchedEffect(Unit) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }

                val app = application as Glow9App
                val viewModel: DashboardViewModel = viewModel(
                    factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            return DashboardViewModel(app.sdk) as T
                        }
                    }
                )

                // Inject Mock User for UI testing
                LaunchedEffect(Unit) {
                    val repository = app.sdk.repository
                    if (repository.getUser() == null) {
                        repository.insertUser(
                            com.example.glow9.auth.UserProfile(
                                id = 1,
                                fullName = "Thapelo Mokoena",
                                email = "thapelo@example.co.za",
                                province = com.example.glow9.auth.SAProvince.GAUTENG,
                                maternityStatus = com.example.glow9.auth.MaternityStatus.PREGNANT,
                                dueDate = "2024-12-25",
                                tier = com.example.glow9.auth.SubscriptionTier.VIP,
                                medicalAidProvider = "Discovery Health",
                                medicalAidPlan = "Classic Priority",
                                medicalAidNumber = "9876543210"
                            )
                        )
                        
                        // Seed Vaccination Schedule (SA Road to Health)
                        repository.insertVaccination("BCG (Tuberculosis)", "2024-03-01", "Birth")
                        repository.insertVaccination("OPV(0) (Polio)", "2024-03-01", "Birth")
                        repository.insertVaccination("RV(1) (Rotavirus)", "2024-04-12", "6 Weeks")
                        repository.insertVaccination("DTaP-IPV-Hib-HBV(1)", "2024-04-12", "6 Weeks")
                        repository.insertVaccination("PCV(1)", "2024-04-12", "6 Weeks")
                        repository.insertVaccination("RV(2)", "2024-05-10", "10 Weeks")
                        repository.insertVaccination("DTaP-IPV-Hib-HBV(2)", "2024-05-10", "10 Weeks")
                        repository.insertVaccination("DTaP-IPV-Hib-HBV(3)", "2024-06-07", "14 Weeks")
                        repository.insertVaccination("PCV(2)", "2024-06-07", "14 Weeks")
                        repository.insertVaccination("Measles(1)", "2024-09-01", "6 Months")
                        repository.insertVaccination("PCV(3)", "2024-12-01", "9 Months")

                        // Test Notification for the first due vaccine
                        notificationHelper.showVaccinationNotification(
                            "BCG (Tuberculosis)",
                            "Birth (Today)"
                        )

                        viewModel.loadData()
                    }
                }

                DashboardScreen(viewModel)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Glow9Theme {
        Greeting("Android")
    }
}