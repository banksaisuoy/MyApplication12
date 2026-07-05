package com.example.myapplication

import kotlinx.coroutines.delay

data class ForecastItem(
    val day: String,
    val temperature: String,
    val condition: String
)

data class WeatherData(
    val location: String,
    val temperature: String,
    val condition: String,
    val forecast: List<ForecastItem>
)

open class WeatherRepository {
    open suspend fun getWeatherData(): WeatherData {
        // Simulate network delay
        delay(1000)

        return WeatherData(
            location = "San Francisco",
            temperature = "22°C",
            condition = "Sunny",
            forecast = listOf(
                ForecastItem("Mon", "23°C", "Sunny"),
                ForecastItem("Tue", "20°C", "Cloudy"),
                ForecastItem("Wed", "18°C", "Rain"),
                ForecastItem("Thu", "21°C", "Partly Cloudy"),
                ForecastItem("Fri", "24°C", "Sunny")
            )
        )
    }
}
