package com.example.utfvfitcoach.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.utfvfitcoach.data.FitnessRepository
import com.example.utfvfitcoach.model.UserProfile

class ProfileViewModel(private val repo: FitnessRepository) : ViewModel() {

    private val _profile = MutableLiveData<UserProfile>()
    val profile: LiveData<UserProfile> = _profile

    fun loadProfile() {
        _profile.value = repo.loadUserProfile()
    }

    fun updateProfile(
        name: String,
        age: Int,
        weight: Float,
        level: String,
        goal: String
    ) {
        val updated = UserProfile(name, age, weight, level, goal)
        _profile.value = updated
        repo.saveUserProfile(updated)
    }
}
