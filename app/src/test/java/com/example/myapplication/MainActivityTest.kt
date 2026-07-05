package com.example.myapplication

import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLooper

@RunWith(AndroidJUnit4::class)
@Config(sdk = [32])
class MainActivityTest {

    @Test
    fun testInitialState_showsLoading() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val progressBar = activity.findViewById<ProgressBar>(R.id.progressBar)
                val weatherCard = activity.findViewById<View>(R.id.weatherCard)

                // Initially, it should be fetching weather for New York
                assertEquals(View.VISIBLE, progressBar.visibility)
            }
        }
    }

    @Test
    fun testSearch_updatesCity() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val etCity = activity.findViewById<EditText>(R.id.etCity)
                val btnSearch = activity.findViewById<Button>(R.id.btnSearch)

                // Simulate search
                etCity.setText("London")
                btnSearch.performClick()

                // Wait for the coroutine to complete (1500ms delay + buffer)
                ShadowLooper.runUiThreadTasksIncludingDelayedTasks()

                val tvLocation = activity.findViewById<TextView>(R.id.tvLocation)
                assertEquals("London", tvLocation.text.toString())

                val tvCondition = activity.findViewById<TextView>(R.id.tvCondition)
                assertEquals("Rainy", tvCondition.text.toString())
            }
        }
    }

    @Test
    fun testSearch_unknownCity_showsDefaultData() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val etCity = activity.findViewById<EditText>(R.id.etCity)
                val btnSearch = activity.findViewById<Button>(R.id.btnSearch)

                // Simulate search
                etCity.setText("Paris")
                btnSearch.performClick()

                // Wait for the coroutine to complete
                ShadowLooper.runUiThreadTasksIncludingDelayedTasks()

                val tvLocation = activity.findViewById<TextView>(R.id.tvLocation)
                assertEquals("Paris", tvLocation.text.toString())

                val tvCondition = activity.findViewById<TextView>(R.id.tvCondition)
                assertEquals("Cloudy", tvCondition.text.toString())
            }
        }
    }
}
