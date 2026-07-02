package com.example.myapplication.data

data class Weather(
    val temperature: Double,
    val condition: String,
    val location: String
)

data class Forecast(
    val day: String,
    val temperatureHigh: Double,
    val temperatureLow: Double,
    val condition: String
)
