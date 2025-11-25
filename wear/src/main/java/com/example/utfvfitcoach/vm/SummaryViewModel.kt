package com.example.utfvfitcoach.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.utfvfitcoach.data.FitnessRepository
import com.example.utfvfitcoach.model.SessionStats

class SummaryViewModel(private val repo: FitnessRepository) : ViewModel() {

    private val _lastSession = MutableLiveData<SessionStats?>()
    val lastSession: LiveData<SessionStats?> = _lastSession

    fun loadLastSession() {
        _lastSession.value = repo.loadLastSession()
    }
}
