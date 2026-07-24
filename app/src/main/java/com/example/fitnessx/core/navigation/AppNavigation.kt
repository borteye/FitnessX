package com.example.fitnessx.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.fitnessx.core.navigation.graph.authenticationGraph
import com.example.fitnessx.core.navigation.graph.mainGraph
import com.example.fitnessx.core.navigation.graph.onboardingGraph
import com.example.fitnessx.feature.main.presentation.viewmodel.MainViewModel

@Composable
fun AppNavigation() {

    val mainViewModel: MainViewModel = hiltViewModel()
    val startDestination by mainViewModel.startDestination.collectAsStateWithLifecycle()
    val navController = rememberNavController()

    if (startDestination == null) return

    NavHost(navController = navController, startDestination = startDestination!!) {
        onboardingGraph(navController)
        authenticationGraph(navController)
        mainGraph(navController)
    }

}