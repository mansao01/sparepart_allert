package com.mansao.sparepartallert.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mansao.sparepartallert.ui.navigation.Screen
import com.mansao.sparepartallert.ui.screen.add.AddDataScreen
import com.mansao.sparepartallert.ui.screen.home.HomeScreen
import com.mansao.sparepartallert.utils.canGoBack

@Composable
fun SparepartAllertApp(
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = Screen.HomeScreen.route) {
        composable(Screen.HomeScreen.route) {
            HomeScreen(
                { navController.navigate(Screen.AddScreen.route) }
            )
        }

        composable(Screen.AddScreen.route) {
            AddDataScreen(
                navigateBack = { if (navController.canGoBack) navController.popBackStack() }
            )
        }
    }

}