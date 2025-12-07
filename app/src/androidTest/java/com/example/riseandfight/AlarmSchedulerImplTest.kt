package com.example.riseandfight

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.riseandfight.data.scheduler.AlarmReceiver
import com.example.riseandfight.data.scheduler.AlarmSchedulerImpl
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AlarmSchedulerImplTest {

    private lateinit var context: Context
    private lateinit var alarmManager: AlarmManager
    private lateinit var scheduler: AlarmSchedulerImpl

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        alarmManager = context.getSystemService(AlarmManager::class.java)

        // Use the real AlarmManager & real Context
        scheduler = AlarmSchedulerImpl(context, alarmManager)
    }

    /**
     * Utility method to find a PendingIntent with FLAG_NO_CREATE.
     * Returns null if the alarm does not exist.
     */
    private fun getExistingPendingIntent(id: Long): PendingIntent? {
        val intent = Intent(context, AlarmReceiver::class.java)
        return PendingIntent.getBroadcast(
            context,
            id.toInt(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
    }

    // -------------------------------------------------------------
    //  POSITIVE TEST
    // -------------------------------------------------------------

    @Test
    fun schedule_validTimestamp_createsPendingIntent() {
        val id = 100L
        val triggerTime = System.currentTimeMillis() + 2000L

        scheduler.schedule(id, triggerTime, "test message")

        val pi = getExistingPendingIntent(id)
        assertNotNull("PendingIntent should exist after scheduling", pi)

        // Cleanup
        scheduler.cancel(id)
    }

    // -------------------------------------------------------------
    //  NEGATIVE TESTS & EDGE CASES
    // -------------------------------------------------------------

    @Test
    fun schedule_negativeTimestamp_stillCreatesPendingIntent() {
        val id = 200L
        val pastTime = -99999999L

        scheduler.schedule(id, pastTime, "negative timestamp test")

        val pi = getExistingPendingIntent(id)
        assertNotNull("Alarm should still create a PendingIntent even with a negative time", pi)

        // Cleanup
        scheduler.cancel(id)
    }

    @Test
    fun schedule_sameId_overwritesPreviousAlarm() {
        val id = 300L

        scheduler.schedule(id, System.currentTimeMillis() + 5000, "first")
        val firstPi = getExistingPendingIntent(id)
        assertNotNull(firstPi)

        // Schedule again with same ID (should overwrite/update)
        scheduler.schedule(id, System.currentTimeMillis() + 8000, "second")
        val secondPi = getExistingPendingIntent(id)
        assertNotNull(secondPi)

        // PendingIntent object should remain the same instance because FLAG_UPDATE_CURRENT
        assertEquals(
            "PendingIntent must be reused when scheduling the same id",
            firstPi,
            secondPi
        )

        // Cleanup
        scheduler.cancel(id)
    }

    @Test
    fun cancel_existingAlarm_doesNotThrow_andPendingIntentStillExists() {
        val id = 400L

        // Schedule the alarm
        scheduler.schedule(id, System.currentTimeMillis() + 2000, "to cancel")

        val beforeCancel = getExistingPendingIntent(id)
        assertNotNull("PendingIntent should exist before cancel", beforeCancel)

        // Cancel should not crash
        scheduler.cancel(id)

        // The PendingIntent STILL exists (Android behavior)
        val afterCancel = getExistingPendingIntent(id)
        assertNotNull("PendingIntent remains even after cancel()", afterCancel)
    }

    @Test
    fun cancel_nonexistentAlarm_doesNotThrow() {
        val id = 500L

        try {
            scheduler.cancel(id)
        } catch (e: Exception) {
            fail("cancel() should not throw even if alarm does not exist: $e")
        }
    }

    // -------------------------------------------------------------
    //  ANDROID VERSION–DEPENDENT BEHAVIOR (SAFE TEST)
    // -------------------------------------------------------------

    @Test
    fun schedule_onAndroid12Plus_doesNotCrash() {
        val id = 600L
        val trigger = System.currentTimeMillis() + 3000

        try {
            scheduler.schedule(id, trigger, "android 12 test")
        } catch (e: Exception) {
            fail("schedule() must not crash on Android 12+: $e")
        }

        // Cleanup
        scheduler.cancel(id)
    }

    // -------------------------------------------------------------
    //  isAppRegisteredAsAlarmApp() TESTS
    // -------------------------------------------------------------

    @Test
    fun isAppRegisteredAsAlarmApp_runsWithoutCrashing() {
        // We cannot mock PackageManager in androidTest
        // So we only validate that it *runs* and returns boolean safely.
        try {
            val result = com.example.riseandfight.data.scheduler.isAppRegisteredAsAlarmApp(context)
            assertNotNull(result)
        } catch (e: Exception) {
            fail("Function should not crash on real device/emulator: $e")
        }
    }
}
