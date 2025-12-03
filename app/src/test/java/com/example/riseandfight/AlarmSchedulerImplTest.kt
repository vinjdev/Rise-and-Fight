package com.example.riseandfight

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import com.example.riseandfight.data.scheduler.AlarmSchedulerImpl
import com.example.riseandfight.data.scheduler.isAppRegisteredAsAlarmApp
import io.mockk.*
import org.junit.Before
import org.junit.Test
import org.robolectric.annotation.Config
import org.robolectric.RobolectricTestRunner
import org.junit.runner.RunWith

@RunWith(RobolectricTestRunner::class)
@Config(manifest = Config.NONE, sdk = [31])
class AlarmSchedulerImplTest {

    private lateinit var context: Context
    private lateinit var alarmManager: AlarmManager
    private lateinit var scheduler: AlarmSchedulerImpl

    @Before
    fun setup() {
        context = mockk(relaxed = true)
        alarmManager = mockk(relaxed = true)

        scheduler = AlarmSchedulerImpl(context, alarmManager)
    }

    @Test
    fun `isAppRegisteredAsAlarmApp returns true`() {
        val pm = mockk<PackageManager>()

        every { context.packageManager } returns pm
        every { context.packageName } returns "com.example.riseandfight"

        val resolveInfo = mockk<android.content.pm.ResolveInfo>()
        resolveInfo.activityInfo = ActivityInfo().apply {
            packageName = "com.example.riseandfight"
        }

        every {
            pm.resolveActivity(any<Intent>(), any<Int>())
        } returns resolveInfo

        assert(isAppRegisteredAsAlarmApp(context))
    }

    @Test
    fun `isAppRegisteredAsAlarmApp returns false`() {
        val pm = mockk<PackageManager>()

        every { context.packageManager } returns pm
        every { context.packageName } returns "com.example.riseandfight"

        val resolveInfo = mockk<android.content.pm.ResolveInfo>()
        resolveInfo.activityInfo = ActivityInfo().apply {
            packageName = "other.package"
        }

        every {
            pm.resolveActivity(any<Intent>(), any<Int>())
        } returns resolveInfo

        assert(!isAppRegisteredAsAlarmApp(context))
    }

    @Test
    fun `schedule should create pendingIntent with correct request code`() {
        val test_time = 1000L
        val alarmId = 123L

        every { alarmManager.canScheduleExactAlarms() } returns true

        mockkStatic(PendingIntent::class)
        val pi = mockk<PendingIntent>()

        val captorIntent = slot<Intent>()
        val captorRequestCode = slot<Int>()

        every {
            PendingIntent.getBroadcast(
                any(),
                capture(captorRequestCode),
                capture(captorIntent),
                any()
            )
        } returns pi

        scheduler.schedule(alarmId, test_time, "test")

        assert(captorRequestCode.captured == 123)
        assert(captorIntent.captured.getLongExtra("alarm_id", -1) == 123L)
    }
}
