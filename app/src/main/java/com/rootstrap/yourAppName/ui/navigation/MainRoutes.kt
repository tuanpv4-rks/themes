package com.rootstrap.yourAppName.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Examples of navigation routes
 *  Example of nav with arguments:
 *         composable(
 *             route = NavRoutes.BusinessDetails.route,
 *             arguments = listOf(navArgument("id") { type = NavType.StringType })
 *         ) { backStackEntry ->
 *             backStackEntry.arguments?.getString("id")?.run {
 *               BusinessDetailPage(this)
 * 			   } ?: run {
 * 				 ErrorPage(message = "404")
 * 			   }
 *         }
 *
 * Example of calling a route with arguments:
 *         AppData.mainNavController.navigate(
 *             NavRoutes.BusinessDetailPage.withArg(
 *                 business.id
 *             )
 *         )
 *
 * To setup deep links:
 *         composable(
 *             route = NavRoutes.BusinessDetailPage.route,
 *             arguments = listOf(navArgument("id") { type = NavType.StringType }),
 * 				// URI is your page deeplink in this case "awesomewebpage.com",
 * 				// get your uri from your desired configuration: const var, env, gradle, etc..
 *               deepLinks = listOf(navDeepLink { uriPattern = "https://awesomewebpage.com/business/{id}"}),
 *         ) { backStackEntry ->
 *              backStackEntry.arguments?.getString("id")?.run {
 *                  BusinessDetailPage(this)
 * 			    } ?: run {
 *                    ErrorPage(message = "404")
 *               }
 *         }
 * **/

sealed class MainRoutes(val route: String) {
    /*
    Example of nav with arg
    object BusinessDetailPage : NavRoutes("business_details/{id}") {
        fun withArg(id: String) = "business_details/$id"
    }*/
    object MainPage : MainRoutes("main")
    object LoginPage : MainRoutes("login")
    object ErrorPage : MainRoutes("error/{message}") {
        fun withArg(errorMessage: String) = "error/$errorMessage"
    }
}

sealed class BottomNavRoutes(val route: String, val icon: ImageVector, val title: String) {
    object Themes : BottomNavRoutes("themes", Icons.Filled.Palette, "Themes")
    object Shortcuts : BottomNavRoutes("icons", Icons.Filled.AddCircle, "Icons")
    object Widgets : BottomNavRoutes("widgets", Icons.Filled.Widgets, "Widgets")
    object Wallpapers : BottomNavRoutes("wallpapers", Icons.Filled.Wallpaper, "Wallpapers")
    object Control : BottomNavRoutes("control", Icons.Filled.Dehaze, "Control")
}

