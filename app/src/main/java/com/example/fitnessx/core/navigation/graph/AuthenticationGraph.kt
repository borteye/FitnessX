package com.example.fitnessx.core.navigation.graph

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.fitnessx.core.navigation.Routes
import com.example.fitnessx.core.ui.component.BAR_TYPE
import com.example.fitnessx.core.ui.component.BarAppearance
import com.example.fitnessx.feature.auth.presentation.screen.RegisterScreen_1
import com.example.fitnessx.feature.auth.presentation.viewmodel.AuthViewModel

fun NavGraphBuilder.authenticationGraph(navController: NavController) {
    navigation(
        route = Routes.AuthenticationGraph.route,
        startDestination = Routes.RegisterScreen_1.route
    ) {
        composable(Routes.RegisterScreen_1.route) {
            BarAppearance(
                barType = listOf(BAR_TYPE.STATUS_BAR, BAR_TYPE.NAVIGATION_BAR),
                darkIcons = true
            )
            val viewModel: AuthViewModel = hiltViewModel()
            RegisterScreen_1(
                viewModel = viewModel,
                onNavigateToSuccessRegistration = {

                },
                onNavigateToHome = {}
            )
        }
    }
}