package com.example.myapplication.data

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherRepositoryTest {

    private val repository = WeatherRepository()

    @Test
    fun getWeatherData_returnsValidMockData() = runTest {
        val data = repository.getWeatherData()

        assertNotNull(data)
        assertEquals("San Francisco", data.cityName)
        assertEquals(7, data.forecast.size)
    }
}
