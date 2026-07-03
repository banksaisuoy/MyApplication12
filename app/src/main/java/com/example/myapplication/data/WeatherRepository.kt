package com.example.myapplication.data

import kotlinx.coroutines.delay

open class WeatherRepository {
    open suspend fun getWeatherData(): WeatherInfo {
        // Simulate network delay
        delay(1500)

        val forecast = listOf(
            ForecastItem("Mon", 15.0, 25.0, WeatherCondition.CLEAR),
            ForecastItem("Tue", 16.0, 26.0, WeatherCondition.CLOUDY),
            ForecastItem("Wed", 14.0, 22.0, WeatherCondition.RAINY),
            ForecastItem("Thu", 13.0, 21.0, WeatherCondition.RAINY),
            ForecastItem("Fri", 15.0, 24.0, WeatherCondition.CLEAR),
            ForecastItem("Sat", 18.0, 28.0, WeatherCondition.CLEAR),
            ForecastItem("Sun", 17.0, 27.0, WeatherCondition.CLOUDY)
        )

        return WeatherInfo(
            cityName = "San Francisco",
            currentTemp = 22.5,
            condition = WeatherCondition.CLEAR,
            humidity = 60,
            windSpeed = 15.0,
            forecast = forecast
        )
    }
}
