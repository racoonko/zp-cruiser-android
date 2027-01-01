package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

private data class AppDestination(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector,
)

@Composable
fun ZlatePieskyApp(startDestination: String = "today") {
    val navController = rememberNavController()
    val destinations = listOf(
        AppDestination("today", R.string.nav_today, Icons.Outlined.WbSunny),
        AppDestination("map", R.string.nav_map, Icons.Outlined.Map),
        AppDestination("facilities", R.string.nav_facilities, Icons.Outlined.Place),
        AppDestination("safety", R.string.nav_safety, Icons.Outlined.HealthAndSafety),
    )
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "today"

    Scaffold(
        bottomBar = {
            NavigationBar {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = stringResource(destination.labelRes)) },
                        label = { Text(stringResource(destination.labelRes)) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable("today") { TodayScreen(onOpenMap = { navController.navigate("map") }) }
            composable("map") { MapScreen() }
            composable("facilities") { FacilitiesScreen() }
            composable("safety") { SafetyScreen() }
        }
    }
}
