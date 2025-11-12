package com.example.riseandfight.presentation.alarms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.riseandfight.domain.models.AlarmModel

@Composable
fun AlarmItem(
    alarm: AlarmModel,
    onClick: () -> Unit,
    onToggle: (Boolean) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    var isChecked by remember { mutableStateOf(alarm.enabled) }
    val time = "%02d:%02d".format(alarm.hour,alarm.minute)

    Box(
        modifier = Modifier
            .padding(vertical = 10.dp)
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .background(cs.surfaceDim, shape = RoundedCornerShape(12.dp))
                .padding(8.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = time,
                        fontSize = 40.sp,
                        color = cs.onBackground
                    )
                    Switch(
                        checked = isChecked,
                        onCheckedChange = {
                            isChecked = it
                            onToggle(it)
                        }
                    )
                }
                // TODO: Add possible days
                //Text()
            }
        }
    }
}