package com.example.glow9.db

import kotlin.Long

public data class ContractionLog(
  public val id: Long,
  public val startTime: Long,
  public val endTime: Long,
  public val durationSeconds: Long,
  public val intervalSeconds: Long?,
)
