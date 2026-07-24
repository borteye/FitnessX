package com.example.fitnessx.feature.onboarding.data.repository

import com.example.fitnessx.core.domain.repository.UserPreferenceRepository
import com.example.fitnessx.feature.onboarding.data.source.UserPreferenceDataStore
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferenceRepositoryImpl @Inject constructor(private val dataStore: UserPreferenceDataStore) :
    UserPreferenceRepository {
    override val hasSeenOnboarding: Flow<Boolean> = dataStore.hasSeenOnboarding

    override suspend fun saveHasSeenOnboarding() {
        dataStore.saveHasSeenOnboarding()
    }
}