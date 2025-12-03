package com.example.riseandfight.presentation.fight

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.riseandfight.R
import com.example.riseandfight.core.core_ui.composable.ErrorStateView
import com.example.riseandfight.core.core_ui.composable.LoadingStateView
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import com.example.riseandfight.domain.models.StatModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Date
import kotlin.math.log
import kotlin.random.Random

/**
 * Main screen shown when the alarm triggers.
 *
 * Displays either the alarm UI or the fight mini-game depending on internal
 * state. The screen:
 * - Observes the UI state from [StatViewModel]
 * - Shows loading or error states when applicable
 * - Shows the alarm UI first, then transitions to the fight UI when the user
 *   chooses to "Battle"
 *
 * @param modifier Optional [Modifier] for composing layout.
 * @param viewModel ViewModel providing user stats and state.
 * @param onAlarmDismiss Optional callback invoked when the alarm is dismissed.
 */
@Composable
fun HandleFightScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: FightViewModel = hiltViewModel(),
    alarmId: Long,
    onAlarmDismiss: (() -> Unit)? = null,
    onSnooze: (() -> Unit)? = null
) {
    val state by viewModel.uiState.collectAsState()
    val startAlarm = Calendar.getInstance().getTime()


    when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> {
            var isAlarmScreen by remember { mutableStateOf(true) }

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                if (isAlarmScreen) {
                    AlarmRingScreen(
                        onFight = { isAlarmScreen = false },
                        onSnooze = {
                            viewModel.handleSnooze(alarmId)
                            viewModel.stopAlarm()
                            onSnooze?.invoke()
                        },
                        onDismiss = onAlarmDismiss
                    )
                } else {
                    FightScreen(
                        onSave = { stat ->
                            viewModel.insertStat(stat)
                            Log.d("androidDebug", "callback from fightscreen")
                        },
                        onStopAlarm = viewModel::playSuccess,
                        onBack = {
                            isAlarmScreen = true
                            onSnooze?.invoke()
                        },
                        startAlarm
                    )
                }
            }
        }
    }
}
/**
 * Preview screen for the alarm ring screen
 *
 * This screen can not be accessed through navbar
 * @see AlarmRingScreen()
 * */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AlarmRingScreenPreview() {
    RiseAndFightTheme(false) {
        AlarmRingScreen(
            onFight = {},
            onSnooze = {},
            onDismiss = {},
        )
    }
}

/**
 * Composable displaying the alarm interaction UI.
 *
 * Shows options for:
 * - Snoozing the alarm
 * - Starting a battle mini-game
 * - Dismissing the alarm (if a dismiss callback is provided)
 *
 * @param onFight Callback invoked when the user chooses to start the battle.
 * @param onDismiss Optional callback invoked to dismiss the alarm entirely.
 */
@Composable
fun AlarmRingScreen(
    onFight: () -> Unit,
    onSnooze: () -> Unit,
    onDismiss: (() -> Unit)? = null
) {
    val cs = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .background(color = cs.background)
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        /* Snooze */
        Button(
            onClick = onSnooze,
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = cs.primary)
        ) {
            Text(
                "Snooze",
                fontSize =  40.sp
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        /* BATTLE */
        Button(
            onClick = onFight,
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = cs.primary)
        ) {
            Text(
                "Battle",
                fontSize =  40.sp
            )
        }

        // Add dismiss button if callback is provided
        onDismiss?.let { dismiss ->
            Spacer(modifier = Modifier.height(50.dp))
            Button(
                onClick = dismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = cs.primary
                )
            ) {
                Text("Dismiss Alarm", fontSize = 35.sp)
            }
        }

    }
}

/**
 * Composable representing the fight mini-game.
 *
 * Chooses one of three randomized interaction types:
 * - **Accelerometer** shake detection
 * - **Device rotation** detection
 * - **Ambient light** threshold detection
 *
 * Once the required action is completed, the monster is marked as defeated and
 * a [StatModel] is generated containing:
 * - The formatted date
 * - Time spent performing the task
 * - Time elapsed since the alarm started
 *
 * The stat is then passed to [onSave].
 *
 * @param onSave Callback invoked with the completed [StatModel].
 * @param onBack Callback invoked to return to the alarm screen.
 * @param startAlarm Timestamp marking when the alarm began.
 */
@Composable
fun FightScreen(onSave: (StatModel) -> Unit,
          onStopAlarm: () -> Unit,
          onBack: () -> Unit,
          startAlarm: Date
) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    var luxValue by remember { mutableFloatStateOf(0f) }
    var monsterDefeated by remember { mutableStateOf(false) }
    val startTask = remember { Calendar.getInstance().time }

    val isDarkMode = isSystemInDarkTheme()
    val imageTint = if (isDarkMode) Color.White else Color.Black
    var image: Painter

    if (monsterDefeated) { // Stop alarm player when on defeat
        onStopAlarm()
    }

    val sensorType = remember { Random.nextInt(0, 3) }
    when(sensorType) {
        0 -> {
            rememberAccelerometer(context) {
                monsterDefeated = true
            }
            image = painterResource(R.drawable.monster1)
        }
        1 -> {
            rememberRotations(
                context = context,
                rotationsToTrigger = 5
            ) {
                monsterDefeated = true
            }
            image = painterResource(R.drawable.monster2)
        }
        else -> {
            rememberLight(context) { lux ->
                luxValue = lux
                if (lux > 200f) { // threshold in lux
                    monsterDefeated = true
                }
            }
            image = painterResource(R.drawable.monster3)
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (!monsterDefeated) {
            Image(
                painter = image,
                contentDescription = null,
                modifier = Modifier.size(250.dp),
                colorFilter = ColorFilter.tint(imageTint)
            )
            Spacer(modifier = Modifier.height(50.dp))
            when(sensorType) {
                0 -> Text("Shake to defeat the monster!", fontSize = 22.sp)
                1 -> Text("Rotate to defeat the monster!", fontSize = 22.sp)
                2 -> {
                    Text("Blind to defeat the monster!", fontSize = 22.sp)
                    Text("Light Level: ${luxValue.toInt()} lux", fontSize = 20.sp)
                }
            }
        } else {
            Text("You defeated the monster!", fontSize = 24.sp)
            val now = Calendar.getInstance().time

            val stat = StatModel(
                date = LocalDateTime.now()
                    .format(
                        DateTimeFormatter.ofPattern("dd.MM.yy")
                    ),
                taskTime = (now.time - startTask.time).toInt() / 1000,
                alarmTime = (now.time - startAlarm.time).toInt() / 1000
            )
            Log.d("androidDebug", "defeated mosnter: $stat")

            onSave(stat)
        }

        Spacer(modifier = Modifier.height(32.dp))
        ClickableText(
            text = AnnotatedString("← Back"),
            modifier = Modifier.background(cs.onBackground),
            onClick = { onBack() })
    }
}