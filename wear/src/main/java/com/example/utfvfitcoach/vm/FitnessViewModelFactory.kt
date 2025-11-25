package com.example.utfvfitcoach.vm

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.utfvfitcoach.data.FitnessRepository

class FitnessViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = FitnessRepository(context.applicationContext)
        return when {
            modelClass.isAssignableFrom(ProfileViewModel::class.java) ->
                ProfileViewModel(repo) as T
            modelClass.isAssignableFrom(SessionViewModel::class.java) ->
                SessionViewModel(repo) as T
            modelClass.isAssignableFrom(SummaryViewModel::class.java) ->
                SummaryViewModel(repo) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
