package com.example.glow9.db

import kotlin.Long
import kotlin.String

public data class PrescriptionLog(
  public val id: Long,
  public val medicineName: String,
  public val dosage: String?,
  public val frequency: String?,
  public val remainingDoses: Long?,
  public val prescribedBy: String?,
  public val imageUrl: String?,
  public val reminderTime: String?,
  public val status: String,
)
