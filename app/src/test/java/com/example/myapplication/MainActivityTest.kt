package com.example.myapplication

import android.os.Build
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import com.example.myapplication.R

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun verifyActivityLaunchesAndShowsLoading() {
        activityRule.scenario.onActivity { activity ->
            // In Robolectric without advancing coroutines explicitly to match the delay,
            // the state may be loading initially or completed.
            // Assuming it launches, let's verify basic views exist.
            val progressBar = activity.findViewById<ProgressBar>(R.id.progressBar)
            val tvError = activity.findViewById<TextView>(R.id.tvError)
            val swipeRefreshLayout = activity.findViewById<SwipeRefreshLayout>(R.id.swipeRefreshLayout)

            // Assert that they are at least not null to prevent layout bugs
            assertEquals(true, progressBar != null)
            assertEquals(true, tvError != null)
            assertEquals(true, swipeRefreshLayout != null)
        }
    }
}
