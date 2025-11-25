package com.example.utfvfitcoach.vm

import android.os.CountDownTimer
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.utfvfitcoach.data.FitnessRepository
import com.example.utfvfitcoach.model.SessionStats
import kotlin.math.roundToInt
import kotlin.random.Random

class SessionViewModel(private val repo: FitnessRepository) : ViewModel() {

    private val _durationSec = MutableLiveData(0)
    val durationSec: LiveData<Int> = _durationSec

    private val _heartRate = MutableLiveData(80)
    val heartRate: LiveData<Int> = _heartRate

    private val _steps = MutableLiveData(0)
    val steps: LiveData<Int> = _steps

    private val _distanceMeters = MutableLiveData(0)
    val distanceMeters: LiveData<Int> = _distanceMeters

    private var maxHr = 0
    private var sumHr = 0
    private var samples = 0

    private var timer: CountDownTimer? = null

    fun startSession() {
        reset()
        timer?.cancel()
        timer = object : CountDownTimer(60_000 * 60, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val sec = _durationSec.value?.plus(1) ?: 1
                _durationSec.value = sec

                val currentHr = (_heartRate.value ?: 80) +
                        Random.nextInt(-3, 4)
                val hrClamped = currentHr.coerceIn(70, 180)
                _heartRate.value = hrClamped

                if (sec % 2 == 0) {
                    val newSteps = (_steps.value ?: 0) + Random.nextInt(2, 5)
                    _steps.value = newSteps
                    val distance = (newSteps * 0.78f).roundToInt()
                    _distanceMeters.value = distance
                }

                maxHr = maxOf(maxHr, hrClamped)
                sumHr += hrClamped
                samples++
            }

            override fun onFinish() {}
        }.start()
    }

    fun stopSessionAndBuildStats(): SessionStats {
        timer?.cancel()
        val duration = _durationSec.value ?: 0
        val avgHr = if (samples > 0) sumHr / samples else _heartRate.value ?: 0
        val stepsVal = _steps.value ?: 0
        val distVal = _distanceMeters.value ?: 0

        val advice = buildAdvice(duration, avgHr, maxHr, stepsVal, distVal)

        val stats = SessionStats(
            durationSec = duration,
            avgHeartRate = avgHr,
            maxHeartRate = maxHr,
            steps = stepsVal,
            distanceMeters = distVal,
            advice = advice
        )
        repo.saveLastSession(stats)
        return stats
    }

    private fun buildAdvice(
        duration: Int,
        avgHr: Int,
        maxHr: Int,
        steps: Int,
        distance: Int
    ): String {
        if (duration < 60) {
            return "Calentamiento ligero completado. Intenta correr al menos 10 minutos para obtener mejores beneficios."
        }
        val mins = duration / 60
        val km = distance / 1000f

        return when {
            avgHr > 160 -> "Tu ritmo fue muy intenso (${avgHr} bpm promedio). Hidrátate bien, realiza estiramientos suaves y considera bajar un poco la intensidad en la siguiente sesión."
            avgHr in 135..160 -> "Buen esfuerzo. Mantuviste un ritmo fuerte pero controlado. Intenta repetir esta sesión y aumentar 5 minutos para mejorar tu resistencia."
            else -> "Ritmo moderado (${avgHr} bpm). Ideal para construir base aeróbica. Mantén la constancia y aumenta ligeramente la distancia con el tiempo."
        } + " Tiempo: ${mins} min, distancia aprox: ${"%.2f".format(km)} km, pasos: $steps."
    }

    private fun reset() {
        _durationSec.value = 0
        _heartRate.value = 80
        _steps.value = 0
        _distanceMeters.value = 0
        maxHr = 0
        sumHr = 0
        samples = 0
    }
}
