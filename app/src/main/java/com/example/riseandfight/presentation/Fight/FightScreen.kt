package com.example.riseandfight.presentation.Fight

//import com.example.riseandfight.core.core_ui.theme.AppCheckBox
//import com.example.riseandfight.core.core_ui.theme.AppTextField
//import com.example.riseandfight.domain.models.Session
//import com.example.riseandfight.domain.models.SessionExercise
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.riseandfight.core.core_navigation.Routes
import kotlin.random.Random

/**viewmodel
 * Displays Workout page
 */
@Composable
fun FightScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    onAlarmDismiss: (() -> Unit)? = null, // Add optional dismiss callback
    //viewModel: ActWorkViewModel = hiltViewModel()
) {
    //val state by viewModel.uiState.collectAsState()
    val cs = MaterialTheme.colorScheme


    /*when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> {

        }
    }*/
    var isAlarmScreen by remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (isAlarmScreen) {
            Alarm(onFight = { isAlarmScreen = false }, navController)
        } else {
            Fight(onBack = { isAlarmScreen = true }, navController)
        }
    }
}

@Composable
fun Alarm(
    onFight: () -> Unit, navController: NavController,
    onDismiss: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("M", fontSize = 150.sp)
        /*Image(
            painter = painterResource(id = R.drawable.monster), // replace with your drawable
            contentDescription = "Monster",
            modifier = Modifier.size(150.dp)
        )*/

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = { navController.navigate(Routes.ALARMS) },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Text(
                "Snooze",
                fontSize =  40.sp
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = onFight,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text(
                "Battle",
                fontSize =  40.sp
            )
        }

        // Add dismiss button if callback is provided

        onDismiss?.let { dismiss ->
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = dismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Dismiss Alarm")
            }
        }

    }
}

@Composable
fun Fight(
    onBack: () -> Unit, navController: NavController) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var luxValue by remember { mutableStateOf(0f) }
    var monsterDefeated by remember { mutableStateOf(false) }

    val sensorType = remember { Random.nextInt(0, 2) }
    when(sensorType) {
        0 ->
            rememberAccelerometer(context) {
                monsterDefeated = true
            }
        1 ->
            rememberWalking(
                context = context,
                stepsToTrigger = 10
            ) {
                monsterDefeated = true
            }
        else ->
            rememberLight(context) { lux ->
                luxValue = lux
                if (lux > 5000f) { // threshold in lux
                    monsterDefeated = true
                }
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
            Text("M", fontSize = 150.sp)
            Spacer(modifier = Modifier.height(50.dp))
            when(sensorType) {
                0 -> Text("Shake to defeat the monster!", fontSize = 22.sp)
                1 -> Text("Walk to defeat the monster!", fontSize = 22.sp)
                else -> {
                    Text("Blind to defeat the monster!", fontSize = 22.sp)
                    Text("Light Level: ${luxValue.toInt()} lux", fontSize = 20.sp)
                }
            }
        } else {
            Text("You defeated the monster!", fontSize = 24.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))
        ClickableText(text = AnnotatedString("← Back"), onClick = { onBack() })
    }
}