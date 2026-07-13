package com.example.fitnessx.feature.onboarding.domain.usecase

import com.example.fitnessx.core.domain.repository.UserPreferenceRepository

class MarkOnboardingSeenUseCase(private val repository: UserPreferenceRepository) {
    suspend operator fun invoke() {
        repository.saveHasSeenOnboarding()
    }
}