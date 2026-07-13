package com.example.fitnessx.core.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserPreferenceRepository {
    val hasSeenOnboarding: Flow<Boolean>

    suspend fun saveHasSeenOnboarding()
}