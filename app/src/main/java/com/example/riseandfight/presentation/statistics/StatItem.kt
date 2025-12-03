package com.example.riseandfight.presentation.statistics

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.riseandfight.domain.models.StatModel

/**
 * A composable that displays a single statistic entry.
 *
 * Shows the date, time taken to defeat the monster, and time elapsed after the initial alarm.
 *
 * @param stat The [StatModel] containing the statistic information to display.
 */
@Composable
fun StatItem(
    stat: StatModel
) {
    val cs = MaterialTheme.colorScheme
    val date = stat.date
    val tasktime = "%02d:%02d".format(stat.taskTime/60, stat.taskTime%60)
    val alarmtime = "%02d:%02d".format(stat.alarmTime/60, stat.alarmTime%60)

    Box(
        modifier = Modifier
            .padding(vertical = 10.dp)
    ) {
        Column {
            Text(
                text = date,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "    Time to defeat monster:",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "        $tasktime",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "    Time after initial alarm:",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "        $alarmtime",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    }
}