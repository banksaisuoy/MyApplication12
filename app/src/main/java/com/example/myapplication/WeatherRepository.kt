package com.example.myapplication

import kotlinx.coroutines.delay

class WeatherRepository {
    suspend fun fetchWeather(): Weather {
        // Simulate network delay
        delay(1500)

        // Auto-mocked weather data
        return Weather(
            location = "San Francisco, CA",
            temperature = 68.5,
            condition = "Partly Cloudy",
            humidity = 72,
            windSpeed = 12.0
        )
    }
}
