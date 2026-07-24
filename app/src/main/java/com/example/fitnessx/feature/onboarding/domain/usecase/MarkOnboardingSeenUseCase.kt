package com.example.fitnessx.feature.onboarding.domain.usecase

import com.example.fitnessx.core.domain.repository.UserPreferenceRepository
import javax.inject.Inject

class MarkOnboardingSeenUseCase @Inject constructor(private val repository: UserPreferenceRepository) {
    suspend operator fun invoke() {
        repository.saveHasSeenOnboarding()
    }
}