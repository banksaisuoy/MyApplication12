package com.example.myapplication.ui

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.data.MockWeatherRepositoryImpl
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.viewmodel.WeatherState
import com.example.myapplication.viewmodel.WeatherViewModel
import com.example.myapplication.viewmodel.WeatherViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: WeatherViewModel
    private val forecastAdapter = ForecastAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repository = MockWeatherRepositoryImpl()
        val factory = WeatherViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[WeatherViewModel::class.java]

        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.rvForecast.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = forecastAdapter
        }
    }

    private fun setupListeners() {
        binding.btnRetry.setOnClickListener {
            viewModel.fetchWeatherData()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collectLatest { state ->
                when (state) {
                    is WeatherState.Loading -> showLoading()
                    is WeatherState.Success -> showSuccess(state)
                    is WeatherState.Error -> showError(state.message)
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE
        binding.successGroup.visibility = View.GONE
    }

    private fun showSuccess(state: WeatherState.Success) {
        binding.progressBar.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
        binding.successGroup.visibility = View.VISIBLE

        binding.tvLocation.text = state.weather.location
        binding.tvTemperature.text = "${state.weather.temperature.toInt()}°"
        binding.tvCondition.text = state.weather.condition

        forecastAdapter.submitList(state.forecast)
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
        binding.successGroup.visibility = View.GONE
        binding.tvError.text = message
    }
}
