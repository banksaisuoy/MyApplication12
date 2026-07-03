package com.example.myapplication.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.myapplication.data.WeatherCondition
import com.example.myapplication.data.WeatherInfo
import com.example.myapplication.data.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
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

    private lateinit var viewModel: WeatherViewModel
    private lateinit var repository: FakeWeatherRepository
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = FakeWeatherRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun fetchWeather_success_updatesStateToSuccess() = runTest {
        repository.shouldFail = false
        viewModel = WeatherViewModel(repository)

        // Initial state is Loading due to init block
        assertTrue(viewModel.weatherState.value is WeatherState.Loading)

        // Advance dispatcher to execute coroutine
        advanceUntilIdle()

        val state = viewModel.weatherState.value
        assertTrue(state is WeatherState.Success)
        assertEquals("Test City", (state as WeatherState.Success).weatherInfo.cityName)
    }

    @Test
    fun fetchWeather_error_updatesStateToError() = runTest {
        repository.shouldFail = true
        viewModel = WeatherViewModel(repository)

        // Advance dispatcher to execute coroutine
        advanceUntilIdle()

        val state = viewModel.weatherState.value
        assertTrue(state is WeatherState.Error)
        assertEquals("Failed to fetch weather: Network error", (state as WeatherState.Error).message)
    }
}

class FakeWeatherRepository : WeatherRepository() {
    var shouldFail = false

    override suspend fun getWeatherData(): WeatherInfo {
        if (shouldFail) {
            throw Exception("Network error")
        }
        return WeatherInfo(
            cityName = "Test City",
            currentTemp = 20.0,
            condition = WeatherCondition.CLEAR,
            humidity = 50,
            windSpeed = 10.0,
            forecast = emptyList()
        )
    }
}
