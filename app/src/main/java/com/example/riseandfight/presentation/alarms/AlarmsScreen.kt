package com.example.workoutapp.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.riseandfight.core.core_navigation.Routes
import java.time.LocalDate
import kotlin.collections.get

/**
 * Displays Workout page
 */
@Composable
fun AlarmsScreen(modifier: Modifier = Modifier,
             navController: NavController,
             //viewModel: WorkoutTemplatesViewModel = hiltViewModel()
) {
    //val state by viewModel.uiState.collectAsState()

    /*when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> {

        }
    }*/
    Column( // Workout Header
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .widthIn(max = 500.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier
                .padding(top = 40.dp)
                .padding(bottom = 20.dp),
            text = "Set the alarm",
            fontSize = 40.sp
        )
        Column( // Boxes border
            modifier = Modifier
                .widthIn(max = 500.dp)
                .padding(horizontal = 50.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center
        ) {
            repeat(5) {
                Box( // vertical space between boxes
                    modifier = Modifier
                        .padding(vertical = 6.dp)
                        .clickable(onClick = { navController.navigate(Routes.ALARM) })
                ) {
                    Row {
                        Column {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "7:00",
                                    fontSize = 40.sp,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                var isChecked by remember { mutableStateOf(false) }

                                Switch(
                                    checked = isChecked,
                                    onCheckedChange = { isChecked = it}
                                )
                            }
                            Text(
                                text = "Mon, tues, wed, thur, fri, Sat, Sun",
                                fontSize = 20.sp,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                }
            }
        }
    }
}