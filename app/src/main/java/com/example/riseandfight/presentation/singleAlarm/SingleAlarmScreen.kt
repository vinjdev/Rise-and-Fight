package com.example.workoutapp.features.active_workout

//import com.example.riseandfight.core.core_ui.theme.AppCheckBox
//import com.example.riseandfight.core.core_ui.theme.AppTextField
//import com.example.riseandfight.domain.models.Session
//import com.example.riseandfight.domain.models.SessionExercise
import android.content.Context
import android.os.Build
import android.widget.TimePicker
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.example.riseandfight.core.core_navigation.Routes
import java.time.LocalDate
import java.util.UUID

/**viewmodel
 * Displays Workout page
 */
@Composable
fun SingleAlarmScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    //viewModel: ActWorkViewModel = hiltViewModel()
) {
    //val state by viewModel.uiState.collectAsState()
    val cs = MaterialTheme.colorScheme


    /*when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> {
            var isAnyChecked by remember { mutableStateOf(false) }

            var ticks by remember { mutableIntStateOf(60 * 3) }
            LaunchedEffect(Unit) {
                while (true) {
                    delay(1.seconds)
                    if (isAnyChecked) {
                        ticks--
                        if (ticks == 0) {
                            isAnyChecked = false
                            ticks = 60 * 3
                        }
                    }
                }
            }
        }
    }*/
    Column( // Workout Header
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .widthIn(max = 700.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton (
                onClick = { navController.navigate(Routes.ALARMS) }
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Exit"
                )
            }
            Text(
                text = "Edit alarm",
                fontSize = 30.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
            IconButton (
                onClick = {
                    navController.navigate(Routes.FIGHT)
                    //TODO post alarm
                    /*val alarm = Session(
                        sessionId = UUID.randomUUID().toString(),
                        name = template.name,
                        exercises = template.exercises.mapIndexedNotNull { exerciseIndex, exSet ->
                            val completedSetsForExercise =
                                exSet.sets.filterIndexed { setIndex, _ ->
                                    completedSets.value[exerciseIndex][setIndex]
                                }

                            if (completedSetsForExercise.isNotEmpty()) {
                                SessionExercise(
                                    exerciseId = exSet.exercise.exerciseId,
                                    name = exSet.exercise.name,
                                    sets = completedSetsForExercise.map { set ->
                                        Set(
                                            rep = set.rep,
                                            kg = set.kg,
                                            typeSet = set.typeSet
                                        )
                                    }
                                )
                            } else {
                                null
                            }
                        },
                        duration = java.time.Duration.ofHours(1).plusMinutes(15).plusSeconds(45), // TODO THIS IS MOCK DATA
                        date = LocalDate.now(),
                        note = notes
                    )

                    viewModel.postWorkout(alarm)*/
                    //navController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Save alarm"
                )
            }
        }
        TimePickerSimple { hour, minute ->
            // handle updated time here
            println("Selected time: $hour:$minute")
        }

        var expanded by remember { mutableStateOf(false) }

        val days = remember {
            mutableStateListOf(
                0.toString() + "Monday", 0.toString() + "Tuesday", 0.toString() + "Wednesday",
                0.toString() + "Thursday", 0.toString() + "Friday", 0.toString() + "Saturday",
                0.toString() + "Sunday"
            )
        }

        Column (
            modifier = Modifier
                .padding(10.dp)
        ){
            Button(
                onClick = { expanded = !expanded },
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = if (days.any { it.first() == '1' }) {
                        "Repetition: " + days
                            .filter { it.first() == '1' }
                            .joinToString(", ") { it.drop(1) }
                    } else {
                        "Ring just once"
                    }
                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
            ) {
                days.forEachIndexed { index, day ->
                    DropdownMenuItem(
                        text = {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = day.drop(1))
                                val checked = day.startsWith("1")
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { isChecked ->
                                        days[index] = isChecked.toInt().toString() + day.drop(1)
                                    }
                                )
                            }
                        },
                        onClick = {}
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { /* TODO: your action */ },
            modifier = Modifier
                .padding(vertical = 10.dp)
        ) {
            Text("Delete Alarm", fontSize = 18.sp)
        }
    }
}

@Composable
fun TimePickerSimple(
    hour: Int = 7,
    minute: Int = 0,
    onTimeChanged: (Int, Int) -> Unit
) {
    AndroidView(factory = { context ->
        TimePicker(context).apply {
            setIs24HourView(true)
            setHour(hour)
            setMinute(minute)
            setOnTimeChangedListener { _, h, m ->
                onTimeChanged(h, m)
            }
        }
    })
}

fun Boolean.toInt() = if (this) 1 else 0
