package com.example.riseandfight.presentation.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/**
 * Displays Workout page
 */
@Composable
fun StatisticsScreen(modifier: Modifier = Modifier,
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
    Column(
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
            text = "Statistics",
            fontSize = 30.sp
        )
        Column(
            modifier = Modifier
                .widthIn(max = 700.dp)
                .padding(horizontal = 50.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {
            repeat(5) {
                Row (
                    modifier = Modifier
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Start
                ){
                    Column {
                        Text(
                            text = "28.03.25",
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "    Time to defeat monster:",
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        val defeat = "2:00"
                        Text(
                            text = "        " + defeat,
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "    Time after initial alarm:",
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        val initial = "5:00"
                        Text(
                            text = "        " + initial,
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                }
            }
        }
    }
}