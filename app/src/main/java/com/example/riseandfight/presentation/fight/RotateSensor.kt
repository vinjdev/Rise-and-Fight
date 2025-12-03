package com.example.riseandfight.presentation.fight

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import androidx.compose.runtime.*
import kotlinx.coroutines.launch

/**
 * Observes the device's gyroscope sensor to detect rotations around the Z-axis.
 * Tracks the cumulative rotations and triggers a callback after the specified number of full rotations.
 *
 * This composable automatically registers a [SensorEventListener] when it enters the composition
 * and unregisters it when it leaves.
 *
 * @param context The Android context used to access the [SensorManager].
 * @param rotationsToTrigger The number of full 360° rotations required to trigger [onRotationsCompleted].
 * @param onRotationsCompleted Callback invoked when the required number of rotations has been detected.
 */
@Composable
fun rememberRotations(
    context: Context,
    rotationsToTrigger: Int,
    onRotationsCompleted: () -> Unit
) {
    var rotationCount by remember { mutableStateOf(0) }
    var accumulatedRotation by remember { mutableStateOf(0f) }

    var lastTimestamp by remember { mutableStateOf(0L) }

    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    val scope = rememberCoroutineScope()

    val listener = remember {
        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_GYROSCOPE) {
                    val z = event.values[2]  // rotation around Z axis
                    val now = event.timestamp

                    if (lastTimestamp != 0L) {
                        val dt = (now - lastTimestamp) / 1_000_000_000f // seconds
                        accumulatedRotation += kotlin.math.abs(z) * dt

                        if (accumulatedRotation >= (2 * Math.PI).toFloat()) {
                            accumulatedRotation -= (2 * Math.PI).toFloat()

                            scope.launch {
                                rotationCount++
                                if (rotationCount >= rotationsToTrigger) {
                                    onRotationsCompleted()
                                }
                            }
                        }
                    }

                    lastTimestamp = now
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
    }

    DisposableEffect(Unit) {
        val gyro = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        if (gyro != null) {
            sensorManager.registerListener(listener, gyro, SensorManager.SENSOR_DELAY_UI)
        } else {
            Log.e("RotationSensor", "Gyroscope not available")
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }
}