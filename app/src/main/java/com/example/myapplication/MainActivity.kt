package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.btnSearch.setOnClickListener {
            performSearch()
        }

        binding.etCity.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch()
                true
            } else {
                false
            }
        }

        binding.btnRetry.setOnClickListener {
            val city = binding.etCity.text.toString().takeIf { it.isNotBlank() } ?: "New York"
            viewModel.fetchWeather(city)
        }
    }

    private fun performSearch() {
        val city = binding.etCity.text.toString()
        if (city.isNotBlank()) {
            hideKeyboard()
            viewModel.fetchWeather(city)
        }
    }

    private fun hideKeyboard() {
        val view = this.currentFocus
        if (view != null) {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collectLatest { state ->
                when (state) {
                    is WeatherUiState.Loading -> showLoading()
                    is WeatherUiState.Success -> showWeather(state.weather)
                    is WeatherUiState.Error -> showError(state.message)
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.errorView.visibility = View.GONE

        // Fade out weather card if it's visible
        binding.weatherCard.animate()
            .alpha(0f)
            .translationY(50f)
            .setDuration(300)
            .start()
    }

    private fun showWeather(weather: Weather) {
        binding.progressBar.visibility = View.GONE
        binding.errorView.visibility = View.GONE

        binding.tvLocation.text = weather.location
        binding.tvTemperature.text = "${weather.temperature}°"
        binding.tvCondition.text = weather.condition
        binding.tvHumidity.text = "${weather.humidity}%"
        binding.tvWind.text = "${weather.windSpeed} km/h"

        // Slide up and fade in animation for Glassmorphism card
        binding.weatherCard.apply {
            translationY = 50f
            visibility = View.VISIBLE
            animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(500)
                .start()
        }
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.weatherCard.visibility = View.GONE

        binding.errorView.visibility = View.VISIBLE
        binding.tvError.text = message
    }
}
