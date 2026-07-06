package com.example.glow9.db

import kotlin.Long

public data class KickLog(
  public val id: Long,
  public val sessionStart: Long,
  public val sessionEnd: Long?,
  public val kickCount: Long,
  public val durationMinutes: Long?,
)
