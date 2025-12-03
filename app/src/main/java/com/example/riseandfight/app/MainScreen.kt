// MainScreen.kt
package com.example.riseandfight.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.riseandfight.core.core_navigation.NavItem
import com.example.riseandfight.core.core_navigation.Routes
import com.example.riseandfight.core.core_ui.theme.AppNavBar
import com.example.riseandfight.presentation.alarms.AlarmsScreen
import com.example.riseandfight.presentation.fight.FightScreen
import com.example.riseandfight.presentation.singleAlarm.SingleAlarmScreen
import com.example.riseandfight.presentation.statistics.StatisticsScreen

/**
 * The main screen of the app that sets up a bottom navigation bar and manages
 * the navigation graph for top-level destinations.
 *
 * This composable wraps the app content in a [Scaffold] that conditionally
 * displays a bottom navigation bar depending on the currently active route.
 *
 * @param modifier Optional [Modifier] for adjusting the layout.
 * @param navController The [NavHostController] used for navigation between screens.
 */
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startScreenDestination: String? = null
) {
    val cs = MaterialTheme.colorScheme
    val navItemList = listOf(
        NavItem("alarms", Routes.ALARMS, Icons.AutoMirrored.Filled.List),
        NavItem("statistics", Routes.STATISTICS, Icons.Default.PlayArrow)
    )
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    // Show or hide the bottom-bar.
    val showBottomBar = navItemList.any{ item ->
        currentDestination.isOnRoute(item.route)}


    Scaffold(
        modifier = modifier.background(cs.background),
        bottomBar = {
            if (showBottomBar) { // check if condition is true (show/hide bottom-bar)
                NavigationBar (
                    containerColor = cs.surface,
                    contentColor = cs.onSurface,
                ){
                    navItemList.forEach { item ->
                        NavigationBarItem(
                            selected = currentDestination.isOnRoute(item.route),
                            onClick = {
                                navController.navigate(item.route) {
                                    launchSingleTop = true
                                    restoreState = true
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = {
                                Text(text = item.label, fontSize = 14.sp) },
                            colors = AppNavBar.itemColors()
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startScreenDestination ?: Routes.ALARMS,
            modifier = modifier
                .padding(innerPadding)
                .background(cs.background)
        ) {

            composable(Routes.ALARMS)       { AlarmsScreen(Modifier, navController) }
            composable(
                route = "${Routes.SINGLEALARM}/{alarmId}",
                arguments = listOf(navArgument("alarmId") { type = NavType.LongType })
            ) { backStackEntry ->
                // checks to see if the alarm is to be edit, or create a new one
                val alarmId = backStackEntry.arguments?.getLong("alarmId") ?: -1
                SingleAlarmScreen(Modifier, navController,alarmId)
            }
            composable(Routes.STATISTICS)   { StatisticsScreen(Modifier, navController) }
            //composable(Routes.FIGHT)        { FightScreen(Modifier, onAlarmDismiss = null) }
        }
    }
}

/**
 * Helper extension to check whether this [NavDestination] belongs to
 * a navigation hierarchy that includes the given route.
 *
 * @receiver The current [NavDestination], nullable.
 * @param route The route to check against the destination hierarchy.
 * @return `true` if the destination or any of its parents match [route],
 *         `false` otherwise.
 */
private fun NavDestination?.isOnRoute(route: String): Boolean {
    if (this == null) return false
    return hierarchy.any { it.route == route }
}