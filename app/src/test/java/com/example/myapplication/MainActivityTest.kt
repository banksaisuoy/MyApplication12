package com.example.myapplication

import android.os.Build
import android.widget.ProgressBar
import android.widget.TextView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun verifyActivityLaunchesAndViewsExist() {
        activityRule.scenario.onActivity { activity ->
            val progressBar = activity.findViewById<ProgressBar>(R.id.progressBar)
            val errorTextView = activity.findViewById<TextView>(R.id.errorTextView)
            val swipeRefreshLayout = activity.findViewById<SwipeRefreshLayout>(R.id.swipeRefreshLayout)

            // Assert that they are not null to prevent layout bugs
            assertNotNull("ProgressBar should not be null", progressBar)
            assertNotNull("ErrorTextView should not be null", errorTextView)
            assertNotNull("SwipeRefreshLayout should not be null", swipeRefreshLayout)
        }
    }
}
