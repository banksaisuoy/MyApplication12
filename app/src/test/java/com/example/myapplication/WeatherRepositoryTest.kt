package com.example.myapplication

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherRepositoryTest {

    private val repository = WeatherRepository()

    @Test
    fun `fetchWeather returns auto-mocked data`() = runTest {
        val expectedWeather = Weather(
            location = "San Francisco, CA",
            temperature = 68.5,
            condition = "Partly Cloudy",
            humidity = 72,
            windSpeed = 12.0
        )

        val actualWeather = repository.fetchWeather()

        assertEquals(expectedWeather, actualWeather)
    }
}
