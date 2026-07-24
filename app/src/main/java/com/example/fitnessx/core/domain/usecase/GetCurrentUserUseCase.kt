package com.example.fitnessx.core.domain.usecase

import com.example.fitnessx.core.domain.model.AuthUser
import com.example.fitnessx.core.domain.repository.AuthRepository
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(): AuthUser? = repository.getCurrentUser()
}