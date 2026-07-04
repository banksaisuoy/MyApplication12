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

        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.fetchWeather()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is WeatherUiState.Loading -> {
                            // If swipe refresh is not active, show progress bar
                            if (!binding.swipeRefreshLayout.isRefreshing) {
                                binding.progressBar.visibility = View.VISIBLE
                                binding.weatherCard.visibility = View.GONE
                            }
                            binding.tvError.visibility = View.GONE
                        }
                        is WeatherUiState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.swipeRefreshLayout.isRefreshing = false
                            binding.weatherCard.visibility = View.VISIBLE
                            binding.tvError.visibility = View.GONE

                            val weather = state.weatherInfo
                            binding.tvCondition.text = weather.condition
                            binding.tvTemperature.text = getString(R.string.temperature_format, weather.temperature.toString())
                            binding.tvHumidity.text = getString(R.string.humidity_format, weather.humidity)
                            binding.tvWindSpeed.text = getString(R.string.wind_speed_format, weather.windSpeed.toString())
                        }
                        is WeatherUiState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.swipeRefreshLayout.isRefreshing = false
                            binding.weatherCard.visibility = View.GONE
                            binding.tvError.visibility = View.VISIBLE
                            binding.tvError.text = state.message
                        }
                    }
                }
            }
        }
    }
}
