package com.example.fitnessx.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessx.feature.onboarding.domain.usecase.MarkOnboardingSeenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(private val markOnboardingSeen: MarkOnboardingSeenUseCase) :
    ViewModel() {
    fun completeOnboarding() {
        viewModelScope.launch {
            markOnboardingSeen()
        }
    }
}