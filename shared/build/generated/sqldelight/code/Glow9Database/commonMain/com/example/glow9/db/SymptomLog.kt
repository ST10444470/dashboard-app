package com.example.glow9.db

import kotlin.Long
import kotlin.String

public data class SymptomLog(
  public val id: Long,
  public val symptomName: String,
  public val intensity: Long,
  public val notes: String?,
  public val timestamp: Long,
)
