package com.example.fitnessx.core.navigation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.fitnessx.core.navigation.Routes
import com.example.fitnessx.feature.main.presentation.screen.MainScreen

fun NavGraphBuilder.mainGraph(navController: NavController) {
    navigation(
        route = Routes.MainGraph.route,
        startDestination = Routes.MainRoot.route
    ) {
        composable(Routes.MainRoot.route) {
            MainScreen()
        }
    }
}