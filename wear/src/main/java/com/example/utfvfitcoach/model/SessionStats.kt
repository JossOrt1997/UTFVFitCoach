package com.example.utfvfitcoach.model

data class SessionStats(
    val durationSec: Int = 0,
    val avgHeartRate: Int = 0,
    val maxHeartRate: Int = 0,
    val steps: Int = 0,
    val distanceMeters: Int = 0,
    val advice: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
