package com.example.fitnessx.feature.onboarding.data.source

import android.content.Context
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserPreferenceDataStore(private val context: Context) {

    val hasSeenOnboarding: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[PreferenceKeys.HAS_SEEN_ONBOARDING] ?: false

        }

    suspend fun saveHasSeenOnboarding() {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.HAS_SEEN_ONBOARDING] = true
        }
    }

}