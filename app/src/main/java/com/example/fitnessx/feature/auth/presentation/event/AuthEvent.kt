package com.example.fitnessx.feature.auth.presentation.event

sealed interface AuthEvent {
    data object NavigateToHome : AuthEvent
    data object NavigateToSuccessRegistration : AuthEvent
}