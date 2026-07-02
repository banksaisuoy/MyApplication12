package com.example.myapplication.data

import kotlinx.coroutines.delay

interface WeatherRepository {
    suspend fun getCurrentWeather(): Weather
    suspend fun getForecast(): List<Forecast>
}

class MockWeatherRepositoryImpl : WeatherRepository {
    override suspend fun getCurrentWeather(): Weather {
        delay(1000) // Simulate network delay
        return Weather(
            temperature = 72.0,
            condition = "Sunny",
            location = "San Francisco, CA"
        )
    }

    override suspend fun getForecast(): List<Forecast> {
        delay(1000) // Simulate network delay
        return listOf(
            Forecast("Mon", 75.0, 60.0, "Sunny"),
            Forecast("Tue", 70.0, 58.0, "Partly Cloudy"),
            Forecast("Wed", 68.0, 55.0, "Cloudy"),
            Forecast("Thu", 65.0, 52.0, "Rainy"),
            Forecast("Fri", 69.0, 56.0, "Mostly Sunny"),
            Forecast("Sat", 72.0, 59.0, "Sunny"),
            Forecast("Sun", 74.0, 61.0, "Sunny")
        )
    }
}
