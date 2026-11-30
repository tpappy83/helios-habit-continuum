package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.ui.viewmodel.HabitViewModel
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Helios Habit Tracker", appName)
  }

  @Test
  fun `csv export is created in app private cache`() {
    val context = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = HabitViewModel(context)
    val result = CountDownLatch(1)
    var status = ""

    viewModel.exportHabitHistoryToCSV(context) { message ->
      status = message
      result.countDown()
    }

    assertTrue("CSV export did not complete", result.await(5, TimeUnit.SECONDS))
    assertTrue("Unexpected export status: $status", status.startsWith("Success: "))

    val fileName = status.removePrefix("Success: ")
    val exportedFile = java.io.File(context.cacheDir, fileName)
    assertTrue("CSV export was not created in app cache", exportedFile.exists())
    exportedFile.delete()
  }
}
