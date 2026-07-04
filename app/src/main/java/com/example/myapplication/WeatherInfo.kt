package com.example.myapplication

data class WeatherInfo(
    val temperature: Int,
    val condition: String, // e.g., "Sunny", "Rainy"
    val humidity: Int, // Percentage
    val windSpeed: Double // km/h
)
