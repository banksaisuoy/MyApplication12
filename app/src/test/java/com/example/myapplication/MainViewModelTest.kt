package com.example.myapplication

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    @Test
    fun testInitialUiState() = runTest {
        val viewModel = MainViewModel()

        // Collect the initial state
        val initialState = viewModel.uiState.first()

        // Assert the state matches "Hello World!"
        assertEquals("Hello World!", initialState)
    }
}
