package com.example.glow9.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.glow9.R
import com.example.glow9.auth.SubscriptionTier
import com.example.glow9.auth.SAProvince
import com.example.glow9.auth.MaternityStatus
import com.example.glow9.auth.UserProfile
import com.example.glow9.db.KickLog
import com.example.glow9.db.ContractionLog
import com.example.glow9.db.VaccinationLog
import com.example.glow9.db.PrescriptionLog
import com.example.glow9.db.VitalLog
import com.example.glow9.notifications.NotificationHelper
import com.example.glow9.ui.theme.Glow9Theme
import com.example.glow9.models.HealthFacility
import com.example.glow9.models.FacilityType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {
    val userProfile by viewModel.userProfile.collectAsState()
    val symptoms by viewModel.recentSymptoms.collectAsState()
    val kicks by viewModel.recentKicks.collectAsState()
    val contractions by viewModel.recentContractions.collectAsState()
    val vaccinations by viewModel.vaccinations.collectAsState()
    val prescriptions by viewModel.prescriptions.collectAsState()
    val vitals by viewModel.vitals.collectAsState()

    var activeScreen by remember { mutableStateOf<String?>(null) }

    when (activeScreen) {
        "kick_counter" -> {
            KickCounterScreen(
                recentKicks = kicks,
                onStartSession = { viewModel.startKickSession() },
                onRecordKick = { viewModel.recordKick() },
                onBack = { activeScreen = null }
            )
        }
        "contraction_timer" -> {
            ContractionTimerScreen(
                recentContractions = contractions,
                onLogContraction = { start, end, interval -> viewModel.logContraction(start, end, interval) },
                onBack = { activeScreen = null }
            )
        }
        "telehealth" -> {
            TelehealthScreen(onBack = { activeScreen = null })
        }
        "mental_health" -> {
            MentalHealthScreen(onBack = { activeScreen = null })
        }
        "vaccination_tracker" -> {
            val context = LocalContext.current
            val notificationHelper = remember { NotificationHelper(context) }
            VaccinationTrackerScreen(
                vaccinations = vaccinations,
                onMarkDone = { id, date, name ->
                    viewModel.markVaccinationDone(id, date)
                    notificationHelper.showVaccinationNotification(name, "Administered on $date")
                },
                onBack = { activeScreen = null }
            )
        }
        "pharmacy" -> {
            val context = LocalContext.current
            val notificationHelper = remember { NotificationHelper(context) }
            PharmacyScreen(
                prescriptions = prescriptions,
                onAddPrescription = { name, dosage, freq, doses, doctor, reminder ->
                    viewModel.addPrescription(name, dosage, freq, doses, doctor, reminder)
                    reminder?.let { notificationHelper.scheduleMedicineReminder(name, dosage, it) }
                },
                onDelete = { id -> viewModel.deletePrescription(id) },
                onBack = { activeScreen = null }
            )
        }
        "vitals" -> {
            VitalsLogScreen(
                vitals = vitals,
                onLogVital = { type, v1, v2, unit -> viewModel.logVital(type, v1, v2, unit) },
                onBack = { activeScreen = null }
            )
        }
        "health_services_map" -> {
            val facilities by viewModel.healthFacilities.collectAsState()
            HealthServicesMapScreen(
                facilities = facilities,
                onBack = { activeScreen = null }
            )
        }
        else -> {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(stringResource(R.string.title_dashboard)) },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
            ) { padding ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        UserProfileCard(userProfile)
                    }

                    item {
                        HealthScoreCard(vitals)
                    }

                    if (userProfile?.medicalAidProvider != null) {
                        item {
                            MedicalAidCard(userProfile)
                        }
                    }

                    item {
                        Text(
                            text = stringResource(R.string.title_tracker),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { activeScreen = "vaccination_tracker" },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(stringResource(R.string.btn_vaccination_tracker))
                            }
                            Button(
                                onClick = { activeScreen = "health_services_map" },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Nearby Services")
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.logSymptom("Nausea", 3, "Morning") },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(stringResource(R.string.btn_log_symptom))
                            }
                        }
                    }

                    item {
                        Text(
                            text = stringResource(R.string.title_tools),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ElevatedCard(
                                onClick = { activeScreen = "kick_counter" },
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(Modifier.padding(16.dp), contentAlignment = Alignment.Center) {
                                    Text(stringResource(R.string.btn_kick_counter))
                                }
                            }
                            ElevatedCard(
                                onClick = { activeScreen = "contraction_timer" },
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(Modifier.padding(16.dp), contentAlignment = Alignment.Center) {
                                    Text(stringResource(R.string.btn_contraction_timer))
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = "Health Services (Premium/VIP)",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { activeScreen = "telehealth" },
                                modifier = Modifier.weight(1f),
                                enabled = userProfile?.tier != SubscriptionTier.FREE
                            ) {
                                Text("Telehealth")
                            }
                            Button(
                                onClick = { activeScreen = "mental_health" },
                                modifier = Modifier.weight(1f),
                                enabled = userProfile?.tier == SubscriptionTier.VIP
                            ) {
                                Text("Mental Health")
                            }
                        }
                    }

                    item {
                        PharmacyCard(
                            prescriptions = prescriptions,
                            onNavigate = { activeScreen = "pharmacy" }
                        )
                    }

                    item {
                        VitalsCard(
                            vitals = vitals,
                            onNavigate = { activeScreen = "vitals" }
                        )
                    }

                    item {
                        Text(
                            text = "Recent Symptoms",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    items(symptoms) { symptom ->
                        ListItem(
                            headlineContent = { Text(symptom.symptomName) },
                            supportingContent = { Text("Intensity: ${symptom.intensity}") },
                            trailingContent = { Text(symptom.notes ?: "") }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthServicesMapScreen(
    facilities: List<HealthFacility>,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nearby Health Services") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Health Facilities in your area (Sandton/Rosebank)", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            
            // Placeholder for real Google Maps view
            Card(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("MAP VIEW (Google Maps SDK Placeholder)")
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(facilities) { facility ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        ListItem(
                            headlineContent = { Text(facility.name) },
                            supportingContent = { 
                                Column {
                                    Text(facility.address)
                                    Text("Tel: ${facility.phoneNumber ?: "N/A"}")
                                }
                            },
                            leadingContent = {
                                Icon(
                                    when (facility.type) {
                                        FacilityType.GP -> Icons.Default.Person
                                        FacilityType.GYNAECOLOGIST -> Icons.Default.Face
                                        FacilityType.PHARMACY -> Icons.Default.ShoppingCart
                                        FacilityType.DERMATOLOGIST -> Icons.Default.AccountBox
                                    },
                                    contentDescription = null
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KickCounterScreen(
    recentKicks: List<KickLog>,
    onStartSession: () -> Unit,
    onRecordKick: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.btn_kick_counter)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val currentSession = recentKicks.firstOrNull()
            
            Text(
                text = "Kicks this session: ${currentSession?.kickCount ?: 0}",
                style = MaterialTheme.typography.headlineLarge
            )
            
            Spacer(Modifier.height(32.dp))
            
            Button(
                onClick = onRecordKick,
                modifier = Modifier.size(200.dp),
                shape = MaterialTheme.shapes.extraLarge
            ) {
                Text("TAP TO RECORD KICK")
            }
            
            Spacer(Modifier.height(16.dp))
            
            OutlinedButton(onClick = onStartSession) {
                Text("Start New Session")
            }
            
            Spacer(Modifier.height(32.dp))
            
            Text("Recent Sessions", style = MaterialTheme.typography.titleMedium)
            
            LazyColumn {
                items(recentKicks) { log ->
                    ListItem(
                        headlineContent = { Text("${log.kickCount} kicks") },
                        supportingContent = { Text("Duration: ${log.durationMinutes ?: 0} min") }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContractionTimerScreen(
    recentContractions: List<ContractionLog>,
    onLogContraction: (Long, Long, Long?) -> Unit,
    onBack: () -> Unit
) {
    var timerRunning by remember { mutableStateOf(false) }
    var startTime by remember { mutableStateOf(0L) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contraction Timer") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    if (timerRunning) {
                        val endTime = System.currentTimeMillis()
                        val lastContraction = recentContractions.firstOrNull()
                        val interval = lastContraction?.let { (startTime - it.startTime) / 1000 }
                        onLogContraction(startTime, endTime, interval)
                        timerRunning = false
                    } else {
                        startTime = System.currentTimeMillis()
                        timerRunning = true
                    }
                },
                modifier = Modifier.size(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (timerRunning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (timerRunning) "STOP" else "START CONTRACTION")
            }

            Spacer(Modifier.height(32.dp))

            Text("History", style = MaterialTheme.typography.titleMedium)

            LazyColumn {
                items(recentContractions) { log ->
                    ListItem(
                        headlineContent = { Text("Duration: ${log.durationSeconds}s") },
                        supportingContent = { Text("Interval: ${log.intervalSeconds ?: 0}s") }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VaccinationTrackerScreen(
    vaccinations: List<VaccinationLog>,
    onMarkDone: (Long, String, String) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.title_vaccination_tracker)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vaccinations) { vaccine ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (vaccine.status == "COMPLETED") 
                            MaterialTheme.colorScheme.surfaceVariant 
                        else 
                            MaterialTheme.colorScheme.surface
                    )
                ) {
                    ListItem(
                        headlineContent = { Text(vaccine.vaccineName) },
                        supportingContent = { 
                            Column {
                                Text("Recommended: ${vaccine.notes ?: ""}")
                                if (vaccine.status == "COMPLETED") {
                                    Text("Done on: ${vaccine.administeredDate ?: ""}", color = MaterialTheme.colorScheme.primary)
                                } else {
                                    Text("Due Date: ${vaccine.dueDate}", color = MaterialTheme.colorScheme.error)
                                }
                            }
                        },
                        trailingContent = {
                            if (vaccine.status != "COMPLETED") {
                                Button(onClick = { 
                                    onMarkDone(vaccine.id, "2024-05-15", vaccine.vaccineName)
                                }) {
                                    Text("Done")
                                }
                            } else {
                                Text("✅", style = MaterialTheme.typography.headlineSmall)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun PharmacyCard(prescriptions: List<PrescriptionLog>, onNavigate: () -> Unit) {
    Card(
        onClick = onNavigate,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        ListItem(
            headlineContent = { Text("Pharmacy & Medicine") },
            supportingContent = { Text("${prescriptions.size} active medicines") },
            leadingContent = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PharmacyScreen(
    prescriptions: List<PrescriptionLog>,
    onAddPrescription: (String, String, String, Long, String, String?) -> Unit,
    onDelete: (Long) -> Unit,
    onBack: () -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pharmacy") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Medicine")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (prescriptions.isEmpty()) {
                Text("No active medicines logged.", style = MaterialTheme.typography.bodyLarge)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(prescriptions) { med ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            ListItem(
                                headlineContent = { Text(med.medicineName) },
                                supportingContent = { 
                                    Column {
                                        Text("${med.dosage ?: ""} - ${med.frequency ?: ""}")
                                        if (med.reminderTime != null) {
                                            Text("Reminder: ${med.reminderTime}", color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                },
                                trailingContent = {
                                    IconButton(onClick = { onDelete(med.id) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }

        if (showAddDialog) {
            var name by remember { mutableStateOf("") }
            var dosage by remember { mutableStateOf("") }
            var freq by remember { mutableStateOf("") }
            var reminderTime by remember { mutableStateOf("") }

            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text("Add Medication") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextField(value = name, onValueChange = { name = it }, label = { Text("Medicine Name") })
                        TextField(value = dosage, onValueChange = { dosage = it }, label = { Text("Dosage (e.g. 500mg)") })
                        TextField(value = freq, onValueChange = { freq = it }, label = { Text("Frequency (e.g. Twice daily)") })
                        TextField(value = reminderTime, onValueChange = { reminderTime = it }, label = { Text("Reminder (HH:mm)") })
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (name.isNotBlank()) {
                            onAddPrescription(name, dosage, freq, 30L, "General Practitioner", reminderTime.ifBlank { null })
                            showAddDialog = false
                        }
                    }) {
                        Text("Add")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelehealthScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Telehealth (Premium)") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Book a consultation with our experts.", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("General Practitioner", style = MaterialTheme.typography.titleMedium)
                    Text("Available now")
                    Button(onClick = { /* TODO */ }, modifier = Modifier.padding(top = 8.dp)) {
                        Text("Connect Now")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MentalHealthScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Concierge & Mental Health (VIP)") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Dedicated support for your mental well-being.", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(16.dp))
            ListItem(
                headlineContent = { Text("Chat with a Midwife") },
                supportingContent = { Text("24/7 VIP Concierge") },
                trailingContent = { Button(onClick = {}) { Text("Chat") } }
            )
        }
    }
}

@Composable
fun MedicalAidCard(user: UserProfile?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.title_medical_aid),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(text = stringResource(R.string.label_medical_aid_provider), style = MaterialTheme.typography.labelSmall)
                    Text(text = user?.medicalAidProvider ?: "---", style = MaterialTheme.typography.bodyLarge)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = stringResource(R.string.label_medical_aid_plan), style = MaterialTheme.typography.labelSmall)
                    Text(text = user?.medicalAidPlan ?: "---", style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(text = stringResource(R.string.label_medical_aid_number), style = MaterialTheme.typography.labelSmall)
            Text(text = user?.medicalAidNumber ?: "---", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Composable
fun UserProfileCard(user: UserProfile?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = user?.fullName ?: "Welcome to Glow9",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = when (user?.tier) {
                    SubscriptionTier.PREMIUM -> stringResource(R.string.tier_premium)
                    SubscriptionTier.VIP -> stringResource(R.string.tier_vip)
                    else -> stringResource(R.string.tier_free)
                },
                style = MaterialTheme.typography.labelMedium
            )
            user?.dueDate?.let {
                Spacer(Modifier.height(8.dp))
                Text("Due Date: $it")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    Glow9Theme {
        // Mock User
        val mockUser = UserProfile(
            id = 1L,
            fullName = "Thapelo",
            email = "thapelo@example.com",
            province = SAProvince.GAUTENG,
            maternityStatus = MaternityStatus.PREGNANT,
            dueDate = "2024-12-25",
            tier = SubscriptionTier.VIP
        )
        
        // We can't easily mock the ViewModel here without more setup, 
        // but we can preview the individual screens.
        KickCounterScreen(
            recentKicks = listOf(KickLog(1L, 0L, null, 10L, 30L)),
            onStartSession = {},
            onRecordKick = {},
            onBack = {}
        )
    }
}

@Composable
fun HealthScoreCard(vitals: List<VitalLog>) {
    val score = remember(vitals) {
        if (vitals.isEmpty()) 0 else {
            // Very basic heuristic for demo: count recent entries
            (vitals.size * 10).coerceAtMost(100)
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Your Health Score", style = MaterialTheme.typography.titleMedium)
                Text("Keep logging to improve accuracy", style = MaterialTheme.typography.bodySmall)
            }
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { score / 100f },
                    modifier = Modifier.size(64.dp),
                    strokeWidth = 8.dp,
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.1f)
                )
                Text("$score%", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun VitalsCard(vitals: List<VitalLog>, onNavigate: () -> Unit) {
    Card(
        onClick = onNavigate,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        ListItem(
            headlineContent = { Text("Health Vitals") },
            supportingContent = { 
                val lastWeight = vitals.lastOrNull { it.type == "WEIGHT" }
                val lastBP = vitals.lastOrNull { it.type == "BP" }
                Text(buildString {
                    if (lastWeight != null) append("Weight: ${lastWeight.value1}kg ")
                    if (lastBP != null) append("BP: ${lastBP.value1.toInt()}/${lastBP.value2?.toInt()}")
                    if (isEmpty()) append("No vitals logged yet")
                })
            },
            leadingContent = { Icon(Icons.Default.Favorite, contentDescription = null) },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VitalsLogScreen(
    vitals: List<VitalLog>,
    onLogVital: (String, Double, Double?, String) -> Unit,
    onBack: () -> Unit
) {
    var showAddDialog by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Vitals") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { showAddDialog = "WEIGHT" }, modifier = Modifier.weight(1f)) {
                    Text("Log Weight")
                }
                Button(onClick = { showAddDialog = "BP" }, modifier = Modifier.weight(1f)) {
                    Text("Log BP")
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            Text("Recent History", style = MaterialTheme.typography.titleMedium)
            
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(vitals) { log ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        ListItem(
                            headlineContent = { 
                                Text(when(log.type) {
                                    "BP" -> "Blood Pressure"
                                    "WEIGHT" -> "Weight"
                                    else -> log.type
                                })
                            },
                            supportingContent = {
                                Text(if (log.type == "BP") "${log.value1.toInt()}/${log.value2?.toInt()} ${log.unit}" else "${log.value1} ${log.unit}")
                            }
                        )
                    }
                }
            }
        }

        if (showAddDialog != null) {
            var val1 by remember { mutableStateOf("") }
            var val2 by remember { mutableStateOf("") }

            AlertDialog(
                onDismissRequest = { showAddDialog = null },
                title = { Text("Log ${showAddDialog?.lowercase()?.replaceFirstChar { it.uppercase() }}") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextField(
                            value = val1,
                            onValueChange = { val1 = it },
                            label = { Text(if (showAddDialog == "BP") "Systolic (mmHg)" else "Weight (kg)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true
                        )
                        if (showAddDialog == "BP") {
                            TextField(
                                value = val2,
                                onValueChange = { val2 = it },
                                label = { Text("Diastolic (mmHg)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true
                            )
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        val v1 = val1.toDoubleOrNull() ?: 0.0
                        val v2 = val2.toDoubleOrNull()
                        val unit = if (showAddDialog == "BP") "mmHg" else "kg"
                        onLogVital(showAddDialog!!, v1, v2, unit)
                        showAddDialog = null
                    }) {
                        Text("Save")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = null }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
