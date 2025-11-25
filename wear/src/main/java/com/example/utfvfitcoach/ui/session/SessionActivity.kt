package com.example.utfvfitcoach.ui.session

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.utfvfitcoach.R
import com.example.utfvfitcoach.databinding.ActivitySessionBinding
import com.example.utfvfitcoach.model.SessionStats
import com.example.utfvfitcoach.ui.summary.SummaryActivity
import com.example.utfvfitcoach.vm.FitnessViewModelFactory
import com.example.utfvfitcoach.vm.SessionViewModel

class SessionActivity : ComponentActivity() {

    private lateinit var binding: ActivitySessionBinding
    private val viewModel: SessionViewModel by viewModels {
        FitnessViewModelFactory(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySessionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.durationSec.observe(this) { sec ->
            val min = sec / 60
            val s = sec % 60
            binding.txtTime.text = String.format("%02d:%02d", min, s)
        }

        viewModel.heartRate.observe(this) { hr ->
            binding.txtHeart.text = "$hr bpm"
            binding.imgHeart.clearAnimation()
            binding.imgHeart.startAnimation(
                android.view.animation.AnimationUtils.loadAnimation(
                    this,
                    R.anim.pulse
                )
            )
        }

        viewModel.steps.observe(this) { steps ->
            binding.txtSteps.text = "$steps pasos"
        }

        viewModel.distanceMeters.observe(this) { dist ->
            val km = dist / 1000f
            binding.txtDistance.text = String.format("%.2f km", km)
        }

        binding.btnStop.setOnClickListener {
            val stats: SessionStats = viewModel.stopSessionAndBuildStats()
            val intent = Intent(this, SummaryActivity::class.java)
            startActivity(intent)
            finish()
        }

        viewModel.startSession()
    }
}
