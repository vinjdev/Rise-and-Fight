package com.example.riseandfight.app


import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CREATION", "This was created from the MainActivity")
        enableEdgeToEdge()
        setContent {
            RiseAndFightTheme {
                val navController = rememberNavController()
                MainScreen(navController = navController)
            }
        }
    }
}
