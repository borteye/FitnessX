package com.example.fitnessx.core.navigation.graph

import android.util.Log
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.fitnessx.core.navigation.Routes
import com.example.fitnessx.feature.onboarding.presentation.screen.OnboardingScreen
import com.example.fitnessx.feature.onboarding.presentation.screen.WelcomeScreen

fun NavGraphBuilder.onboardingGraph(navController: NavController) {
    navigation(
        startDestination = Routes.Welcome.route,
        route = Routes.OnboardingGraph.route
    ) {
        composable(route = Routes.Welcome.route) {
            WelcomeScreen(
                onGetStarted = {
                    Log.d("Click", "clicks")
                    navController.navigate(Routes.Onboarding.route)
                }
            )
        }
        composable(route = Routes.Onboarding.route) {
            OnboardingScreen(
                onFinish = {
                    navController.navigate(Routes.Welcome.route)
                }
            )
        }
    }

}