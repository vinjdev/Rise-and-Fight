package com.example.riseandfight.presentation.Fight

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.*
import kotlin.math.sqrt

@Composable
fun rememberWalking(
    context: Context,
    stepsToTrigger: Int = 10,
    onStepsReached: () -> Unit = {}
) {
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    var stepCount by remember { mutableStateOf(0) }
    var lastTime = remember { 0L }

    DisposableEffect(Unit) {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
                    val now = System.currentTimeMillis()
                    if (now - lastTime > 250) { // debounce, roughly 4 steps/sec max
                        val x = event.values[0]
                        val y = event.values[1]
                        val z = event.values[2]

                        val acceleration = sqrt((x * x + y * y + z * z).toDouble()).toFloat()
                        val delta = acceleration - SensorManager.GRAVITY_EARTH

                        // Threshold to detect a step-like movement
                        if (delta > 2.0f) {
                            stepCount++
                            lastTime = now

                            if (stepCount >= stepsToTrigger) {
                                onStepsReached()
                                stepCount = 0 // reset after 10 steps (optional)
                            }
                        }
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