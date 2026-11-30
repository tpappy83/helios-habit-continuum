package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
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
  fun `companion address is unconfigured by default`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val prefs = context.getSharedPreferences("companion_config", Context.MODE_PRIVATE)
    prefs.edit().clear().commit()

    val address = prefs.getString("companion_ip", "") ?: ""
    val token = prefs.getString("companion_auth_token", "") ?: ""

    assertEquals("", address)
    assertEquals("", token)
  }
}
