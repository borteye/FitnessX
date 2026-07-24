package com.example.fitnessx.core.domain.usecase

import com.example.fitnessx.core.domain.repository.UserPreferenceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CheckOnboardingSeenUseCase @Inject constructor(private val repository: UserPreferenceRepository) {
    operator fun invoke(): Flow<Boolean> {
        return repository.hasSeenOnboarding
    }
}