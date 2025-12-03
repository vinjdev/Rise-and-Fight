package com.example.riseandfight.core.core_navigation

/**
 * Centralized list of navigation route names used throughout the app.
 *
 * These string constants define the navigation destinations for the app's
 * `NavHost`. They are referenced when navigating between screens, ensuring
 * type-safety and preventing mistakes from hard-coded route strings.
 *
 * Routes:
 * - [ALARMS] — Main alarms list screen
 * - [SINGLEALARM] — Single alarm creation/edit screen (requires alarmId argument)
 * - [STATISTICS] — Statistics overview screen
 * - [FIGHT] — Alarm fight screen
 */
object Routes {
    const val ALARMS = "alarms"
    const val SINGLEALARM = "singleAlarm"
    const val STATISTICS = "statistics"
    const val FIGHT = "fight"
}