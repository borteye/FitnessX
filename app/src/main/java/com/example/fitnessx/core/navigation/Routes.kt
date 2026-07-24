package com.example.fitnessx.core.navigation

sealed class Routes(val route: String) {

    object MainGraph : Routes(route = "main_graph")
    object MainRoot : Routes(route = "main_root")
    object OnboardingGraph : Routes(route = "onboarding_graph")
    object Welcome : Routes(route = "welcome_screen")
    object Onboarding : Routes(route = "onboarding_screen")

    object AuthenticationGraph : Routes(route = "authentication_graph")
    object RegisterScreen_1 : Routes(route = "register_screen_1")
    object RegisterScreen_2 : Routes(route = "register_screen_2")
    object RegisterScreen_3_1 : Routes(route = "register_screen_3.1")
    object RegisterScreen_3_2 : Routes(route = "register_screen_3.2")
    object RegisterScreen_3_3 : Routes(route = "register_screen_3.3")
}