package com.example.glow9.db

import kotlin.Long
import kotlin.String

public data class VaccinationLog(
  public val id: Long,
  public val vaccineName: String,
  public val dueDate: String,
  public val administeredDate: String?,
  public val status: String,
  public val notes: String?,
)
