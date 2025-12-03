package com.example.riseandfight.presentation.fight

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.*

/**
 * Observes the device's accelerometer sensor to detect shake events.
 *
 * This composable automatically registers a [SensorEventListener] when it enters the composition
 * and unregisters it when it leaves.
 *
 * @param context The Android context used to access the [SensorManager].
 * @param onShake Callback invoked whenever a shake is detected. A shake is considered valid
 * when the acceleration exceeds a threshold of 25 m/s² and the last shake was more than 1 second ago.
 */
@Composable
fun rememberAccelerometer(
    context: Context,
    onShake: () -> Unit = {}
) {
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    DisposableEffect(Unit) {
        val listener = object : SensorEventListener {
            private var lastTime = 0L
            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
                    val x = event.values[0]
                    val y = event.values[1]
                    val z = event.values[2]

                    val acceleration = kotlin.math.sqrt((x * x + y * y + z * z).toDouble()).toFloat()
                    val delta = acceleration - SensorManager.GRAVITY_EARTH

                    // If shake is strong enough and not too frequent
                    val now = System.currentTimeMillis()
                    if (delta > 25 && now - lastTime > 1000) {
                        lastTime = now
                        onShake()
                    }
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_UI)

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }
}
