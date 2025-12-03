package com.example.riseandfight.core.core_ui.composable

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Displays an error message centered on the screen.
 *
 * This composable shows the provided [message] using the app's
 * [MaterialTheme] typography and error color. It also logs the
 * error message for debugging purposes.
 *
 * @param message The error message to display; can be null.
 */
@Composable
fun ErrorStateView(message: String?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Error: $message",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center
        )
        Log.d("androidDebug", "ErrorStateView: $message")
    }
}
