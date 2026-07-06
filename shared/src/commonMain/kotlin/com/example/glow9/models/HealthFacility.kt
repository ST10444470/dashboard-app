package com.example.glow9.models

import kotlinx.serialization.Serializable

@Serializable
data class HealthFacility(
    val id: String,
    val name: String,
    val type: FacilityType,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val phoneNumber: String? = null,
    val rating: Double? = null
)

enum class FacilityType {
    GP, GYNAECOLOGIST, PHARMACY, DERMATOLOGIST
}
