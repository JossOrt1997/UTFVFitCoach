package com.example.utfvfitcoach.data

import android.content.Context
import android.content.SharedPreferences
import com.example.utfvfitcoach.model.SessionStats
import com.example.utfvfitcoach.model.UserProfile

class FitnessRepository(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("utfv_fitcoach_prefs", Context.MODE_PRIVATE)

    fun saveUserProfile(profile: UserProfile) {
        prefs.edit()
            .putString("name", profile.name)
            .putInt("age", profile.age)
            .putFloat("weight", profile.weightKg)
            .putString("level", profile.level)
            .putString("goal", profile.goal)
            .apply()
    }

    fun loadUserProfile(): UserProfile {
        val name = prefs.getString("name", "Corredor") ?: "Corredor"
        val age = prefs.getInt("age", 25)
        val weight = prefs.getFloat("weight", 70f)
        val level = prefs.getString("level", "Intermedio") ?: "Intermedio"
        val goal = prefs.getString("goal", "Mejorar resistencia") ?: "Mejorar resistencia"
        return UserProfile(name, age, weight, level, goal)
    }

    fun saveLastSession(session: SessionStats) {
        prefs.edit()
            .putInt("last_duration", session.durationSec)
            .putInt("last_avg_hr", session.avgHeartRate)
            .putInt("last_max_hr", session.maxHeartRate)
            .putInt("last_steps", session.steps)
            .putInt("last_distance", session.distanceMeters)
            .putString("last_advice", session.advice)
            .putLong("last_timestamp", session.timestamp)
            .apply()
    }

    fun loadLastSession(): SessionStats? {
        if (!prefs.contains("last_duration")) return null
        val duration = prefs.getInt("last_duration", 0)
        val avgHr = prefs.getInt("last_avg_hr", 0)
        val maxHr = prefs.getInt("last_max_hr", 0)
        val steps = prefs.getInt("last_steps", 0)
        val distance = prefs.getInt("last_distance", 0)
        val advice = prefs.getString("last_advice", "") ?: ""
        val ts = prefs.getLong("last_timestamp", System.currentTimeMillis())
        return SessionStats(duration, avgHr, maxHr, steps, distance, advice, ts)
    }
}
