package com.example.riseandfight.presentation.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel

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