package com.example.multitimer.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

data class Timer(
    val id: String = UUID.randomUUID().toString(),
    var name: String = "Таймер ${id.take(4)}",
    var remainingSeconds: Int = 0,
    var isRunning: Boolean = false,
    var showSeconds: Boolean = true
)

class TimerRepository {
    private val _timers = MutableStateFlow<List<Timer>>(emptyList())
    val timers: StateFlow<List<Timer>> = _timers.asStateFlow()

    fun addTimer(initialSeconds: Int, showSeconds: Boolean) {
        val newTimer = Timer(
            remainingSeconds = initialSeconds,
            showSeconds = showSeconds
        )
        _timers.value = _timers.value + newTimer
    }

    fun removeTimer(timerId: String) {
        _timers.value = _timers.value.filter { it.id != timerId }
    }

    fun updateTimer(timerId: String, remainingSeconds: Int) {
        _timers.value = _timers.value.map {
            if (it.id == timerId) it.copy(remainingSeconds = remainingSeconds) else it
        }
    }

    fun setRunningState(timerId: String, isRunning: Boolean) {
        _timers.value = _timers.value.map {
            if (it.id == timerId) it.copy(isRunning = isRunning) else it
        }
    }

    fun toggleSecondsDisplay(timerId: String) {
        _timers.value = _timers.value.map {
            if (it.id == timerId) it.copy(showSeconds = !it.showSeconds) else it
        }
    }
}