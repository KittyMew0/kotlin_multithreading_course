package com.example.multitimer.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multitimer.data.Timer
import com.example.multitimer.data.TimerRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

class TimerViewModel @Inject constructor(
    private val repository: TimerRepository
) : ViewModel() {

    val timers = repository.timers
    private val timerJobs = mutableMapOf<String, Job>()

    fun addTimer(minutes: Int, showSeconds: Boolean) {
        val seconds = minutes * 60
        repository.addTimer(seconds, showSeconds)
    }

    fun removeTimer(timerId: String) {
        stopTimer(timerId)
        repository.removeTimer(timerId)
    }

    fun startTimer(timerId: String) {
        val timer = repository.timers.value.find { it.id == timerId } ?: return

        if (timer.remainingSeconds <= 0) return

        if (timerJobs.containsKey(timerId)) return

        repository.setRunningState(timerId, true)

        val job = viewModelScope.launch {
            while (true) {
                delay(1000)
                val currentTimer = repository.timers.value.find { it.id == timerId } ?: break

                if (!currentTimer.isRunning) break

                val newSeconds = currentTimer.remainingSeconds - 1

                if (newSeconds < 0) {
                    stopTimer(timerId)
                    break
                }

                repository.updateTimer(timerId, newSeconds)
            }
        }

        timerJobs[timerId] = job
    }

    fun stopTimer(timerId: String) {
        timerJobs[timerId]?.cancel()
        timerJobs.remove(timerId)
        repository.setRunningState(timerId, false)
    }

    fun cancelTimer(timerId: String) {
        stopTimer(timerId)
        repository.updateTimer(timerId, 0)
    }

    fun toggleSecondsDisplay(timerId: String) {
        repository.toggleSecondsDisplay(timerId)
    }

    override fun onCleared() {
        timerJobs.values.forEach { it.cancel() }
        timerJobs.clear()
        super.onCleared()
    }
}