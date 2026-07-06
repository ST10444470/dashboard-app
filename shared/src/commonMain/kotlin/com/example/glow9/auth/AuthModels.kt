package com.example.glow9.auth

import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val id: Long,
    val fullName: String,
    val email: String,
    val province: SAProvince,
    val maternityStatus: MaternityStatus,
    val dueDate: String? = null,
    val lastPeriodDate: String? = null,
    val tier: SubscriptionTier = SubscriptionTier.FREE,
    val medicalAidProvider: String? = null,
    val medicalAidNumber: String? = null,
    val medicalAidPlan: String? = null
)

@Serializable
enum class SubscriptionTier {
    FREE, PREMIUM, VIP
}

@Serializable
enum class SAProvince(val displayName: String) {
    GAUTENG("Gauteng"),
    WESTERN_CAPE("Western Cape"),
    KWAZULU_NATAL("KwaZulu-Natal"),
    EASTERN_CAPE("Eastern Cape"),
    FREE_STATE("Free State"),
    LIMPOPO("Limpopo"),
    MPUMALANGA("Mpumalanga"),
    NORTH_WEST("North West"),
    NORTHERN_CAPE("Northern Cape")
}

@Serializable
enum class MaternityStatus(val displayName: String) {
    TRYING_TO_CONCEIVE("Trying to conceive"),
    PREGNANT("Pregnant"),
    POSTPARTUM("Postpartum (0-2 years)"),
    OTHER("Other")
}
