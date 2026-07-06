package com.example.glow9.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.glow9.Glow9SDK
import com.example.glow9.auth.UserProfile
import com.example.glow9.db.ContractionLog
import com.example.glow9.db.CycleLog
import com.example.glow9.db.KickLog
import com.example.glow9.db.SymptomLog
import com.example.glow9.db.VaccinationLog
import com.example.glow9.db.PrescriptionLog
import com.example.glow9.db.VitalLog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DashboardViewModel(private val sdk: Glow9SDK) : ViewModel() {
    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile

    private val _recentSymptoms = MutableStateFlow<List<SymptomLog>>(emptyList())
    val recentSymptoms: StateFlow<List<SymptomLog>> = _recentSymptoms

    private val _recentKicks = MutableStateFlow<List<KickLog>>(emptyList())
    val recentKicks: StateFlow<List<KickLog>> = _recentKicks

    private val _recentContractions = MutableStateFlow<List<ContractionLog>>(emptyList())
    val recentContractions: StateFlow<List<ContractionLog>> = _recentContractions

    private val _cycles = MutableStateFlow<List<CycleLog>>(emptyList())
    val cycles: StateFlow<List<CycleLog>> = _cycles

    private val _vaccinations = MutableStateFlow<List<VaccinationLog>>(emptyList())
    val vaccinations: StateFlow<List<VaccinationLog>> = _vaccinations

    private val _prescriptions = MutableStateFlow<List<PrescriptionLog>>(emptyList())
    val prescriptions: StateFlow<List<PrescriptionLog>> = _prescriptions

    private val _vitals = MutableStateFlow<List<VitalLog>>(emptyList())
    val vitals: StateFlow<List<VitalLog>> = _vitals

    private val _healthFacilities = MutableStateFlow<List<com.example.glow9.models.HealthFacility>>(emptyList())
    val healthFacilities: StateFlow<List<com.example.glow9.models.HealthFacility>> = _healthFacilities

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _userProfile.value = sdk.repository.getUser()
            _recentSymptoms.value = sdk.repository.getSymptoms().take(5)
            _recentKicks.value = sdk.repository.getRecentKicks()
            _recentContractions.value = sdk.repository.getContractions()
            _cycles.value = sdk.repository.getCycles()
            _vaccinations.value = sdk.repository.getVaccinations()
            _prescriptions.value = sdk.repository.getActivePrescriptions()
            _vitals.value = sdk.repository.getLatestVitals()
            _healthFacilities.value = sdk.repository.getHealthFacilities()
        }
    }

    fun logVital(type: String, value1: Double, value2: Double?, unit: String) {
        viewModelScope.launch {
            sdk.repository.logVital(type, value1, value2, unit)
            loadData()
        }
    }

    fun logSymptom(name: String, intensity: Long, notes: String?) {
        viewModelScope.launch {
            sdk.repository.logSymptom(name, intensity, notes)
            loadData()
        }
    }

    fun startKickSession() {
        viewModelScope.launch {
            sdk.repository.startKickSession()
            loadData()
        }
    }

    fun recordKick() {
        viewModelScope.launch {
            sdk.repository.recordKick()
            loadData()
        }
    }

    fun logContraction(startTime: Long, endTime: Long, interval: Long?) {
        viewModelScope.launch {
            sdk.repository.logContraction(startTime, endTime, interval)
            loadData()
        }
    }

    fun logCycle(startDate: String, endDate: String?, notes: String?) {
        viewModelScope.launch {
            sdk.repository.logCycle(startDate, endDate, notes)
            loadData()
        }
    }

    fun markVaccinationDone(id: Long, date: String) {
        viewModelScope.launch {
            sdk.repository.updateVaccinationStatus(id, "COMPLETED", date)
            loadData()
        }
    }

    fun addPrescription(name: String, dosage: String?, frequency: String?, doses: Long?, prescribedBy: String?, reminderTime: String?) {
        viewModelScope.launch {
            sdk.repository.addPrescription(name, dosage, frequency, doses, prescribedBy, null, reminderTime)
            loadData()
        }
    }

    fun deletePrescription(id: Long) {
        viewModelScope.launch {
            sdk.repository.deletePrescription(id)
            loadData()
        }
    }
}
