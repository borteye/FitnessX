package com.example.fitnessx.core.di

import com.example.fitnessx.core.domain.repository.AuthRepository
import com.example.fitnessx.core.domain.repository.UserPreferenceRepository
import com.example.fitnessx.feature.auth.data.repository.AuthRepositoryImpl
import com.example.fitnessx.feature.auth.data.source.remote.AuthFirebaseDataSource
import com.example.fitnessx.feature.auth.data.source.remote.AuthFirebaseDataSourceImpl
import com.example.fitnessx.feature.onboarding.data.repository.UserPreferenceRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindUserPreferencesRepository(
        impl: UserPreferenceRepositoryImpl
    ): UserPreferenceRepository

    @Binds
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    abstract fun bindAuthFirebaseDataSource(
        impl: AuthFirebaseDataSourceImpl
    ): AuthFirebaseDataSource
}