package com.example.utfvfitcoach.ui.summary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.utfvfitcoach.databinding.ActivitySummaryBinding
import com.example.utfvfitcoach.vm.FitnessViewModelFactory
import com.example.utfvfitcoach.vm.SummaryViewModel

class SummaryActivity : ComponentActivity() {

    private lateinit var binding: ActivitySummaryBinding
    private val viewModel: SummaryViewModel by viewModels {
        FitnessViewModelFactory(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.lastSession.observe(this) { session ->
            if (session == null) {
                binding.txtStats.text = "Aún no tienes una sesión registrada."
                binding.txtAdvice.text = ""
            } else {
                val mins = session.durationSec / 60
                val km = session.distanceMeters / 1000f
                val statsText = "Tiempo: ${mins} min\n" +
                        "FC promedio: ${session.avgHeartRate} bpm\n" +
                        "FC máxima: ${session.maxHeartRate} bpm\n" +
                        "Pasos: ${session.steps}\n" +
                        "Distancia aprox: ${"%.2f".format(km)} km"
                binding.txtStats.text = statsText
                binding.txtAdvice.text = session.advice
            }
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        viewModel.loadLastSession()
    }
}
