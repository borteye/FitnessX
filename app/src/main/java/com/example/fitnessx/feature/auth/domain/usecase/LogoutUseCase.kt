package com.example.fitnessx.feature.auth.domain.usecase

import com.example.fitnessx.core.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke() = repository.logout()

}