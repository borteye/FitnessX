package com.example.fitnessx.feature.onboarding.data.source

import android.content.Context
import androidx.datastore.preferences.core.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserPreferenceDataStore @Inject constructor(@param:ApplicationContext private val context: Context) {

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