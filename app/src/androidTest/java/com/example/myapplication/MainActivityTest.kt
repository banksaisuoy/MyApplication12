package com.example.myapplication

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class MainActivityTest {

    @Test
    fun testInitialLoadingState() {
        // Start the activity
        ActivityScenario.launch(MainActivity::class.java)

        // Assert progress bar is visible initially due to 1000ms delay in ViewModel
        onView(withId(R.id.progressBar)).check(matches(isDisplayed()))
    }

    @Test
    fun testSuccessStateShowsData() {
        ActivityScenario.launch(MainActivity::class.java)

        // Wait for the simulated 1000ms network request
        Thread.sleep(1500)

        // Assert progress bar is gone
        onView(withId(R.id.progressBar)).check(matches(withEffectiveVisibility(Visibility.GONE)))

        // Assert data is displayed
        onView(withId(R.id.cityTextView)).check(matches(isDisplayed()))
        onView(withId(R.id.cityTextView)).check(matches(withText("San Francisco")))

        onView(withId(R.id.temperatureTextView)).check(matches(isDisplayed()))
        onView(withId(R.id.temperatureTextView)).check(matches(withText("72°F")))

        onView(withId(R.id.descriptionTextView)).check(matches(isDisplayed()))
        onView(withId(R.id.descriptionTextView)).check(matches(withText("Sunny")))
    }
}
