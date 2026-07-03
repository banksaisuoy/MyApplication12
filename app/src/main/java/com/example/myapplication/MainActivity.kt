package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.myapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.refreshButton.setOnClickListener {
            viewModel.fetchWeather()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is WeatherUiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.weatherContentLayout.visibility = View.GONE
                            binding.errorTextView.visibility = View.GONE
                        }
                        is WeatherUiState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.weatherContentLayout.visibility = View.VISIBLE
                            binding.errorTextView.visibility = View.GONE

                            binding.cityTextView.text = state.weatherData.city
                            binding.temperatureTextView.text = getString(R.string.temperature_format, state.weatherData.temperature)
                            binding.descriptionTextView.text = state.weatherData.description
                        }
                        is WeatherUiState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.weatherContentLayout.visibility = View.GONE
                            binding.errorTextView.visibility = View.VISIBLE
                            binding.errorTextView.text = state.message
                        }
                    }
                }
            }
        }
    }
}
