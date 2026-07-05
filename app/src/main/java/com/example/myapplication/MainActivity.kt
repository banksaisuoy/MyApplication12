package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()
    private lateinit var forecastAdapter: ForecastAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSwipeRefresh()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        forecastAdapter = ForecastAdapter(emptyList())
        binding.forecastRecyclerView.apply {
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
                viewModel.uiState.collect { state ->
                    when (state) {
                        is WeatherState.Loading -> {
                            // Only show progress bar if not refreshing
                            if (!binding.swipeRefreshLayout.isRefreshing) {
                                binding.progressBar.visibility = View.VISIBLE
                            }
                            binding.errorTextView.visibility = View.GONE
                        }
                        is WeatherState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.swipeRefreshLayout.isRefreshing = false
                            binding.errorTextView.visibility = View.GONE

                            val data = state.weatherData
                            binding.locationTextView.text = data.location
                            binding.temperatureTextView.text = getString(R.string.temperature_format, data.temperature)
                            binding.conditionTextView.text = data.condition

                            forecastAdapter.updateData(data.forecast)
                        }
                        is WeatherState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.swipeRefreshLayout.isRefreshing = false
                            binding.errorTextView.visibility = View.VISIBLE
                            binding.errorTextView.text = state.message
                        }
                    }
                }
            }
        }
    }
}
