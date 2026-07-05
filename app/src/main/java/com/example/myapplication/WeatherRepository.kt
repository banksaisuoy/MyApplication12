package com.example.myapplication

import kotlinx.coroutines.delay

class WeatherRepository {
    suspend fun fetchWeather(location: String): Weather {
        // Simulate network delay
        delay(1500)

        // Return mock data based on location
        return when (location.lowercase()) {
            "london" -> Weather("London", 15, "Rainy", 80, 15)
            "new york" -> Weather("New York", 22, "Sunny", 45, 10)
            "tokyo" -> Weather("Tokyo", 28, "Clear", 60, 5)
            else -> Weather(location, 20, "Cloudy", 50, 12)
        }
    }
}
