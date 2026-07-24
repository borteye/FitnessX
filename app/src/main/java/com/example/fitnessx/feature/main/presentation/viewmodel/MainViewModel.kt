package com.example.fitnessx.feature.main.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessx.core.domain.usecase.CheckOnboardingSeenUseCase
import com.example.fitnessx.core.domain.usecase.GetCurrentUserUseCase
import com.example.fitnessx.core.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    checkOnboardingSeenUseCase: CheckOnboardingSeenUseCase
) : ViewModel() {

    val startDestination: StateFlow<String?> =
        checkOnboardingSeenUseCase().map { hasSeenOnboarding ->
                when {
                    !hasSeenOnboarding -> Routes.OnboardingGraph.route
                    getCurrentUserUseCase() != null -> Routes.MainGraph.route
                    else -> Routes.AuthenticationGraph.route
                }
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = null
            )
}