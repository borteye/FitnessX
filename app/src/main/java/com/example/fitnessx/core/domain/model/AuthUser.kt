package com.example.fitnessx.core.domain.model

data class AuthUser(
    val id: String,
    val email: String,
    val displayName: String,
    val photoUrl: String?,
    val isEmailVerified: Boolean
)

