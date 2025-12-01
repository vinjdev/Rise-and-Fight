package com.example.riseandfight.core.core_navigation

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Represents a single item in the bottom navigation bar.
 *
 * Each [NavItem] defines:
 * - a user-visible [label]
 * - a navigation [route] used by the NavController
 * - an [icon] displayed in the navigation bar
 *
 * @see com.example.riseandfight.app.MainScreen
 */
data class NavItem(
    val label : String,
    val route : String,
    val icon : ImageVector
)
