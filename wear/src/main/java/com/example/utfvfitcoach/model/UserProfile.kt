package com.example.utfvfitcoach.model

data class UserProfile(
    val name: String = "Corredor",
    val age: Int = 25,
    val weightKg: Float = 70f,
    val level: String = "Intermedio",
    val goal: String = "Mejorar resistencia"
)
