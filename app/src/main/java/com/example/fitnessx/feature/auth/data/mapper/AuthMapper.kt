package com.example.fitnessx.feature.auth.data.mapper

import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import com.example.fitnessx.core.domain.model.AuthUser
import com.example.fitnessx.feature.auth.domain.model.AuthError
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser

object AuthMapper {

    fun FirebaseUser.toAuthUser(): AuthUser {

        return AuthUser(
            id = this.uid,
            email = this.email ?: "",
            displayName = this.displayName ?: "",
            photoUrl = this.photoUrl?.toString(),
            isEmailVerified = this.isEmailVerified
        )

    }

    fun Throwable.toAuthError(): AuthError {
        return when (this) {
            is FirebaseAuthUserCollisionException -> AuthError.EmailAlreadyInUse()
            is FirebaseAuthWeakPasswordException -> AuthError.WeakPassword()
            is FirebaseAuthInvalidCredentialsException -> AuthError.NetworkUnavailable()
            is FirebaseNetworkException -> AuthError.NetworkUnavailable()
            else -> AuthError.Unknown(this.localizedMessage ?: "Something went wrong. Try again.")
        }
    }

    fun Throwable.toGoogleError(): AuthError {
        return when (this) {
            is GetCredentialCancellationException -> AuthError.GoogleSignInCanceled()
            is GetCredentialException -> {
                val errorMessage = this.message ?: ""

                when {
                    errorMessage.contains(
                        "network", ignoreCase = true
                    ) || errorMessage.contains(
                        "timeout", ignoreCase = true
                    ) -> AuthError.NetworkUnavailable()

                    errorMessage.contains("10") || errorMessage.contains("DeveloperError") -> AuthError.GoogleSignInConfigurationError()

                    else -> AuthError.Unknown("Something went wrong. Try again.")
                }

            }

            else -> AuthError.Unknown(this.localizedMessage ?: "Google Sign-In failed")
        }
    }
}