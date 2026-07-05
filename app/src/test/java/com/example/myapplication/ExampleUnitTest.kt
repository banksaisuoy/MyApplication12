package com.example.myapplication

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchWeather updates state to Success`() = runTest {
        val viewModel = WeatherViewModel(WeatherRepository())

        // Initial state should be Loading
        assertTrue(viewModel.uiState.value is WeatherState.Loading)

        // Execute pending coroutines (the fetchWeather called in init)
        testDispatcher.scheduler.advanceUntilIdle()

        // After coroutine finishes, state should be Success with expected data
        val state = viewModel.uiState.value
        assertTrue(state is WeatherState.Success)

        val successState = state as WeatherState.Success
        assertEquals("San Francisco", successState.weatherData.location)
        assertEquals("22°C", successState.weatherData.temperature)
        assertEquals("Sunny", successState.weatherData.condition)
        assertEquals(5, successState.weatherData.forecast.size)
    }
}
