package com.example.glow9.db

import app.cash.sqldelight.Query
import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.SqlDriver
import kotlin.Any
import kotlin.Double
import kotlin.Long
import kotlin.String

public class Glow9Queries(
  driver: SqlDriver,
) : TransacterImpl(driver) {
  public fun <T : Any> getCycles(mapper: (
    id: Long,
    startDate: String,
    endDate: String?,
    notes: String?,
  ) -> T): Query<T> = Query(626_857_874, arrayOf("CycleLog"), driver, "Glow9.sq", "getCycles",
      "SELECT CycleLog.id, CycleLog.startDate, CycleLog.endDate, CycleLog.notes FROM CycleLog ORDER BY startDate DESC") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2),
      cursor.getString(3)
    )
  }

  public fun getCycles(): Query<CycleLog> = getCycles { id, startDate, endDate, notes ->
    CycleLog(
      id,
      startDate,
      endDate,
      notes
    )
  }

  public fun <T : Any> getUser(mapper: (
    id: Long,
    fullName: String,
    email: String,
    province: String,
    maternityStatus: String,
    dueDate: String?,
    lastPeriodDate: String?,
    tier: String,
    medicalAidProvider: String?,
    medicalAidNumber: String?,
    medicalAidPlan: String?,
  ) -> T): Query<T> = Query(103_976_016, arrayOf("UserProfile"), driver, "Glow9.sq", "getUser",
      "SELECT UserProfile.id, UserProfile.fullName, UserProfile.email, UserProfile.province, UserProfile.maternityStatus, UserProfile.dueDate, UserProfile.lastPeriodDate, UserProfile.tier, UserProfile.medicalAidProvider, UserProfile.medicalAidNumber, UserProfile.medicalAidPlan FROM UserProfile LIMIT 1") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2)!!,
      cursor.getString(3)!!,
      cursor.getString(4)!!,
      cursor.getString(5),
      cursor.getString(6),
      cursor.getString(7)!!,
      cursor.getString(8),
      cursor.getString(9),
      cursor.getString(10)
    )
  }

  public fun getUser(): Query<UserProfile> = getUser { id, fullName, email, province,
      maternityStatus, dueDate, lastPeriodDate, tier, medicalAidProvider, medicalAidNumber,
      medicalAidPlan ->
    UserProfile(
      id,
      fullName,
      email,
      province,
      maternityStatus,
      dueDate,
      lastPeriodDate,
      tier,
      medicalAidProvider,
      medicalAidNumber,
      medicalAidPlan
    )
  }

  public fun <T : Any> getSymptoms(mapper: (
    id: Long,
    symptomName: String,
    intensity: Long,
    notes: String?,
    timestamp: Long,
  ) -> T): Query<T> = Query(-774_378_129, arrayOf("SymptomLog"), driver, "Glow9.sq", "getSymptoms",
      "SELECT SymptomLog.id, SymptomLog.symptomName, SymptomLog.intensity, SymptomLog.notes, SymptomLog.timestamp FROM SymptomLog ORDER BY timestamp DESC") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getString(1)!!,
      cursor.getLong(2)!!,
      cursor.getString(3),
      cursor.getLong(4)!!
    )
  }

  public fun getSymptoms(): Query<SymptomLog> = getSymptoms { id, symptomName, intensity, notes,
      timestamp ->
    SymptomLog(
      id,
      symptomName,
      intensity,
      notes,
      timestamp
    )
  }

  public fun <T : Any> getLatestKicks(mapper: (
    id: Long,
    sessionStart: Long,
    sessionEnd: Long?,
    kickCount: Long,
    durationMinutes: Long?,
  ) -> T): Query<T> = Query(646_306_689, arrayOf("KickLog"), driver, "Glow9.sq", "getLatestKicks",
      "SELECT KickLog.id, KickLog.sessionStart, KickLog.sessionEnd, KickLog.kickCount, KickLog.durationMinutes FROM KickLog ORDER BY sessionStart DESC LIMIT 10") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getLong(1)!!,
      cursor.getLong(2),
      cursor.getLong(3)!!,
      cursor.getLong(4)
    )
  }

  public fun getLatestKicks(): Query<KickLog> = getLatestKicks { id, sessionStart, sessionEnd,
      kickCount, durationMinutes ->
    KickLog(
      id,
      sessionStart,
      sessionEnd,
      kickCount,
      durationMinutes
    )
  }

  public fun <T : Any> getContractions(mapper: (
    id: Long,
    startTime: Long,
    endTime: Long,
    durationSeconds: Long,
    intervalSeconds: Long?,
  ) -> T): Query<T> = Query(1_415_376_130, arrayOf("ContractionLog"), driver, "Glow9.sq",
      "getContractions",
      "SELECT ContractionLog.id, ContractionLog.startTime, ContractionLog.endTime, ContractionLog.durationSeconds, ContractionLog.intervalSeconds FROM ContractionLog ORDER BY startTime DESC") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getLong(1)!!,
      cursor.getLong(2)!!,
      cursor.getLong(3)!!,
      cursor.getLong(4)
    )
  }

  public fun getContractions(): Query<ContractionLog> = getContractions { id, startTime, endTime,
      durationSeconds, intervalSeconds ->
    ContractionLog(
      id,
      startTime,
      endTime,
      durationSeconds,
      intervalSeconds
    )
  }

  public fun <T : Any> getVaccinations(mapper: (
    id: Long,
    vaccineName: String,
    dueDate: String,
    administeredDate: String?,
    status: String,
    notes: String?,
  ) -> T): Query<T> = Query(1_874_062_931, arrayOf("VaccinationLog"), driver, "Glow9.sq",
      "getVaccinations",
      "SELECT VaccinationLog.id, VaccinationLog.vaccineName, VaccinationLog.dueDate, VaccinationLog.administeredDate, VaccinationLog.status, VaccinationLog.notes FROM VaccinationLog ORDER BY dueDate ASC") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2)!!,
      cursor.getString(3),
      cursor.getString(4)!!,
      cursor.getString(5)
    )
  }

  public fun getVaccinations(): Query<VaccinationLog> = getVaccinations { id, vaccineName, dueDate,
      administeredDate, status, notes ->
    VaccinationLog(
      id,
      vaccineName,
      dueDate,
      administeredDate,
      status,
      notes
    )
  }

  public fun <T : Any> getPrescriptions(mapper: (
    id: Long,
    medicineName: String,
    dosage: String?,
    frequency: String?,
    remainingDoses: Long?,
    prescribedBy: String?,
    imageUrl: String?,
    reminderTime: String?,
    status: String,
  ) -> T): Query<T> = Query(-1_480_260_428, arrayOf("PrescriptionLog"), driver, "Glow9.sq",
      "getPrescriptions",
      "SELECT PrescriptionLog.id, PrescriptionLog.medicineName, PrescriptionLog.dosage, PrescriptionLog.frequency, PrescriptionLog.remainingDoses, PrescriptionLog.prescribedBy, PrescriptionLog.imageUrl, PrescriptionLog.reminderTime, PrescriptionLog.status FROM PrescriptionLog WHERE status = 'ACTIVE'") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2),
      cursor.getString(3),
      cursor.getLong(4),
      cursor.getString(5),
      cursor.getString(6),
      cursor.getString(7),
      cursor.getString(8)!!
    )
  }

  public fun getPrescriptions(): Query<PrescriptionLog> = getPrescriptions { id, medicineName,
      dosage, frequency, remainingDoses, prescribedBy, imageUrl, reminderTime, status ->
    PrescriptionLog(
      id,
      medicineName,
      dosage,
      frequency,
      remainingDoses,
      prescribedBy,
      imageUrl,
      reminderTime,
      status
    )
  }

  public fun <T : Any> getLatestVitals(mapper: (
    id: Long,
    type: String,
    value1: Double,
    value2: Double?,
    unit: String,
    timestamp: Long,
  ) -> T): Query<T> = Query(-1_123_911_725, arrayOf("VitalLog"), driver, "Glow9.sq",
      "getLatestVitals",
      "SELECT VitalLog.id, VitalLog.type, VitalLog.value1, VitalLog.value2, VitalLog.unit, VitalLog.timestamp FROM VitalLog ORDER BY timestamp DESC LIMIT 20") {
      cursor ->
    mapper(
      cursor.getLong(0)!!,
      cursor.getString(1)!!,
      cursor.getDouble(2)!!,
      cursor.getDouble(3),
      cursor.getString(4)!!,
      cursor.getLong(5)!!
    )
  }

  public fun getLatestVitals(): Query<VitalLog> = getLatestVitals { id, type, value1, value2, unit,
      timestamp ->
    VitalLog(
      id,
      type,
      value1,
      value2,
      unit,
      timestamp
    )
  }

  public fun insertUser(
    id: Long?,
    fullName: String,
    email: String,
    province: String,
    maternityStatus: String,
    dueDate: String?,
    lastPeriodDate: String?,
    tier: String,
    medicalAidProvider: String?,
    medicalAidNumber: String?,
    medicalAidPlan: String?,
  ) {
    driver.execute(954_644_405, """
        |INSERT OR REPLACE INTO UserProfile(id, fullName, email, province, maternityStatus, dueDate, lastPeriodDate, tier, medicalAidProvider, medicalAidNumber, medicalAidPlan)
        |VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """.trimMargin(), 11) {
          bindLong(0, id)
          bindString(1, fullName)
          bindString(2, email)
          bindString(3, province)
          bindString(4, maternityStatus)
          bindString(5, dueDate)
          bindString(6, lastPeriodDate)
          bindString(7, tier)
          bindString(8, medicalAidProvider)
          bindString(9, medicalAidNumber)
          bindString(10, medicalAidPlan)
        }
    notifyQueries(954_644_405) { emit ->
      emit("UserProfile")
    }
  }

  public fun insertCycle(
    startDate: String,
    endDate: String?,
    notes: String?,
  ) {
    driver.execute(-487_241_156, """
        |INSERT INTO CycleLog(startDate, endDate, notes)
        |VALUES (?, ?, ?)
        """.trimMargin(), 3) {
          bindString(0, startDate)
          bindString(1, endDate)
          bindString(2, notes)
        }
    notifyQueries(-487_241_156) { emit ->
      emit("CycleLog")
    }
  }

  public fun deleteUser() {
    driver.execute(1_753_067_943, """DELETE FROM UserProfile""", 0)
    notifyQueries(1_753_067_943) { emit ->
      emit("UserProfile")
    }
  }

  public fun insertSymptom(
    symptomName: String,
    intensity: Long,
    notes: String?,
    timestamp: Long,
  ) {
    driver.execute(1_237_213_695, """
        |INSERT INTO SymptomLog(symptomName, intensity, notes, timestamp)
        |VALUES (?, ?, ?, ?)
        """.trimMargin(), 4) {
          bindString(0, symptomName)
          bindLong(1, intensity)
          bindString(2, notes)
          bindLong(3, timestamp)
        }
    notifyQueries(1_237_213_695) { emit ->
      emit("SymptomLog")
    }
  }

  public fun startKickSession(sessionStart: Long) {
    driver.execute(1_475_477_631, """
        |INSERT INTO KickLog(sessionStart, kickCount)
        |VALUES (?, 0)
        """.trimMargin(), 1) {
          bindLong(0, sessionStart)
        }
    notifyQueries(1_475_477_631) { emit ->
      emit("KickLog")
    }
  }

  public fun updateKickCount(
    sessionEnd: Long?,
    durationMinutes: Long?,
    id: Long,
  ) {
    driver.execute(1_380_652_207,
        """UPDATE KickLog SET kickCount = kickCount + 1, sessionEnd = ?, durationMinutes = ? WHERE id = ?""",
        3) {
          bindLong(0, sessionEnd)
          bindLong(1, durationMinutes)
          bindLong(2, id)
        }
    notifyQueries(1_380_652_207) { emit ->
      emit("KickLog")
    }
  }

  public fun insertContraction(
    startTime: Long,
    endTime: Long,
    durationSeconds: Long,
    intervalSeconds: Long?,
  ) {
    driver.execute(2_017_980_044, """
        |INSERT INTO ContractionLog(startTime, endTime, durationSeconds, intervalSeconds)
        |VALUES (?, ?, ?, ?)
        """.trimMargin(), 4) {
          bindLong(0, startTime)
          bindLong(1, endTime)
          bindLong(2, durationSeconds)
          bindLong(3, intervalSeconds)
        }
    notifyQueries(2_017_980_044) { emit ->
      emit("ContractionLog")
    }
  }

  public fun insertVaccination(
    vaccineName: String,
    dueDate: String,
    administeredDate: String?,
    status: String,
    notes: String?,
  ) {
    driver.execute(508_755_739, """
        |INSERT INTO VaccinationLog(vaccineName, dueDate, administeredDate, status, notes)
        |VALUES (?, ?, ?, ?, ?)
        """.trimMargin(), 5) {
          bindString(0, vaccineName)
          bindString(1, dueDate)
          bindString(2, administeredDate)
          bindString(3, status)
          bindString(4, notes)
        }
    notifyQueries(508_755_739) { emit ->
      emit("VaccinationLog")
    }
  }

  public fun updateVaccinationStatus(
    status: String,
    administeredDate: String?,
    id: Long,
  ) {
    driver.execute(1_492_920_029,
        """UPDATE VaccinationLog SET status = ?, administeredDate = ? WHERE id = ?""", 3) {
          bindString(0, status)
          bindString(1, administeredDate)
          bindLong(2, id)
        }
    notifyQueries(1_492_920_029) { emit ->
      emit("VaccinationLog")
    }
  }

  public fun insertPrescription(
    medicineName: String,
    dosage: String?,
    frequency: String?,
    remainingDoses: Long?,
    prescribedBy: String?,
    imageUrl: String?,
    reminderTime: String?,
    status: String,
  ) {
    driver.execute(-5_118_460, """
        |INSERT INTO PrescriptionLog(medicineName, dosage, frequency, remainingDoses, prescribedBy, imageUrl, reminderTime, status)
        |VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """.trimMargin(), 8) {
          bindString(0, medicineName)
          bindString(1, dosage)
          bindString(2, frequency)
          bindLong(3, remainingDoses)
          bindString(4, prescribedBy)
          bindString(5, imageUrl)
          bindString(6, reminderTime)
          bindString(7, status)
        }
    notifyQueries(-5_118_460) { emit ->
      emit("PrescriptionLog")
    }
  }

  public fun deletePrescription(id: Long) {
    driver.execute(-235_876_874, """DELETE FROM PrescriptionLog WHERE id = ?""", 1) {
          bindLong(0, id)
        }
    notifyQueries(-235_876_874) { emit ->
      emit("PrescriptionLog")
    }
  }

  public fun insertVital(
    type: String,
    value1: Double,
    value2: Double?,
    unit: String,
    timestamp: Long,
  ) {
    driver.execute(-470_154_910, """
        |INSERT INTO VitalLog(type, value1, value2, unit, timestamp)
        |VALUES (?, ?, ?, ?, ?)
        """.trimMargin(), 5) {
          bindString(0, type)
          bindDouble(1, value1)
          bindDouble(2, value2)
          bindString(3, unit)
          bindLong(4, timestamp)
        }
    notifyQueries(-470_154_910) { emit ->
      emit("VitalLog")
    }
  }
}
