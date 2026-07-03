package com.example.myapplication.data

data class WeatherInfo(
    val cityName: String,
    val currentTemp: Double,
    val condition: WeatherCondition,
    val humidity: Int,
    val windSpeed: Double,
    val forecast: List<ForecastItem>
)

data class ForecastItem(
    val dayOfWeek: String,
    val minTemp: Double,
    val maxTemp: Double,
    val condition: WeatherCondition
)

enum class WeatherCondition {
    CLEAR,
    CLOUDY,
    RAINY
}
