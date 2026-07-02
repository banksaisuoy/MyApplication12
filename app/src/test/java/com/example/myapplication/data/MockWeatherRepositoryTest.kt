package com.example.myapplication.data

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MockWeatherRepositoryTest {

    private val repository = MockWeatherRepositoryImpl()

    @Test
    fun `getCurrentWeather returns expected mock data`() = runTest {
        val weather = repository.getCurrentWeather()
        assertEquals(72.0, weather.temperature, 0.0)
        assertEquals("Sunny", weather.condition)
        assertEquals("San Francisco, CA", weather.location)
    }

    @Test
    fun `getForecast returns expected mock list`() = runTest {
        val forecastList = repository.getForecast()
        assertEquals(7, forecastList.size)
        assertEquals("Mon", forecastList[0].day)
        assertEquals(75.0, forecastList[0].temperatureHigh, 0.0)
    }
}
