package com.example.fitnessx.feature.auth.domain.usecase

import com.example.fitnessx.core.domain.model.AuthUser
import com.example.fitnessx.core.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterWithEmailUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): Result<AuthUser> {
        return repository.registerWithEmail(
            firstName = firstName,
            lastName = lastName,
            email = email,
            password = password
        )
    }

}