package com.example.myapplication

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {
    @Test
    fun mockData_isCorrect() {
        val destinations = MockData.getDestinations()
        assertNotNull("Destinations list should not be null", destinations)
        assertTrue("Destinations list should not be empty", destinations.isNotEmpty())
        assertEquals("There should be 5 mocked destinations", 5, destinations.size)

        val first = destinations[0]
        assertEquals(1, first.id)
        assertEquals("Bali, Indonesia", first.name)
        assertTrue(first.rating > 4.0f)
    }
}
