package com.example.myapplication

import kotlinx.coroutines.delay

class WeatherRepository {
    suspend fun getWeatherData(): String {
        // Simulate network delay
        delay(1500)
        // Auto-mocked data
        return "Sunny, 25°C"
    }
}
