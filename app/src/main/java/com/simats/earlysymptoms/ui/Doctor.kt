package com.simats.earlysymptoms.ui

data class Doctor(
    val name: String,
    val specialty: String,
    val rating: Double,
    val reviews: Int,
    val distance: Double,
    val availability: String,
    val isAvailableToday: Boolean
)
