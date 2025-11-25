package com.example.utfvfitcoach.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.utfvfitcoach.databinding.ActivityMainBinding
import com.example.utfvfitcoach.ui.profile.ProfileActivity
import com.example.utfvfitcoach.ui.session.SessionActivity
import com.example.utfvfitcoach.ui.summary.SummaryActivity

class MainActivity : ComponentActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnStartSession.setOnClickListener {
            startActivity(Intent(this, SessionActivity::class.java))
        }

        binding.btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        binding.btnHistory.setOnClickListener {
            startActivity(Intent(this, SummaryActivity::class.java))
        }
    }
}
