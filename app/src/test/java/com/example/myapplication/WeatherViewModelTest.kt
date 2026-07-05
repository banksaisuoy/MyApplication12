package com.example.myapplication

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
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
    private lateinit var viewModel: WeatherViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = WeatherViewModel(WeatherRepository()) // Use real repository as it simulates delay
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun fetchWeather_loadingState() = runTest {
        viewModel.fetchWeather("London")

        val state = viewModel.uiState.value
        assertTrue("Expected Loading state, got $state", state is WeatherUiState.Loading)
    }

    @Test
    fun fetchWeather_successState() = runTest {
        viewModel.fetchWeather("London")

        // Wait for the simulated delay in the repository
        testScheduler.advanceTimeBy(1600)

        val state = viewModel.uiState.value
        assertTrue("Expected Success state, got $state", state is WeatherUiState.Success)

        if (state is WeatherUiState.Success) {
            assertEquals("London", state.weather.location)
            assertEquals("Rainy", state.weather.condition)
        }
    }

    @Test
    fun fetchWeather_defaultCity() = runTest {
        viewModel.fetchWeather("UnknownCity")

        // Wait for the simulated delay in the repository
        testScheduler.advanceTimeBy(1600)

        val state = viewModel.uiState.value
        assertTrue("Expected Success state, got $state", state is WeatherUiState.Success)

        if (state is WeatherUiState.Success) {
            assertEquals("UnknownCity", state.weather.location)
            assertEquals("Cloudy", state.weather.condition)
        }
    }
}
