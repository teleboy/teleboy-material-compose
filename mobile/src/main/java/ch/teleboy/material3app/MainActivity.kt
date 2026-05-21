package ch.teleboy.material3app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ch.teleboy.material3app.ui.navigation.ShowcaseTab
import ch.teleboy.material3app.ui.screens.ButtonsScreen
import ch.teleboy.material3app.ui.screens.CardsScreen
import ch.teleboy.material3app.ui.screens.ChipsScreen
import ch.teleboy.material3app.ui.screens.InputsScreen
import ch.teleboy.material3app.ui.screens.MoreScreen
import ch.teleboy.material3app.ui.theme.TeleboyMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TeleboyMobileTheme {
                ShowcaseApp()
            }
        }
    }
}

@Composable
private fun ShowcaseApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ShowcaseTab.Buttons.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                ShowcaseTab.entries.forEach { tab ->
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
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ShowcaseTab.Buttons.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(ShowcaseTab.Buttons.route) { ButtonsScreen() }
            composable(ShowcaseTab.Chips.route) { ChipsScreen() }
            composable(ShowcaseTab.Cards.route) { CardsScreen() }
            composable(ShowcaseTab.Inputs.route) { InputsScreen() }
            composable(ShowcaseTab.More.route) { MoreScreen() }
        }
    }
}