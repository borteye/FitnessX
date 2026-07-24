package com.example.fitnessx.core.navigation.graph

import android.util.Log
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.fitnessx.core.navigation.Routes
import com.example.fitnessx.feature.onboarding.presentation.screen.OnboardingScreen
import com.example.fitnessx.feature.onboarding.presentation.screen.WelcomeScreen
import com.example.fitnessx.feature.onboarding.presentation.viewmodel.OnboardingViewModel

fun NavGraphBuilder.onboardingGraph(navController: NavController) {
    navigation(
        startDestination = Routes.Welcome.route, route = Routes.OnboardingGraph.route
    ) {
        composable(route = Routes.Welcome.route) {
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate(Routes.Onboarding.route)
                })
        }
        composable(route = Routes.Onboarding.route) {
            val viewModel: OnboardingViewModel = hiltViewModel()

            OnboardingScreen(
                onFinish = {
                    viewModel.completeOnboarding()
                    navController.navigate(Routes.AuthenticationGraph.route) {
                        popUpTo(Routes.OnboardingGraph.route) { inclusive = true }
                    }
                })
        }
    }

}