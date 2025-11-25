package com.example.utfvfitcoach.ui.profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.utfvfitcoach.databinding.ActivityProfileBinding
import com.example.utfvfitcoach.vm.FitnessViewModelFactory
import com.example.utfvfitcoach.vm.ProfileViewModel

class ProfileActivity : ComponentActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val viewModel: ProfileViewModel by viewModels {
        FitnessViewModelFactory(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.profile.observe(this) { profile ->
            binding.txtName.text = profile.name
            binding.txtAge.text = profile.age.toString()
            binding.txtWeight.text = String.format("%.1f kg", profile.weightKg)
            binding.txtLevel.text = profile.level
            binding.txtGoal.text = profile.goal
        }

        binding.btnAgePlus.setOnClickListener { changeAge(1) }
        binding.btnAgeMinus.setOnClickListener { changeAge(-1) }

        binding.btnWeightPlus.setOnClickListener { changeWeight(0.5f) }
        binding.btnWeightMinus.setOnClickListener { changeWeight(-0.5f) }

        binding.btnLevelToggle.setOnClickListener { cycleLevel() }
        binding.btnGoalToggle.setOnClickListener { cycleGoal() }

        viewModel.loadProfile()
    }

    private fun changeAge(delta: Int) {
        val current = viewModel.profile.value ?: return
        val newAge = (current.age + delta).coerceIn(15, 80)
        viewModel.updateProfile(
            current.name,
            newAge,
            current.weightKg,
            current.level,
            current.goal
        )
    }

    private fun changeWeight(delta: Float) {
        val current = viewModel.profile.value ?: return
        val newWeight = (current.weightKg + delta).coerceIn(40f, 150f)
        viewModel.updateProfile(
            current.name,
            current.age,
            newWeight,
            current.level,
            current.goal
        )
    }

    private fun cycleLevel() {
        val current = viewModel.profile.value ?: return
        val next = when (current.level) {
            "Principiante" -> "Intermedio"
            "Intermedio" -> "Avanzado"
            else -> "Principiante"
        }
        viewModel.updateProfile(
            current.name,
            current.age,
            current.weightKg,
            next,
            current.goal
        )
    }

    private fun cycleGoal() {
        val current = viewModel.profile.value ?: return
        val next = when (current.goal) {
            "Mejorar resistencia" -> "Bajar tiempo"
            "Bajar tiempo" -> "Salud general"
            else -> "Mejorar resistencia"
        }
        viewModel.updateProfile(
            current.name,
            current.age,
            current.weightKg,
            current.level,
            next
        )
    }
}
