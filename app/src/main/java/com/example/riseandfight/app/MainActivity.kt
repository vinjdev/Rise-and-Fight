package com.example.riseandfight.app

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresPermission
import androidx.navigation.compose.rememberNavController
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import com.example.workoutapp.app.MainScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RiseAndFightTheme {
                val navController = rememberNavController()
                MainScreen(navController = navController)
            }
        }
    }
}
