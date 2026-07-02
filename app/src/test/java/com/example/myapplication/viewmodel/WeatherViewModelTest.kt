package com.example.myapplication.viewmodel

import com.example.myapplication.data.Forecast
import com.example.myapplication.data.Weather
import com.example.myapplication.data.WeatherRepository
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
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockRepository: WeatherRepository
    private lateinit var viewModel: WeatherViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepository = mock(WeatherRepository::class.java)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchWeatherData success updates state to Success`() = runTest {
        val mockWeather = Weather(70.0, "Sunny", "Test City")
        val mockForecast = listOf(Forecast("Mon", 75.0, 60.0, "Sunny"))

        `when`(mockRepository.getCurrentWeather()).thenReturn(mockWeather)
        `when`(mockRepository.getForecast()).thenReturn(mockForecast)

        viewModel = WeatherViewModel(mockRepository)

        // Initial state should be loading
        assertTrue(viewModel.uiState.value is WeatherState.Loading)

        advanceUntilIdle() // let coroutines finish

        val finalState = viewModel.uiState.value
        assertTrue(finalState is WeatherState.Success)
        val successState = finalState as WeatherState.Success
        assertEquals(mockWeather, successState.weather)
        assertEquals(mockForecast, successState.forecast)
    }

    @Test
    fun `fetchWeatherData error updates state to Error`() = runTest {
        val errorMessage = "Network Error"
        `when`(mockRepository.getCurrentWeather()).thenThrow(RuntimeException(errorMessage))

        viewModel = WeatherViewModel(mockRepository)

        assertTrue(viewModel.uiState.value is WeatherState.Loading)

        advanceUntilIdle()

        val finalState = viewModel.uiState.value
        assertTrue(finalState is WeatherState.Error)
        assertEquals(errorMessage, (finalState as WeatherState.Error).message)
    }
}
