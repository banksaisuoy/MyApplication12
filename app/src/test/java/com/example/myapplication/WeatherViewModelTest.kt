package com.example.myapplication

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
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
    fun fetchWeather_updatesStateToLoadingThenSuccess() = runTest(testDispatcher) {
        val viewModel = WeatherViewModel()

        assertTrue(viewModel.uiState.value is WeatherUiState.Loading)

        advanceTimeBy(1001) // Advance time past the 1000ms delay in fetchWeather

        val state = viewModel.uiState.value
        assertTrue(state is WeatherUiState.Success)

        val successState = state as WeatherUiState.Success
        assertEquals("San Francisco", successState.weatherData.city)
        assertEquals(72, successState.weatherData.temperature)
        assertEquals("Sunny", successState.weatherData.description)
    }

    @Test
    fun fetchWeather_error_updatesStateToError() = runTest(testDispatcher) {
        val viewModel = WeatherViewModel()

        viewModel.fetchWeather(shouldFail = true)

        assertTrue(viewModel.uiState.value is WeatherUiState.Loading)

        advanceTimeBy(1001)

        val state = viewModel.uiState.value
        assertTrue(state is WeatherUiState.Error)

        val errorState = state as WeatherUiState.Error
        assertEquals("Failed to fetch weather: Simulated network error", errorState.message)
    }
}
