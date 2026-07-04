package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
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
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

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
    fun fetchWeather_updatesUiStateToSuccess() = runTest {
        val repository = WeatherRepository()
        val viewModel = WeatherViewModel(repository)

        // Initially it should be Loading
        assertTrue(viewModel.uiState.value is WeatherUiState.Loading)

        // Advance coroutines to execute repository delay
        advanceUntilIdle()

        // After fetch, it should be Success
        val state = viewModel.uiState.value
        assertTrue(state is WeatherUiState.Success)
        val successState = state as WeatherUiState.Success
        assertEquals(22, successState.weatherInfo.temperature)
    }
}
