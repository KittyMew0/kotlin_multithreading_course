package com.example.multitimer.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.multitimer.data.Timer
import com.example.multitimer.databinding.ItemTimerBinding

class TimerAdapter(
    private val onStartClick: (String) -> Unit,
    private val onStopClick: (String) -> Unit,
    private val onCancelClick: (String) -> Unit,
    private val onToggleDisplay: (String) -> Unit,
    private val onDeleteClick: (String) -> Unit
) : RecyclerView.Adapter<TimerAdapter.TimerViewHolder>() {

    private var timers = listOf<Timer>()

    fun submitList(newTimers: List<Timer>) {
        timers = newTimers
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimerViewHolder {
        val binding = ItemTimerBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TimerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TimerViewHolder, position: Int) {
        holder.bind(timers[position])
    }

    override fun getItemCount() = timers.size

    inner class TimerViewHolder(
        private val binding: ItemTimerBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(timer: Timer) {
            // Форматирование времени
            val minutes = timer.remainingSeconds / 60
            val seconds = timer.remainingSeconds % 60

            val timeText = if (timer.showSeconds) {
                String.format("%02d:%02d", minutes, seconds)
            } else {
                String.format("%02d:00", minutes)
            }

            binding.timerText.text = timeText
            binding.timerName.text = timer.name

            // Кнопки управления
            binding.startButton.isEnabled = !timer.isRunning && timer.remainingSeconds > 0
            binding.stopButton.isEnabled = timer.isRunning

            binding.startButton.setOnClickListener { onStartClick(timer.id) }
            binding.stopButton.setOnClickListener { onStopClick(timer.id) }
            binding.cancelButton.setOnClickListener { onCancelClick(timer.id) }
            binding.deleteButton.setOnClickListener { onDeleteClick(timer.id) }
            binding.toggleDisplayButton.setOnClickListener { onToggleDisplay(timer.id) }
        }
    }
}