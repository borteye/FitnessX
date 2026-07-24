package com.example.fitnessx.feature.auth.data.source.remote

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.example.fitnessx.BuildConfig
import com.example.fitnessx.feature.auth.data.mapper.AuthMapper.toGoogleError
import com.example.fitnessx.feature.auth.domain.model.AuthError
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException

suspend fun googleSignInHelper(
    context: Context,
    credentialManager: CredentialManager,
    onSuccess: (String) -> Unit,
    onError: (AuthError) -> Unit
) {
    val webClient = BuildConfig.WEB_CLIENT_ID

    try {
        // Stage 1 — try accounts that have used this app before
        val authorizedResult = tryGoogleSignIn(
            context = context,
            credentialManager = credentialManager,
            filterByAuthorizedAccounts = true,
            webClient = webClient
        )

        if (authorizedResult != null) {
            onSuccess(authorizedResult)
            return
        }

        // Stage 2 — no prior account found, show all Google accounts on device
        val allAccountsResult = tryGoogleSignIn(
            context = context,
            credentialManager = credentialManager,
            filterByAuthorizedAccounts = false,
            webClient = webClient
        )

        if (allAccountsResult != null) {
            onSuccess(allAccountsResult)
            return
        }

        // Both stages failed
        onError(AuthError.Unknown("Google Sign-In failed. Please try again."))

    } catch (e: Exception) {
        onError(e.toGoogleError())
    }

}

private suspend fun tryGoogleSignIn(
    context: Context,
    credentialManager: CredentialManager,
    filterByAuthorizedAccounts: Boolean,
    webClient: String
): String? {

    val googleIdOption =
        GetGoogleIdOption.Builder().setFilterByAuthorizedAccounts(filterByAuthorizedAccounts)
            .setServerClientId(webClient).setAutoSelectEnabled(false).build()

    val request = GetCredentialRequest.Builder().addCredentialOption(googleIdOption).build()

    val result = credentialManager.getCredential(
        request = request, context = context
    )

    val credential = result.credential

    return when {
        // Way 1 — credential comes back as GoogleIdTokenCredential directly
        credential is GoogleIdTokenCredential -> {
            credential.idToken
        }

        // Way 2 — credential comes back wrapped inside CustomCredential
        // Newer versions of Credential Manager return it this way
        // We check the type string to confirm it is a Google token
        // Then unwrap it using createFrom() to get the actual idToken
        credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL -> {
            try {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                googleIdTokenCredential.idToken
            } catch (e: GoogleIdTokenParsingException) {
                null
            }
        }

        // Way 3 — something unexpected came back
        else -> null
    }


}