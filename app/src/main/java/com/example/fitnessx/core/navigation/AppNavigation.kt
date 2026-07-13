package com.example.fitnessx.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.fitnessx.core.navigation.graph.onboardingGraph

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val startDestination = "onboarding_graph"

    NavHost(navController = navController, startDestination = startDestination) {
        onboardingGraph(navController)
    }


}