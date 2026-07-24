package com.example.fitnessx.feature.auth.domain.usecase

import com.example.fitnessx.core.domain.repository.AuthRepository
import com.example.fitnessx.feature.auth.data.model.GoogleAuthResult
import javax.inject.Inject

class LoginWithGoogleUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(idToken: String): Result<GoogleAuthResult> {

        return repository.loginWithGoogle(idToken)
    }
}