package com.example.riseandfight.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Converts a timestamp in milliseconds to a human-readable date-time string.
 *
 * The output format is `yyyy-MM-dd HH:mm:ss` and it uses the device's default locale
 * and time zone.
 *
 * @receiver Long The timestamp in milliseconds since the Unix epoch.
 * @return A [String] representing the formatted date and time.
 */
fun Long.toReadableTime(): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    sdf.timeZone = TimeZone.getDefault()
    return sdf.format(Date(this))
}