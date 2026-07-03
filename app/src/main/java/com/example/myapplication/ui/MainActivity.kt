package com.example.myapplication.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.data.WeatherCondition
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.viewmodel.WeatherState
import com.example.myapplication.viewmodel.WeatherViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()
    private val forecastAdapter = ForecastAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSwipeRefresh()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.rvForecast.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = forecastAdapter
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.fetchWeather()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.weatherState.collect { state ->
                    when (state) {
                        is WeatherState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.tvError.visibility = View.GONE
                        }
                        is WeatherState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.tvError.visibility = View.GONE
                            binding.swipeRefreshLayout.isRefreshing = false

                            val data = state.weatherInfo
                            binding.tvCityName.text = data.cityName
                            binding.tvCurrentTemp.text = "${data.currentTemp.toInt()}°"
                            binding.tvCondition.text = data.condition.name.lowercase().replaceFirstChar { it.uppercase() }
                            binding.tvHumidity.text = "${data.humidity}%"
                            binding.tvWindSpeed.text = "${data.windSpeed.toInt()} km/h"

                            val iconRes = when (data.condition) {
                                WeatherCondition.CLEAR -> R.drawable.ic_sun
                                WeatherCondition.CLOUDY -> R.drawable.ic_cloud
                                WeatherCondition.RAINY -> R.drawable.ic_rain
                            }
                            binding.ivCurrentWeather.setImageResource(iconRes)

                            forecastAdapter.submitList(data.forecast)
                        }
                        is WeatherState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.swipeRefreshLayout.isRefreshing = false
                            binding.tvError.visibility = View.VISIBLE
                            binding.tvError.text = state.message
                        }
                    }
                }
            }
        }
    }
}
