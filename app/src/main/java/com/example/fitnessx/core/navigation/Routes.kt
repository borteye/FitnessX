package com.example.fitnessx.core.navigation

sealed class Routes(val route: String) {
    object OnboardingGraph : Routes(route = "onboarding_graph")
    object Welcome : Routes(route = "welcome_screen")
    object Onboarding : Routes(route = "onboarding_screen")
}