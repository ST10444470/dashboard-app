package com.example.glow9.db

import kotlin.Long
import kotlin.String

public data class UserProfile(
  public val id: Long,
  public val fullName: String,
  public val email: String,
  public val province: String,
  public val maternityStatus: String,
  public val dueDate: String?,
  public val lastPeriodDate: String?,
  public val tier: String,
  public val medicalAidProvider: String?,
  public val medicalAidNumber: String?,
  public val medicalAidPlan: String?,
)
