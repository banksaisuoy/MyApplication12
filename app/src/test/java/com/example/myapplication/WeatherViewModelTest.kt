package com.example.myapplication

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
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
    fun fetchWeather_updatesStateToLoadingThenSuccess() = runTest {
        val viewModel = WeatherViewModel()

        // Initial state should be Loading (from init block)
        var currentState = viewModel.uiState.value
        assertTrue(currentState is WeatherUiState.Loading)

        // Advance coroutines
        advanceUntilIdle()

        // After fetch completes, state should be Success with expected data
        currentState = viewModel.uiState.value
        assertTrue(currentState is WeatherUiState.Success)
        assertEquals("Sunny, 25°C", (currentState as WeatherUiState.Success).weatherData)
    }
}
