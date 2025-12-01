package com.example.riseandfight.presentation.fight

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.*

/**
 * Observes changes in the device's ambient light sensor and triggers a callback with the latest lux value.
 *
 * This is a composable that registers a [SensorEventListener] when it enters the composition
 * and unregisters it automatically when it leaves.
 *
 * @param context The Android context used to access the [SensorManager].
 * @param onLightChange Callback invoked whenever the ambient light sensor detects a change.
 * Receives the current light level in lux.
 */
@Composable
fun rememberLight(
    context: Context,
    onLightChange: (Float) -> Unit = {}
) {
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    DisposableEffect(Unit) {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
                    val lux = event.values[0]
                    onLightChange(lux)
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        val lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
        sensorManager.registerListener(listener, lightSensor, SensorManager.SENSOR_DELAY_UI)

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }
}
