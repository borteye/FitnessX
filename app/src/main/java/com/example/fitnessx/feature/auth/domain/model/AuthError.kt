package com.example.fitnessx.feature.auth.domain.model

sealed class AuthError : Exception() {
    class EmailAlreadyInUse : AuthError()
    class WeakPassword : AuthError()
    class InvalidCredentials : AuthError()
    class NetworkUnavailable : AuthError()
    class GoogleSignInCanceled : AuthError()
    class GoogleSignInConfigurationError : AuthError()
    data class Unknown(val originalMessage: String) : AuthError()


}