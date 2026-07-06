package com.example.glow9.repository

import com.example.glow9.db.Glow9Database
import com.example.glow9.auth.UserProfile as DomainUserProfile
import com.example.glow9.auth.SAProvince
import com.example.glow9.auth.MaternityStatus
import com.example.glow9.auth.SubscriptionTier
import app.cash.sqldelight.db.SqlDriver
import kotlinx.datetime.Clock

class Glow9Repository(driver: SqlDriver) {
    private val database = Glow9Database(driver)
    private val dbQuery = database.glow9Queries

    private fun nowMillis(): Long = Clock.System.now().toEpochMilliseconds()

    fun getUser(): DomainUserProfile? {
        val user = dbQuery.getUser().executeAsOneOrNull() ?: return null
        return DomainUserProfile(
            id = user.id,
            fullName = user.fullName,
            email = user.email,
            province = try { SAProvince.valueOf(user.province) } catch(e: Exception) { SAProvince.GAUTENG },
            maternityStatus = try { MaternityStatus.valueOf(user.maternityStatus) } catch(e: Exception) { MaternityStatus.OTHER },
            dueDate = user.dueDate,
            lastPeriodDate = user.lastPeriodDate,
            tier = try { SubscriptionTier.valueOf(user.tier) } catch(e: Exception) { SubscriptionTier.FREE },
            medicalAidProvider = user.medicalAidProvider,
            medicalAidNumber = user.medicalAidNumber,
            medicalAidPlan = user.medicalAidPlan
        )
    }

    fun insertUser(user: DomainUserProfile) {
        dbQuery.insertUser(
            id = user.id,
            fullName = user.fullName,
            email = user.email,
            province = user.province.name,
            maternityStatus = user.maternityStatus.name,
            dueDate = user.dueDate,
            lastPeriodDate = user.lastPeriodDate,
            tier = user.tier.name,
            medicalAidProvider = user.medicalAidProvider,
            medicalAidNumber = user.medicalAidNumber,
            medicalAidPlan = user.medicalAidPlan
        )
    }

    // Symptom Tracking
    fun logSymptom(name: String, intensity: Long, notes: String?) {
        dbQuery.insertSymptom(name, intensity, notes, nowMillis())
    }

    fun getSymptoms() = dbQuery.getSymptoms().executeAsList()

    // Kick Counter
    fun startKickSession() {
        dbQuery.startKickSession(nowMillis())
    }

    fun recordKick() {
        val latest = dbQuery.getLatestKicks().executeAsList().firstOrNull() ?: return
        val now = nowMillis()
        val duration = (now - latest.sessionStart) / 60000L
        dbQuery.updateKickCount(
            now,
            duration,
            latest.id
        )
    }

    fun getRecentKicks() = dbQuery.getLatestKicks().executeAsList()

    // Contraction Timer
    fun logContraction(startTime: Long, endTime: Long, interval: Long?) {
        val duration = (endTime - startTime) / 1000
        dbQuery.insertContraction(startTime, endTime, duration, interval)
    }

    fun getContractions() = dbQuery.getContractions().executeAsList()

    // Cycle Tracking
    fun logCycle(startDate: String, endDate: String?, notes: String?) {
        dbQuery.insertCycle(startDate, endDate, notes)
    }

    fun getCycles() = dbQuery.getCycles().executeAsList()

    // Vaccination Tracking
    fun insertVaccination(name: String, dueDate: String, notes: String?) {
        dbQuery.insertVaccination(name, dueDate, null, "PENDING", notes)
    }

    fun getVaccinations() = dbQuery.getVaccinations().executeAsList()

    fun updateVaccinationStatus(id: Long, status: String, administeredDate: String?) {
        dbQuery.updateVaccinationStatus(status, administeredDate, id)
    }

    // Pharmacy & Medicine
    fun addPrescription(name: String, dosage: String?, frequency: String?, doses: Long?, prescribedBy: String?, imageUrl: String?, reminderTime: String?) {
        dbQuery.insertPrescription(name, dosage, frequency, doses, prescribedBy, imageUrl, reminderTime, "ACTIVE")
    }

    fun getActivePrescriptions() = dbQuery.getPrescriptions().executeAsList()

    fun deletePrescription(id: Long) {
        dbQuery.deletePrescription(id)
    }

    // Vitals Tracking
    fun logVital(type: String, value1: Double, value2: Double?, unit: String) {
        dbQuery.insertVital(type, value1, value2, unit, nowMillis())
    }

    fun getLatestVitals() = dbQuery.getLatestVitals().executeAsList()

    // Health Facilities (Mocked for now)
    fun getHealthFacilities(): List<com.example.glow9.models.HealthFacility> {
        return listOf(
            com.example.glow9.models.HealthFacility(
                id = "1",
                name = "Sandton Medical Center",
                type = com.example.glow9.models.FacilityType.GP,
                address = "123 Rivonia Rd, Sandton",
                latitude = -26.1076,
                longitude = 28.0567,
                phoneNumber = "011 123 4567"
            ),
            com.example.glow9.models.HealthFacility(
                id = "2",
                name = "Rosebank Pharmacy",
                type = com.example.glow9.models.FacilityType.PHARMACY,
                address = "50 Bath Ave, Rosebank",
                latitude = -26.1458,
                longitude = 28.0431,
                phoneNumber = "011 987 6543"
            ),
            com.example.glow9.models.HealthFacility(
                id = "3",
                name = "Dr. Sithole (OB-GYN)",
                type = com.example.glow9.models.FacilityType.GYNAECOLOGIST,
                address = "Sunninghill Hospital",
                latitude = -26.0286,
                longitude = 28.0701,
                phoneNumber = "011 555 0199"
            ),
            com.example.glow9.models.HealthFacility(
                id = "4",
                name = "Glow Dermatology",
                type = com.example.glow9.models.FacilityType.DERMATOLOGIST,
                address = "Morningside Clinic",
                latitude = -26.0875,
                longitude = 28.0564,
                phoneNumber = "011 444 2233"
            )
        )
    }
}
