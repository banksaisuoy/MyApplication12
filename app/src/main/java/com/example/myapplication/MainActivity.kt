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

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is WeatherUiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.weatherText.visibility = View.GONE
                        }
                        is WeatherUiState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.weatherText.visibility = View.VISIBLE
                            binding.weatherText.text = state.weatherData
                        }
                        is WeatherUiState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.weatherText.visibility = View.VISIBLE
                            binding.weatherText.text = state.message
                        }
                    }
                }
            }
        }
    }
}
