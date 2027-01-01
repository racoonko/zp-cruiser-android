package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.racoonko.zpcruiser.data.AppPreferences
import com.racoonko.zpcruiser.data.JournalRepository

private data class Tab(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZPCruiserApp() {
    val context = LocalContext.current
    val prefs = remember { AppPreferences(context) }
    val journal = remember { JournalRepository(context) }
    var ageConfirmed by remember { mutableStateOf(prefs.ageConfirmed) }
    var vulgarMode by remember { mutableStateOf(prefs.vulgarMode) }
    var reminderEnabled by remember { mutableStateOf(prefs.reminderEnabled) }
    var huntingToday by remember { mutableStateOf(prefs.isHuntingToday()) }
    var decoy by remember { mutableStateOf(false) }
    var journalRevision by remember { mutableStateOf(0) }

    if (!ageConfirmed) {
        AgeGateScreen(
            onConfirm = {
                prefs.ageConfirmed = true
                ageConfirmed = true
            },
        )
        return
    }

    if (decoy) {
        DecoyCalculatorScreen(onClose = { decoy = false })
        return
    }

    val navController = rememberNavController()
    val tabs = listOf(
        Tab("today", "Dnes", Icons.Filled.WbSunny),
        Tab("map", "Mapa", Icons.Filled.Map),
        Tab("journal", "Denník", Icons.AutoMirrored.Filled.MenuBook),
        Tab("safety", "Bezpečnosť", Icons.Filled.Shield),
    )
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val showChrome = currentRoute != "settings"

    Scaffold(
        topBar = {
            if (showChrome) {
                TopAppBar(
                    title = { Text("ZP Cruiser") },
                    actions = {
                        IconButton(onClick = { navController.navigate("settings") }) {
                            Icon(Icons.Filled.Settings, contentDescription = "Nastavenia")
                        }
                    },
                )
            }
        },
        bottomBar = {
            if (showChrome) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "today",
            modifier = Modifier.padding(padding),
        ) {
            composable("today") {
                TodayScreen(
                    vulgarMode = vulgarMode,
                    huntingToday = huntingToday,
                    onToggleHunting = {
                        val next = !huntingToday
                        prefs.setHuntingToday(next)
                        huntingToday = next
                    },
                    onOpenJournal = { navController.navigate("journal") },
                )
            }
            composable("map") { MapScreen() }
            composable("journal") {
                JournalScreen(journal = journal, revision = journalRevision)
            }
            composable("safety") {
                SafetyScreen(onQuickExit = { decoy = true })
            }
            composable("settings") {
                SettingsScreen(
                    vulgarMode = vulgarMode,
                    reminderEnabled = reminderEnabled,
                    onVulgarModeChange = {
                        vulgarMode = it
                        prefs.vulgarMode = it
                    },
                    onReminderEnabledChange = {
                        reminderEnabled = it
                        prefs.reminderEnabled = it
                    },
                    onClearJournal = {
                        journal.clear()
                        journalRevision += 1
                    },
                    onBack = { navController.popBackStack() },
                )
            }
        }
    }
}
