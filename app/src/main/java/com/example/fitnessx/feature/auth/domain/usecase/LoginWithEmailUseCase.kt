package com.example.fitnessx.feature.auth.domain.usecase

import com.example.fitnessx.core.domain.model.AuthUser
import com.example.fitnessx.core.domain.repository.AuthRepository
import javax.inject.Inject

class LoginWithEmailUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(email: String, password: String): Result<AuthUser> {

        return repository.loginWithEmail(email, password)

    }

}