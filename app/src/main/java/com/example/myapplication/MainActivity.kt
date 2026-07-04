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

        binding.retryButton.setOnClickListener {
            viewModel.fetchWeather()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is WeatherUiState.Loading -> showLoading()
                        is WeatherUiState.Success -> showWeather(state.weather)
                        is WeatherUiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.weatherGroup.visibility = View.GONE
        binding.errorText.visibility = View.GONE
        binding.retryButton.visibility = View.GONE
    }

    private fun showWeather(weather: Weather) {
        binding.progressBar.visibility = View.GONE
        binding.errorText.visibility = View.GONE
        binding.retryButton.visibility = View.GONE
        binding.weatherGroup.visibility = View.VISIBLE

        binding.locationText.text = weather.location
        binding.temperatureText.text = "${weather.temperature}°F"
        binding.conditionText.text = weather.condition
        binding.humidityText.text = "${weather.humidity}%"
        binding.windSpeedText.text = "${weather.windSpeed} mph"

        binding.weatherIconText.text = when (weather.condition.lowercase()) {
            "partly cloudy" -> "⛅"
            "sunny", "clear" -> "☀️"
            "rain" -> "🌧️"
            "snow" -> "❄️"
            else -> "☁️"
        }
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.weatherGroup.visibility = View.GONE
        binding.errorText.visibility = View.VISIBLE
        binding.retryButton.visibility = View.VISIBLE
        binding.errorText.text = message
    }
}
