package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WeatherData(val city: String, val temperature: Int, val description: String)

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val weatherData: WeatherData) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init {
        fetchWeather()
    }

    fun fetchWeather(shouldFail: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            try {
                // Simulate network request
                delay(1000)
                if (shouldFail) {
                    throw Exception("Simulated network error")
                }
                // Auto-mocked data
                val mockData = WeatherData("San Francisco", 72, "Sunny")
                _uiState.value = WeatherUiState.Success(mockData)
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error("Failed to fetch weather: ${e.message}")
            }
        }
    }
}
