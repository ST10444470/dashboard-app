package com.example.glow9.db

import kotlin.Double
import kotlin.Long
import kotlin.String

public data class VitalLog(
  public val id: Long,
  public val type: String,
  public val value1: Double,
  public val value2: Double?,
  public val unit: String,
  public val timestamp: Long,
)
