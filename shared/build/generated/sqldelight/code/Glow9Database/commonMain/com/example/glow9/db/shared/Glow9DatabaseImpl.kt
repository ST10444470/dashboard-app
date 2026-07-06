package com.example.glow9.db.shared

import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.AfterVersion
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.SqlSchema
import com.example.glow9.db.Glow9Database
import com.example.glow9.db.Glow9Queries
import kotlin.Long
import kotlin.Unit
import kotlin.reflect.KClass

internal val KClass<Glow9Database>.schema: SqlSchema<QueryResult.Value<Unit>>
  get() = Glow9DatabaseImpl.Schema

internal fun KClass<Glow9Database>.newInstance(driver: SqlDriver): Glow9Database =
    Glow9DatabaseImpl(driver)

private class Glow9DatabaseImpl(
  driver: SqlDriver,
) : TransacterImpl(driver), Glow9Database {
  override val glow9Queries: Glow9Queries = Glow9Queries(driver)

  public object Schema : SqlSchema<QueryResult.Value<Unit>> {
    override val version: Long
      get() = 1

    override fun create(driver: SqlDriver): QueryResult.Value<Unit> {
      driver.execute(null, """
          |CREATE TABLE UserProfile (
          |    id INTEGER PRIMARY KEY NOT NULL,
          |    fullName TEXT NOT NULL,
          |    email TEXT NOT NULL,
          |    province TEXT NOT NULL,
          |    maternityStatus TEXT NOT NULL,
          |    dueDate TEXT,
          |    lastPeriodDate TEXT,
          |    tier TEXT NOT NULL DEFAULT 'FREE',
          |    medicalAidProvider TEXT,
          |    medicalAidNumber TEXT,
          |    medicalAidPlan TEXT
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE CycleLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    startDate TEXT NOT NULL,
          |    endDate TEXT,
          |    notes TEXT
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE SymptomLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    symptomName TEXT NOT NULL,
          |    intensity INTEGER NOT NULL, -- 1 to 5
          |    notes TEXT,
          |    timestamp INTEGER NOT NULL -- Unix timestamp
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE KickLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    sessionStart INTEGER NOT NULL,
          |    sessionEnd INTEGER,
          |    kickCount INTEGER NOT NULL DEFAULT 0,
          |    durationMinutes INTEGER
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE ContractionLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    startTime INTEGER NOT NULL,
          |    endTime INTEGER NOT NULL,
          |    durationSeconds INTEGER NOT NULL,
          |    intervalSeconds INTEGER -- Interval since last contraction
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE VaccinationLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    vaccineName TEXT NOT NULL,
          |    dueDate TEXT NOT NULL,
          |    administeredDate TEXT,
          |    status TEXT NOT NULL DEFAULT 'PENDING', -- PENDING, COMPLETED, OVERDUE
          |    notes TEXT
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE PrescriptionLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    medicineName TEXT NOT NULL,
          |    dosage TEXT,
          |    frequency TEXT,
          |    remainingDoses INTEGER,
          |    prescribedBy TEXT,
          |    imageUrl TEXT, -- For prescription photo
          |    reminderTime TEXT, -- HH:mm format
          |    status TEXT NOT NULL DEFAULT 'ACTIVE' -- ACTIVE, COMPLETED, ARCHIVED
          |)
          """.trimMargin(), 0)
      driver.execute(null, """
          |CREATE TABLE VitalLog (
          |    id INTEGER PRIMARY KEY AUTOINCREMENT,
          |    type TEXT NOT NULL, -- BP, WEIGHT, TEMPERATURE, GLUCOSE
          |    value1 REAL NOT NULL, -- Systolic or Value
          |    value2 REAL, -- Diastolic or null
          |    unit TEXT NOT NULL,
          |    timestamp INTEGER NOT NULL
          |)
          """.trimMargin(), 0)
      return QueryResult.Unit
    }

    override fun migrate(
      driver: SqlDriver,
      oldVersion: Long,
      newVersion: Long,
      vararg callbacks: AfterVersion,
    ): QueryResult.Value<Unit> = QueryResult.Unit
  }
}
