package com.rootstrap.yourAppName.ui.pages.main

import android.annotation.SuppressLint
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rootstrap.yourAppName.ui.pages.main.control.ControlScreen
import com.rootstrap.yourAppName.ui.pages.main.icons.IconsScreen
import com.rootstrap.yourAppName.ui.pages.main.themes.ThemesScreen
import com.rootstrap.yourAppName.ui.pages.main.wallpapers.WallpapersScreen
import com.rootstrap.yourAppName.ui.pages.main.widgets.WidgetsScreen
import com.rootstrap.yourAppName.ui.common.AppBottomNavigationBar
import com.rootstrap.yourAppName.ui.navigation.BottomNavRoutes

/**
 * Main Page Example
 * **/
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainPage() {
    val navController = rememberNavController()
    Scaffold(bottomBar = {
        BottomAppBar { AppBottomNavigationBar(navController = navController) }
    }) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = BottomNavRoutes.Themes.route
        ) {
            composable(BottomNavRoutes.Themes.route) { ThemesScreen(paddingValues = paddingValues) }
            composable(BottomNavRoutes.Shortcuts.route) { IconsScreen(paddingValues = paddingValues) }
            composable(BottomNavRoutes.Widgets.route) { WidgetsScreen(paddingValues = paddingValues) }
            composable(BottomNavRoutes.Wallpapers.route) { WallpapersScreen(paddingValues = paddingValues) }
            composable(BottomNavRoutes.Control.route) { ControlScreen(paddingValues = paddingValues) }
        }
    }

}
