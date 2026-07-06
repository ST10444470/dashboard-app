package com.example.glow9.db

import kotlin.Long
import kotlin.String

public data class CycleLog(
  public val id: Long,
  public val startDate: String,
  public val endDate: String?,
  public val notes: String?,
)
