package com.example.fitnessx.feature.auth.presentation.state

import com.example.fitnessx.core.domain.model.AuthUser

data class AuthUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val hasAccepted: Boolean = false,


    val firstNameError: String? = null,
    val lastNameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val idTokenError: String? = null,
    val hasAcceptedError: Boolean = false,

    val isLoading: Boolean = false,
    val user: AuthUser? = null,
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false
)