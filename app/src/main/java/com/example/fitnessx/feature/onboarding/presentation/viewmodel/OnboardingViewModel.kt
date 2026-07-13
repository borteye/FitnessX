package com.example.fitnessx.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessx.feature.onboarding.domain.usecase.MarkOnboardingSeenUseCase
import kotlinx.coroutines.launch

class OnboardingViewModel(private val markOnboardingSeen: MarkOnboardingSeenUseCase) : ViewModel() {
    fun completeOnboarding() {
        viewModelScope.launch {
            markOnboardingSeen()
        }
    }
}