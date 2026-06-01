package com.qrscanner.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.qrscanner.scanner.ScannerScreen
import com.qrscanner.generator.GeneratorScreen
import com.qrscanner.history.HistoryScreen

sealed class Screen(val route: String) {
    object Scanner : Screen("scanner")
    object Generator : Screen("generator")
    object History : Screen("history")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Scanner.route
    ) {
        composable(Screen.Scanner.route) {
            ScannerScreen()
        }
        composable(Screen.Generator.route) {
            GeneratorScreen()
        }
        composable(Screen.History.route) {
            HistoryScreen()
        }
    }
}
