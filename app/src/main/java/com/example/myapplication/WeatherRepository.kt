package com.example.myapplication

import kotlinx.coroutines.delay

class WeatherRepository {

    // Simulate network delay and return mock weather data
    suspend fun fetchWeather(): WeatherInfo {
        delay(1500) // Simulate 1.5s network delay

        // Return some auto-mocked data
        return WeatherInfo(
            temperature = 22,
            condition = "Partly Cloudy",
            humidity = 60,
            windSpeed = 15.5
        )
    }
}
