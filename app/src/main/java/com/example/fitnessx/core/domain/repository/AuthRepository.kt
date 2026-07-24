package com.example.fitnessx.core.domain.repository

import com.example.fitnessx.core.domain.model.AuthUser
import com.example.fitnessx.feature.auth.data.model.GoogleAuthResult

interface AuthRepository {
    suspend fun loginWithEmail(email: String, password: String): Result<AuthUser>
    suspend fun registerWithEmail(firstName: String, lastName: String, email: String, password: String): Result<AuthUser>
    suspend fun loginWithGoogle(idToken: String): Result<GoogleAuthResult>
    fun logout()
    fun getCurrentUser(): AuthUser?
}