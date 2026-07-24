package com.example.fitnessx.feature.auth.data.model

import com.example.fitnessx.core.domain.model.AuthUser

data class GoogleAuthResult(
    val user: AuthUser?,
    val isNewUser: Boolean
)