package com.example.myapplication

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherRepositoryTest {

    @Test
    fun fetchWeather_returnsMockData() = runTest {
        val repository = WeatherRepository()
        val weather = repository.fetchWeather()

        assertEquals(22, weather.temperature)
        assertEquals("Partly Cloudy", weather.condition)
        assertEquals(60, weather.humidity)
        assertEquals(15.5, weather.windSpeed, 0.0)
    }
}
