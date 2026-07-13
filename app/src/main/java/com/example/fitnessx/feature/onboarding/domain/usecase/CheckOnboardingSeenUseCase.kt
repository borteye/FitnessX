package com.example.fitnessx.feature.onboarding.domain.usecase

import com.example.fitnessx.core.domain.repository.UserPreferenceRepository
import kotlinx.coroutines.flow.Flow

class CheckOnboardingSeenUseCase(private val repository: UserPreferenceRepository) {
    operator fun invoke(): Flow<Boolean> {
        return repository.hasSeenOnboarding
    }
}