package com.example.riseandfight.core.core_ui.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Displays a centered loading indicator to indicate a loading state.
 *
 * This composable shows a [CircularProgressIndicator] centered
 * within the available space. It is typically used while data
 * or content is being loaded asynchronously.
 */
@Composable
fun LoadingStateView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
