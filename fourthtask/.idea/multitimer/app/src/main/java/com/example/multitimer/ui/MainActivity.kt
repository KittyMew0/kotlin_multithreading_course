package com.example.multitimer.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.multitimer.MyApplication
import com.example.multitimer.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var viewModel: TimerViewModel

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TimerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as MyApplication).appComponent.inject(this)
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupAddButton()
    }

    private fun setupRecyclerView() {
        adapter = TimerAdapter(
            onStartClick = { timerId -> viewModel.startTimer(timerId) },
            onStopClick = { timerId -> viewModel.stopTimer(timerId) },
            onCancelClick = { timerId -> viewModel.cancelTimer(timerId) },
            onToggleDisplay = { timerId -> viewModel.toggleSecondsDisplay(timerId) },
            onDeleteClick = { timerId -> viewModel.removeTimer(timerId) }
        )

        binding.timersRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.timersRecyclerView.adapter = adapter
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.timers.collect { timers ->
                adapter.submitList(timers)
            }
        }
    }

    private fun setupAddButton() {
        binding.addTimerButton.setOnClickListener {
            val minutesText = binding.minutesInput.text.toString()

            if (minutesText.isBlank()) {
                Toast.makeText(this, "Введите количество минут", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val minutes = minutesText.toIntOrNull()
            if (minutes == null || minutes <= 0) {
                Toast.makeText(this, "Введите корректное число минут", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val showSeconds = binding.showSecondsCheckbox.isChecked

            viewModel.addTimer(minutes, showSeconds)
            binding.minutesInput.text?.clear()
            binding.showSecondsCheckbox.isChecked = true

            Toast.makeText(this, "Таймер на $minutes минут добавлен", Toast.LENGTH_SHORT).show()
        }
    }
}